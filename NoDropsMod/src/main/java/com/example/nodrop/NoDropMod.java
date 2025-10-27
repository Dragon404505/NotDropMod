package com.example.nodrop;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.TextComponent;

@Mod("nodropmod")
public class NoDropMod {

    public NoDropMod() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onItemToss(ItemTossEvent event) {
        Player player = event.getPlayer();

        if (player != null && !player.level.isClientSide) {
            event.setCanceled(true);
            player.displayClientMessage(new TextComponent("❌ Вы не можете выбрасывать предметы!"), true);
        }
    }
}
