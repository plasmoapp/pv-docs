package com.plasmovoice.neoforgemod;

import su.plo.voice.api.server.PlasmoVoiceServer;

import net.neoforged.fml.common.Mod;

@Mod("neoforgemod")
public final class NeoForgeMod {

    // Addon class annotated with @Addon.
    private final TestAddon addon = new TestAddon();

    public NeoForgeMod() {
        PlasmoVoiceServer.getAddonsLoader().load(addon);
    }
}
