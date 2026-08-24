package com.example.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

public class JumpResetListener {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onPlayerHurt(LivingHurtEvent event) {

        if (mc.thePlayer == null || mc.theWorld == null) {
            return;
        }

        if (!(event.entityLiving instanceof EntityPlayer)) {
            return;
        }

        if (event.entityLiving != mc.thePlayer) {
            return;
        }

        EntityPlayer player = mc.thePlayer;

        /*
         * Só tenta o jump reset enquanto o jogador
         * estiver no chão.
         */
        if (!player.onGround) {
            return;
        }

        /*
         * Aciona o pulo imediatamente após o evento
         * de dano ser recebido.
         */
        KeyBinding.setKeyBindState(
                mc.gameSettings.keyBindJump.getKeyCode(),
                true
        );

        /*
         * O pulo é processado pelo próprio Minecraft.
         * Liberamos a tecla imediatamente para não
         * deixar o botão artificialmente pressionado.
         */
        KeyBinding.setKeyBindState(
                mc.gameSettings.keyBindJump.getKeyCode(),
                false
        );
    }
}
