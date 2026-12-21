/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.fluid.types.SlimefluidFluidType;
import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

public class RklenderModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, RklenderMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> SLIMEFLUID_TYPE = REGISTRY.register("slimefluid", SlimefluidFluidType::new);
}