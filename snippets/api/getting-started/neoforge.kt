package com.plasmovoice.neoforgemod

import su.plo.voice.api.server.PlasmoVoiceServer

import net.neoforged.fml.common.Mod

@Mod("neoforgemod")
class NeoForgeMod {

    // Addon class annotated with @Addon.
    private val addon = TestAddon()

    init {
        PlasmoVoiceServer.getAddonsLoader().load(addon)
    }
}
