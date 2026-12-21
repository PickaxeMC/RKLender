package net.pickaxemc.rklender.fluid;

import org.apache.logging.log4j.core.util.Source;

import net.pickaxemc.rklender.init.RklenderModItems;
import net.pickaxemc.rklender.init.RklenderModFluids;
import net.pickaxemc.rklender.init.RklenderModFluidTypes;
import net.pickaxemc.rklender.init.RklenderModBlocks;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

public abstract class SlimefluidFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> RklenderModFluidTypes.SLIMEFLUID_TYPE.get(), () -> RklenderModFluids.SLIMEFLUID.get(), () -> RklenderModFluids.FLOWING_SLIMEFLUID.get())
			.explosionResistance(100f).tickRate(10).bucket(() -> RklenderModItems.SLIMEFLUID_BUCKET.get()).block(() -> (LiquidBlock) RklenderModBlocks.SLIMEFLUID.get());

	private SlimefluidFluid() {
		super(PROPERTIES);
	}

	public static class Source extends SlimefluidFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends SlimefluidFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}