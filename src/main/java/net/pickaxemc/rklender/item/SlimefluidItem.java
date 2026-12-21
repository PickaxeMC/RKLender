package net.pickaxemc.rklender.item;

import net.pickaxemc.rklender.init.RklenderModFluids;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

public class SlimefluidItem extends BucketItem {
	public SlimefluidItem(Item.Properties properties) {
		super(RklenderModFluids.SLIMEFLUID.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}