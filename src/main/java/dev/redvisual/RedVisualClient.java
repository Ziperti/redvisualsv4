package dev.redvisual;

import dev.redvisual.hud.HudOverlay;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RedVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "redvisual";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        HudOverlay.register();
        LOGGER.info("RedVisual 1.0.0 initialized for Minecraft 1.21.11");
    }
}
