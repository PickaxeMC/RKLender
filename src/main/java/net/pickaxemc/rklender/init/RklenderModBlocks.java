/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.block.SlimefluidBlock;
import net.pickaxemc.rklender.block.RKPortalblockBlock;
import net.pickaxemc.rklender.block.RKDimensionPortalBlock;
import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class RklenderModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(RklenderMod.MODID);
	public static final DeferredBlock<Block> RK_DIMENSION_PORTAL;
	public static final DeferredBlock<Block> RK_PORTALBLOCK;
	public static final DeferredBlock<Block> SLIMEFLUID;
	static {
		RK_DIMENSION_PORTAL = register("rk_dimension_portal", RKDimensionPortalBlock::new);
		RK_PORTALBLOCK = register("rk_portalblock", RKPortalblockBlock::new);
		SLIMEFLUID = register("slimefluid", SlimefluidBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}