package net.pickaxemc.rklender.client.fluid;

import net.pickaxemc.rklender.init.RklenderModFluids;
import net.pickaxemc.rklender.init.RklenderModFluidTypes;

import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.Identifier;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.renderer.block.FluidModel;

@EventBusSubscriber(Dist.CLIENT)
public class SlimefluidFluidExtension {
	@SubscribeEvent
	public static void registerRegisterFluidModels(RegisterFluidModelsEvent event) {
		event.register(new FluidModel.Unbaked(new Material(Identifier.parse("minecraft:block/slime_block")), new Material(Identifier.parse("minecraft:block/slime_block")), null, null), RklenderModFluids.SLIMEFLUID,
				RklenderModFluids.FLOWING_SLIMEFLUID);
	}

	@SubscribeEvent
	public static void registerFluidTypeExtensions(RegisterClientExtensionsEvent event) {
		event.registerFluidType(new IClientFluidTypeExtensions() {
		}, RklenderModFluidTypes.SLIMEFLUID_TYPE);
	}
}