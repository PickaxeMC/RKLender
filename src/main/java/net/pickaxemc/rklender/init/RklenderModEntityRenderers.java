/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.pickaxemc.rklender.init;

import net.pickaxemc.rklender.client.renderer.PurpleCreeperRenderer;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(Dist.CLIENT)
public class RklenderModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(RklenderModEntities.PURPLE_CREEPER.get(), PurpleCreeperRenderer::new);
	}
}