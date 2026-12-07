/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.fluid.SlimefluidFluid;
import net.pickaxemc.rklender.RklenderMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;

public class RklenderModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, RklenderMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> SLIMEFLUID = REGISTRY.register("slimefluid", SlimefluidFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SLIMEFLUID = REGISTRY.register("flowing_slimefluid", SlimefluidFluid.Flowing::new);
}