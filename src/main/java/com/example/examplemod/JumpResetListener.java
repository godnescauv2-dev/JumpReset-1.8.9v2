package com.example.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class JumpResetListener {

    private final Minecraft mc = Minecraft.getMinecraft();

    private boolean wasHurt = false;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (mc.thePlayer == null || mc.theWorld == null) {
            return;
        }

        EntityPlayer player = mc.thePlayer;

        boolean hurt = player.hurtTime > 0;

        /*
         * Detecta o início do dano.
         */
        if (hurt && !wasHurt) {

            KeyBinding.setKeyBindState(
                    mc.gameSettings.keyBindJump.getKeyCode(),
                    true
            );
        }

        /*
         * Libera o botão de pulo quando o dano termina.
         */
        if (!hurt) {

            KeyBinding.setKeyBindState(
                    mc.gameSettings.keyBindJump.getKeyCode(),
                    false
            );
        }

        wasHurt = hurt;
    }
}
