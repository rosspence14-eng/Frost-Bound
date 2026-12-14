package io.github.rosspence14_eng.frostbound;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.neoforged.fml.common.Mod;

/** Entry point for Frostbound. Gameplay registrations will be added incrementally. */
@Mod(Frostbound.MOD_ID)
public final class Frostbound {
    public static final String MOD_ID = "frostbound";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public Frostbound() {
        LOGGER.info("Frostbound is initializing");
    }
}
