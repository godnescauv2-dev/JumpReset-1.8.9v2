package com.example.examplemod;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
        modid = JumpReset.MODID,
        name = JumpReset.NAME,
        version = JumpReset.VERSION,
        clientSideOnly = true
)
public class JumpReset {

    public static final String MODID = "jumpreset";
    public static final String NAME = "JumpReset";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new JumpResetListener());
    }
}
