package com.serilum.bottleyourxp.forge.events;

import com.serilum.bottleyourxp.events.ClickEvent;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.eventbus.api.listener.Priority;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

import java.lang.invoke.MethodHandles;

public class ForgeClickEvent {
	public static void registerEventsInBus() {
		// BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeClickEvent.class);

		PlayerInteractEvent.RightClickItem.BUS.addListener(Priority.HIGH, ForgeClickEvent::onClickBottle);
	}

	@SubscribeEvent(priority = Priority.HIGH)
	public static boolean onClickBottle(PlayerInteractEvent.RightClickItem e) {
		if (ClickEvent.onClickBottle(e.getEntity(), e.getLevel(), e.getHand()).equals(InteractionResult.SUCCESS)) {
			e.setCancellationResult(InteractionResult.SUCCESS);
			return true;
		}

		return false;
	}
}
