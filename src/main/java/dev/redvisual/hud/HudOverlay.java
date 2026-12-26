package dev.redvisual.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * Cosmetic client-side overlay: watermark, FPS and player coordinates.
 * Registered after vanilla overlays so it respects the vanilla HUD visibility setting.
 */
public final class HudOverlay {
    private static final int PANEL = 0xD9101010;
    private static final int ACCENT = 0xFFFF3434;
    private static final int PRIMARY = 0xFFF4F4F4;
    private static final int MUTED = 0xFFB8B8B8;

    private HudOverlay() {}

    public static void register() {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("redvisual", "hud");
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.MISC_OVERLAYS,
                id,
                HudOverlay::render
        );
    }

    private static void render(GuiGraphics graphics, net.minecraft.client.DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.options.hideGui) {
            return;
        }

        int x = 8;
        int y = 8;
        int width = 154;
        int height = 48;

        graphics.fill(x, y, x + width, y + height, PANEL);
        graphics.fill(x, y, x + 3, y + height, ACCENT);

        graphics.drawString(client.font, Component.literal("RedVisual"), x + 10, y + 7, ACCENT, true);
        graphics.drawString(client.font, Component.literal("FPS: " + client.getFps()), x + 10, y + 21, PRIMARY, true);

        String coords = String.format("XYZ: %d %d %d",
                (int) Math.floor(client.player.getX()),
                (int) Math.floor(client.player.getY()),
                (int) Math.floor(client.player.getZ()));
        graphics.drawString(client.font, Component.literal(coords), x + 10, y + 34, MUTED, true);
    }
}
