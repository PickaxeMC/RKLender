/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.item.RKDimensionItem;
import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

public class RklenderModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(RklenderMod.MODID);
	public static final DeferredItem<Item> PURPLE_CREEPER_SPAWN_EGG;
	public static final DeferredItem<Item> RK_DIMENSION;
	public static final DeferredItem<Item> RK_PORTALBLOCK;
	static {
		PURPLE_CREEPER_SPAWN_EGG = register("purple_creeper_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(RklenderModEntities.PURPLE_CREEPER.get())));
		RK_DIMENSION = register("rk_dimension", RKDimensionItem::new);
		RK_PORTALBLOCK = block(RklenderModBlocks.RK_PORTALBLOCK);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}