/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

@EventBusSubscriber
public class RklenderModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RklenderMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RK_TAB = REGISTRY.register("rk_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.rklender.rk_tab")).icon(() -> new ItemStack(RklenderModBlocks.RK_PORTALBLOCK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(RklenderModItems.PURPLE_CREEPER_SPAWN_EGG.get());
				tabData.accept(RklenderModItems.RK_DIMENSION.get());
				tabData.accept(RklenderModBlocks.RK_PORTALBLOCK.get().asItem());
				tabData.accept(RklenderModItems.SLIMEFLUID_BUCKET.get());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(RklenderModItems.PURPLE_CREEPER_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(RklenderModItems.RK_DIMENSION.get());
			tabData.accept(RklenderModItems.SLIMEFLUID_BUCKET.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(RklenderModBlocks.RK_PORTALBLOCK.get().asItem());
		}
	}
}