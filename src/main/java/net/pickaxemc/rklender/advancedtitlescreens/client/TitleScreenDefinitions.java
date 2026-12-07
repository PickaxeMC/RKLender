package net.pickaxemc.rklender.advancedtitlescreens.client;

import net.minecraft.util.RandomSource;

import javax.annotation.Nullable;

import java.util.List;
import java.util.ArrayList;

/** Advanced Title Screens: every Custom Title Screen element defined in this mod. */
public final class TitleScreenDefinitions {
	public static final List<TitleScreenDef> ALL = new ArrayList<>();
	@Nullable
	private static TitleScreenDef active;
	private static boolean picked;
	static {
		build();
		TitleScreenApi.applySaved();
	}

	private static void build() {
		ALL.add(create_RKHomeScreen());
	}

	/** Rebuilds every definition exactly as designed (keeps the same title screen picked), then re-applies the
	 *  procedure changes that are still kept. */
	static synchronized void reload() {
		String keep = active == null ? null : active.id;
		ALL.clear();
		build();
		active = null;
		for (TitleScreenDef def : ALL)
			if (def.id.equals(keep))
				active = def;
		picked = active != null;
		TitleScreenApi.reapply();
	}

	private TitleScreenDefinitions() {
	}

	/** The title screen used for this game session: a weighted random pick among enabled ones, made once. */
	@Nullable
	public static TitleScreenDef active() {
		if (!picked) {
			picked = true;
			int total = 0;
			for (TitleScreenDef def : ALL)
				if (def.enabled)
					total += Math.max(1, def.selectionWeight);
			if (total > 0) {
				int roll = RandomSource.create().nextInt(total);
				for (TitleScreenDef def : ALL) {
					if (!def.enabled)
						continue;
					roll -= Math.max(1, def.selectionWeight);
					if (roll < 0) {
						active = def;
						break;
					}
				}
			}
		}
		return active;
	}

	private static TitleScreenDef create_RKHomeScreen() {
		TitleScreenDef d = new TitleScreenDef("RKHomeScreen");
		d.enabled = true;
		d.selectionWeight = 1;
		d.introFade = true;
		d.introFadeMs = 2000;
		d.introOnlyOnce = true;
		d.showBranding = true;
		d.showCopyright = true;
		d.backgroundType = "VANILLA_PANORAMA";
		d.panoramaFaces[0] = null;
		d.panoramaFaces[1] = null;
		d.panoramaFaces[2] = null;
		d.panoramaFaces[3] = null;
		d.panoramaFaces[4] = null;
		d.panoramaFaces[5] = null;
		d.panoramaSpeed = 2;
		d.panoramaPitch = 10;
		d.panoramaOverlay = true;
		d.panoramaDistance = 0;
		d.panoramaFov = 85;
		d.backgroundImage = null;
		d.imageScaling = "COVER";
		d.slideshowImages.removeIf(java.util.Objects::isNull);
		d.slideDurationMs = 7000;
		d.slideFadeMs = 1500;
		d.slideshowShuffle = false;
		d.kenBurns = true;
		d.video = "";
		d.videoLoop = true;
		d.videoEndBehavior = "HOLD";
		d.backgroundColor = 1776420;
		d.gradientTopColor = 1976906;
		d.gradientBottomColor = 526348;
		d.parallax = false;
		d.parallaxStrength = 12;
		d.overlayColor = 0;
		d.overlayOpacity = 0;
		d.vignette = false;
		d.vignetteStrength = 60;
		d.blurBackground = false;
		d.particleType = "NONE";
		d.particleColor = 16777215;
		d.particleCount = 60;
		d.particleSpeed = 1;
		d.particleSize = 2;
		d.particleTexture = null;
		d.logoType = "IMAGE";
		d.logoImage = TitleScreenDef.rl("rklender:textures/screens/rk_mod_mc.png");
		d.logoWidth = 394;
		d.logoHeight = 100;
		d.logoText = "My Mod";
		d.logoFont = "";
		d.logoTextColor = 16777215;
		d.logoTextScale = 4;
		d.logoTextShadow = true;
		d.logoAnchor = "TOP_CENTER";
		d.logoX = 0;
		d.logoY = 30;
		d.logoAnimation = "NONE";
		d.logoAnimationSpeed = 1;
		d.splashMode = "CUSTOM";
		d.customSplashes.add("Welcome into a new World !");
		d.customSplashes.add("Thanks PickaxeMC !");
		d.customSplashes.add("Do you like Purple Creeper ?");
		d.splashColor = 16711935;
		d.splashFont = "";
		d.splashScale = 1;
		d.splashRotation = -20;
		d.splashPulse = true;
		d.splashAttachToLogo = true;
		d.splashAnchor = "TOP_RIGHT";
		d.splashX = -50;
		d.splashY = 39;
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 0;
			b.page = "main";
			b.id = "button1";
			b.hidden = false;
			b.label = "lang:menu.singleplayer";
			b.action = "SINGLEPLAYER";
			b.actionValue = "";
			b.tooltip = "";
			b.anchor = "CENTER";
			b.x = 0;
			b.y = 16;
			b.width = 200;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "NONE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 1;
			b.page = "main";
			b.id = "button2";
			b.hidden = false;
			b.label = "lang:menu.multiplayer";
			b.action = "MULTIPLAYER";
			b.actionValue = "";
			b.tooltip = "";
			b.anchor = "CENTER";
			b.x = 0;
			b.y = 42;
			b.width = 200;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "NONE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 2;
			b.page = "main";
			b.id = "button4";
			b.hidden = false;
			b.label = "lang:fml.menu.mods";
			b.action = "MODS";
			b.actionValue = "";
			b.tooltip = "";
			b.anchor = "CENTER";
			b.x = 0;
			b.y = 70;
			b.width = 200;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "NONE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 3;
			b.page = "main";
			b.id = "button5";
			b.hidden = false;
			b.label = "lang:menu.options";
			b.action = "OPTIONS";
			b.actionValue = "";
			b.tooltip = "";
			b.anchor = "CENTER";
			b.x = -51;
			b.y = 104;
			b.width = 98;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "NONE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 4;
			b.page = "main";
			b.id = "button6";
			b.hidden = false;
			b.label = "lang:menu.quit";
			b.action = "QUIT";
			b.actionValue = "";
			b.tooltip = "";
			b.anchor = "CENTER";
			b.x = 51;
			b.y = 104;
			b.width = 98;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "NONE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 5;
			b.page = "main";
			b.id = "button7";
			b.hidden = false;
			b.label = "";
			b.action = "LANGUAGE";
			b.actionValue = "";
			b.tooltip = "lang:options.language";
			b.anchor = "CENTER";
			b.x = -114;
			b.y = 104;
			b.width = 20;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "LANGUAGE";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		{
			TitleScreenDef.ButtonDef b = new TitleScreenDef.ButtonDef();
			b.menu = "TITLE";
			b.order = 6;
			b.page = "main";
			b.id = "button8";
			b.hidden = false;
			b.label = "";
			b.action = "ACCESSIBILITY";
			b.actionValue = "";
			b.tooltip = "lang:options.accessibility.title";
			b.anchor = "CENTER";
			b.x = 114;
			b.y = 104;
			b.width = 20;
			b.height = 20;
			b.style = "VANILLA";
			b.texture = null;
			b.hoverTexture = null;
			b.textureTint = 16777215;
			b.hoverTextureTint = 16777215;
			b.backgroundColor = 0;
			b.backgroundOpacity = 55;
			b.hoverBackgroundColor = 16777215;
			b.hoverBackgroundOpacity = 25;
			b.borderColor = 16777215;
			b.hoverBorderColor = 16777215;
			b.borderThickness = 0;
			b.textColor = 16777215;
			b.hoverTextColor = 16777120;
			b.font = "";
			b.textScale = 1;
			b.textShadow = true;
			b.textAlign = "CENTER";
			b.underlineOnHover = false;
			b.hoverEffect = "NONE";
			b.icon = null;
			b.vanillaIcon = "ACCESSIBILITY";
			b.iconSize = 16;
			b.clickSound = null;
			b.hoverSound = null;
			d.buttons.add(b);
		}
		d.pages.add("main");
		d.pageTransitionMs = 250;
		d.confirmLinks = true;
		d.scaleLayout = true;
		d.designWidth = 427;
		d.designHeight = 240;
		d.buttonEntrance = "FADE";
		d.buttonEntranceDurationMs = 600;
		d.buttonEntranceStaggerMs = 70;
		d.musicMode = "VANILLA";
		d.music = null;
		d.musicMinDelay = 20;
		d.musicMaxDelay = 600;
		d.musicInSubmenus = true;
		d.stopMusicInWorld = true;
		d.openSound = null;
		d.cursorMode = "VANILLA";
		d.cursorTexture = null;
		d.cursorHoverTexture = null;
		d.cursorSize = 16;
		d.cursorHotspotX = 0;
		d.cursorHotspotY = 0;
		d.trailType = "NONE";
		d.trailColor = 16765567;
		d.trailColor2 = 16728096;
		d.trailSize = 2;
		d.trailDensity = 6;
		d.trailLifetimeMs = 600;
		d.trailGravity = 0;
		d.trailTexture = null;
		d.clickEffect = "NONE";
		d.clickColor = 16777215;
		d.clickCount = 12;
		d.clickSize = 2;
		d.mouseFxTitle = true;
		d.mouseFxPause = true;
		d.mouseFxOptions = true;
		d.mouseFxMods = true;
		d.mouseFxOther = false;
		d.pauseMenu.enabled = false;
		d.pauseMenu.mode = "DECORATE";
		d.pauseMenu.background = "KEEP";
		d.pauseMenu.image = null;
		d.pauseMenu.imageScaling = "COVER";
		d.pauseMenu.color = 1052692;
		d.pauseMenu.gradientTopColor = 1976906;
		d.pauseMenu.gradientBottomColor = 526348;
		d.pauseMenu.overlayColor = 0;
		d.pauseMenu.overlayOpacity = 0;
		d.pauseMenu.blur = false;
		d.pauseMenu.vignette = false;
		d.pauseMenu.vignetteStrength = 60;
		d.pauseMenu.particles = false;
		d.optionsMenu.enabled = false;
		d.optionsMenu.mode = "DECORATE";
		d.optionsMenu.background = "KEEP";
		d.optionsMenu.image = null;
		d.optionsMenu.imageScaling = "COVER";
		d.optionsMenu.color = 1052692;
		d.optionsMenu.gradientTopColor = 1976906;
		d.optionsMenu.gradientBottomColor = 526348;
		d.optionsMenu.overlayColor = 0;
		d.optionsMenu.overlayOpacity = 0;
		d.optionsMenu.blur = false;
		d.optionsMenu.vignette = false;
		d.optionsMenu.vignetteStrength = 60;
		d.optionsMenu.particles = false;
		d.modsMenu.enabled = false;
		d.modsMenu.mode = "DECORATE";
		d.modsMenu.background = "KEEP";
		d.modsMenu.image = null;
		d.modsMenu.imageScaling = "COVER";
		d.modsMenu.color = 1052692;
		d.modsMenu.gradientTopColor = 1976906;
		d.modsMenu.gradientBottomColor = 526348;
		d.modsMenu.overlayColor = 0;
		d.modsMenu.overlayOpacity = 0;
		d.modsMenu.blur = false;
		d.modsMenu.vignette = false;
		d.modsMenu.vignetteStrength = 60;
		d.modsMenu.particles = false;
		return d;
	}
}