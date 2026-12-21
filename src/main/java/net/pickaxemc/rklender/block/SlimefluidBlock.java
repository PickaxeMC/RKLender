package net.pickaxemc.rklender.block;

import net.pickaxemc.rklender.init.RklenderModFluids;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.LiquidBlock;

public class SlimefluidBlock extends LiquidBlock {
	public SlimefluidBlock(BlockBehaviour.Properties properties) {
		super(RklenderModFluids.SLIMEFLUID.get(), properties.mapColor(MapColor.WATER).strength(100f).noCollision().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}
}