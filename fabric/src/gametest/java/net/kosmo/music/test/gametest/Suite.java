package net.kosmo.music.test.gametest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class Suite {
	private final String name;
	private final Logger logger;
	private final Map<String, Test> tests = new LinkedHashMap<>();
	private final Map<String, Group> groups = new LinkedHashMap<>();

	public Suite(Logger logger, String name) {
		this.name = name;
		this.logger = logger;
	}

	public Test add(String id, Runnable action) {
		if (groups.containsKey(id)) throw new IllegalArgumentException("Duplicate test or group: " + id);
		Test test = new Test(action);
		if (tests.putIfAbsent(id, test) != null) {
			throw new IllegalArgumentException("Duplicate test: " + id);
		}
		return test;
	}

	public Group addGroup(String id, GroupMode mode) {
		Group group = new Group(mode);
		if (tests.containsKey(id) || groups.putIfAbsent(id, group) != null) {
			throw new IllegalArgumentException("Duplicate test or group: " + id);
		}
		return group;
	}

	public void run() {
		tests.values().forEach(Test::run);
		groups.values().forEach(Group::run);
	}

	public void result() {
		int passed = 0;
		int failed = 0;
		int pending = 0;
		logger.info("━━━━ test summary: {} ━━━━", name);
		for (Map.Entry<String, Test> entry : tests.entrySet()) {
			TestResult result = entry.getValue().result();
			if (result == null) {
				pending++;
				logger.info("  - {}: not run", entry.getKey());
			} else if (result.result()) {
				passed++;
				logger.info("  ✔ {}", entry.getKey());
			} else {
				failed++;
				logger.error("  ✖ {}: {}", entry.getKey(), result.message());
			}
		}
		for (Map.Entry<String, Group> entry : groups.entrySet()) {
			Group group = entry.getValue();
			TestResult result = group.result();
			if (result == null) {
				pending++;
				logger.info("  - {}: not complete", entry.getKey());
			} else if (result.result()) {
				passed++;
				logger.info("  ✔ {}: {}", entry.getKey(), result.message());
			} else {
				failed++;
				logger.error("  ✖ {}: {}", entry.getKey(), result.message());
			}
			for (Map.Entry<String, Test> child : group.tests.entrySet()) {
				TestResult childResult = child.getValue().result();
				logger.info("    {}: {}", child.getKey(), childResult == null ? "not run" : childResult.message());
			}
		}
		logger.info("Passed: {}, failed: {}, not run: {}", passed, failed, pending);
		if (failed > 0) {
			throw new AssertionError(failed + " suite test(s) failed");
		}
	}

	public record TestResult(boolean result, String message) {
	}

	public enum GroupMode {
		ALL, ANY
	}

	public static final class Group {
		private final GroupMode mode;
		private final Map<String, Test> tests = new LinkedHashMap<>();

		private Group(GroupMode mode) {
			this.mode = mode;
		}

		public Test add(String id, Runnable action) {
			Objects.requireNonNull(id);
			Test test = new Test(Objects.requireNonNull(action));
			if (tests.putIfAbsent(id, test) != null) throw new IllegalArgumentException("Duplicate test: " + id);
			return test;
		}

		public Test addCheck(String id, BooleanSupplier check) {
			Objects.requireNonNull(check);
			return add(id, () -> {
				if (!check.getAsBoolean()) throw new AssertionError("Check returned false");
			});
		}

		public void run() {
			tests.values().forEach(Test::run);
		}

		public TestResult result() {
			if (tests.isEmpty()) return null;
			int passed = 0;
			int failed = 0;
			for (Test test : tests.values()) {
				TestResult result = test.result();
				if (result != null) {
					if (result.result()) passed++;
					else failed++;
				}
			}
			int pending = tests.size() - passed - failed;
			String message = passed + " passed, " + failed + " failed, " + pending + " not run";
			if (mode == GroupMode.ANY && passed > 0) return new TestResult(true, message);
			if (mode == GroupMode.ALL && failed > 0) return new TestResult(false, message);
			if (pending > 0) return null;
			return new TestResult(mode == GroupMode.ALL, message);
		}
	}

	public static final class Test {
		private final Runnable action;
		private TestResult result;

		private Test(Runnable action) {
			this.action = action;
		}

		public TestResult run() {
			result = null;
			try {
				action.run();
				result = new TestResult(true, "Passed");
			} catch (AssertionError | RuntimeException e) {
				result = new TestResult(false, e.toString());
			}
			return result;
		}

		public TestResult result() {
			return result;
		}
	}
}
