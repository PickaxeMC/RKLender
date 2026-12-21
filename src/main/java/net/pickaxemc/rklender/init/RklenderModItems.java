package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.item.SlimefluidItem;
import net.pickaxemc.rklender.item.RKDimensionItem;
import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.transfer.fluid.BucketResourceHandler;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

@EventBusSubscriber
public class RklenderModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(RklenderMod.MODID);
	public static final DeferredItem<Item> PURPLE_CREEPER_SPAWN_EGG;
	public static final DeferredItem<Item> RK_DIMENSION;
	public static final DeferredItem<Item> RK_PORTALBLOCK;
	public static final DeferredItem<Item> SLIMEFLUID_BUCKET;
	static {
		PURPLE_CREEPER_SPAWN_EGG = register("purple_creeper_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(RklenderModEntities.PURPLE_CREEPER.get())));
		RK_DIMENSION = register("rk_dimension", RKDimensionItem::new);
		RK_PORTALBLOCK = block(RklenderModBlocks.RK_PORTALBLOCK);
		SLIMEFLUID_BUCKET = register("slimefluid_bucket", SlimefluidItem::new);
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

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.Fluid.ITEM, (stack, access) -> new BucketResourceHandler(access), SLIMEFLUID_BUCKET.get());
	}
}