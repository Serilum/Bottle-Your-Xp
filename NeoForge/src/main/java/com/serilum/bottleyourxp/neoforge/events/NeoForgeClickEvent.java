package com.serilum.bottleyourxp.neoforge.events;

import com.serilum.bottleyourxp.events.ClickEvent;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.SubscribeEvent;

public class NeoForgeClickEvent {
	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void onClickBottle(PlayerInteractEvent.RightClickItem e) {
		if (ClickEvent.onClickBottle(e.getEntity(), e.getLevel(), e.getHand()).getResult().equals(InteractionResult.SUCCESS)) {
			e.setCancellationResult(InteractionResult.SUCCESS);
			e.setCanceled(true);
		}
	}
}
