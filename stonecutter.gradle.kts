import org.gradle.api.tasks.Copy

plugins {
	id("dev.kikugie.stonecutter")
	id("com.google.devtools.ksp") version "2.3.6" apply false
	id("net.neoforged.moddev") version "2.0.148" apply false
}
stonecutter active "26.4" /* [SC] DO NOT EDIT */

stonecutter {
	parameters {
		constants["mixin_debug"] = providers.gradleProperty("mixin.debug").getOrElse("false").toBoolean()

		files.exclude("**/*.aw")
		files.exclude("**/*.cfg")

		val graphics = if (current.parsed > "26.0") "GuiGraphicsExtractor" else "GuiGraphics"
		val widget = if (current.parsed > "26.0") "extractWidgetRenderState" else "renderWidget"
		val render = if (current.parsed > "26.0") "extractRenderState" else "render"
		val background = if (current.parsed > "26.0") "extractBackground" else "renderBackground"
		val entryContent = if (current.parsed > "26.0") "extractContent" else "renderContent"
		val buttonContent = when {
			current.parsed >= "26.0" -> "extractContents"
			current.parsed >= "1.21.11" -> "renderContents"
			else -> "renderWidget"
		}

		replacements.string(current.parsed < "26.4") {
			replace("extractWidgetRenderState(GuiGraphicsExtractor graphics)", "$widget($graphics graphics, int mouseX, int mouseY, float partialTick)")
			replace("super.extractWidgetRenderState(graphics)", "super.$widget(graphics, mouseX, mouseY, partialTick)")
			replace("extractContents(GuiGraphicsExtractor graphics)", "$buttonContent($graphics graphics, int mouseX, int mouseY, float partialTick)")
			replace("extractContent(GuiGraphicsExtractor graphics, boolean isHovering)", "$entryContent($graphics graphics, int mouseX, int mouseY, boolean isHovering, float partialTick)")
			replace("extractRenderState(GuiGraphicsExtractor graphics)", "$render($graphics graphics, int mouseX, int mouseY, float partialTick)")
			replace(".extractRenderState(graphics)", ".$render(graphics, mouseX, mouseY, partialTick)")
			replace("extractBackground(GuiGraphicsExtractor graphics)", "$background($graphics graphics, int mouseX, int mouseY, float partialTick)")
			replace("super.extractBackground(graphics);", "super.$background(graphics, mouseX, mouseY, partialTick);")
		}
		replacements.string(current.parsed < "26.4") {
			val pipeline = when {
				current.parsed >= "1.21.6" -> "RenderPipelines.GUI_TEXTURED,"
				current.parsed >= "1.21.2" -> "RenderType::guiTextured,"
				else -> ""
			}
			replace("graphics.blitSprite(GuiPipeline.TEXTURED,", "graphics.blitSprite($pipeline")
		}

		replacements.string(current.parsed >= "1.21.2") {
			replace("import net.minecraft.util.FastColor;", "import net.minecraft.util.ARGB;")
			replace("FastColor.as8BitChannel", "ARGB.white")
			replace("FastColor.ARGB32.color", "ARGB.color")
			replace("ToastComponent", "ToastManager")
		}

		replacements.string(current.parsed >= "1.21.6") {
			replace("pushPose", "pushMatrix")
			replace("popPose", "popMatrix")
		}

		replacements.string(current.parsed >= "1.21.11") {
			replace("net.minecraft.Util", "net.minecraft.util.Util")
			replace("ResourceLocation", "Identifier")
			replace("ResourceKey::location", "ResourceKey::identifier")
		}

		replacements.string(current.parsed >= "26.0") {
			replace("net.fabricmc.fabric.api.client.command.v2.ClientCommandManager", "net.fabricmc.fabric.api.client.command.v2.ClientCommands")
			replace("net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper", "net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper")
			replace("KeyBindingHelper.registerKeyBinding", "KeyMappingHelper.registerKeyMapping")
			replace("ResourceManagerHelper.registerBuiltinResourcePack", "ResourceLoader.registerBuiltinPack")
			replace("GuiGraphics", "GuiGraphicsExtractor")
			replace("ResourcePackActivationType", "PackActivationType")
		}
		replacements.string(current.parsed >= "26.2") {
			replace("client.setScreen", "client.gui.setScreen")
			replace("client.screen", "client.gui.screen()")
			replace("this.minecraft.setScreen", "this.minecraft.gui.setScreen")
			replace("Minecraft.getInstance().screen", "Minecraft.getInstance().gui.screen()")
			replace("Minecraft.getInstance().gui.setOverlayMessage", "Minecraft.getInstance().gui.hud.setOverlayMessage")
			replace("getToastManager()", "gui.toastManager()")
		}
		replacements.string(current.parsed >= "26.4") {
			replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.gui.GuiPipeline")
			replace("net.neoforged.neoforge.client.gui.GuiLayer", "net.neoforged.neoforge.client.gui.HudLayer")
		}
	}
}

tasks.register<Copy>("collectBuildFiles") {
	group = "build"
	description = "Collect built jars into the root output directory."
	val buildTargets = allprojects.filter {
		it != rootProject &&
			it.childProjects.isEmpty() &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("common").asFile.toPath()) &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("versions").asFile.toPath())
	}.mapNotNull { it.tasks.findByName("build") }
	dependsOn(buildTargets)
	into(layout.projectDirectory.dir("output"))
	from(buildTargets.map { it.project.layout.buildDirectory.dir("libs") }) {
		include("**/*.jar")
	}
//	shouldRunAfter("build")
}

tasks.register("runAllClients") {
	group = "build"
	description = "Run clients for all versions sequentially."
	val runClients = allprojects.filter {
		it != rootProject &&
			it.childProjects.isEmpty() &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("common").asFile.toPath()) &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("versions").asFile.toPath())
	}.mapNotNull { it.tasks.findByName("runClient") }
	runClients.forEachIndexed { index, task ->
		if (index > 0) {
			task.mustRunAfter(runClients[index - 1])
		}
	}
	dependsOn(runClients)
}

tasks.register("runAllClientsParallel") {
	group = "build"
	description = "Run clients for all versions in parallel."
	val runClients = allprojects.filter {
		it != rootProject &&
			it.childProjects.isEmpty() &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("common").asFile.toPath()) &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("versions").asFile.toPath())
	}.mapNotNull { it.tasks.findByName("runClient") }
	dependsOn(runClients)
}

tasks.register("runAllFabricGameTests") {
	group = "verification"
	description = "Run Fabric client GameTests for all configured versions that support them."
	val gameTests = allprojects.filter {
		it != rootProject &&
			it.childProjects.isEmpty() &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("common").asFile.toPath()) &&
			!it.projectDir.toPath().startsWith(rootProject.layout.projectDirectory.dir("versions").asFile.toPath()) &&
			it.path.startsWith(":fabric:") }
		.mapNotNull { it.tasks.findByName("runClientGameTest") }
	dependsOn(gameTests)
}
