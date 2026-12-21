package com.serilum.bottleyourxp.forge.events;

import com.serilum.bottleyourxp.events.ClickEvent;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeClickEvent {
	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onClickBottle(PlayerInteractEvent.RightClickItem e) {
		if (ClickEvent.onClickBottle(e.getEntity(), e.getLevel(), e.getHand()).getResult().equals(InteractionResult.SUCCESS)) {
			e.setCancellationResult(InteractionResult.SUCCESS);
			e.setCanceled(true);
		}
	}
}
