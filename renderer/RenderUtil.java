package me.deqes.util.renderer;

import me.deqes.util.renderer.arc.ArcOutlinePipeline;
import me.deqes.util.renderer.arc.ArcPipeline;
import me.deqes.util.renderer.blur.KawasePipeline;
import me.deqes.util.renderer.glass.LiquidGlassPipeline;
import me.deqes.util.renderer.outline.OutlinePipeline;
import me.deqes.util.renderer.rect.RectPipeline;
import me.deqes.util.renderer.texture.TexturePipeline;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

public class RenderUtil {
    private static final List<Runnable> OVERRIDE_TASKS = new ArrayList<>();
    private static final float Z_OVERRIDE = 0.0f;
    private static final int FIXED_GUI_SCALE = 2;

    public static int getFixedScaledWidth() {
        var window = MinecraftClient.getInstance().getWindow();
        return (int) Math.ceil((double) window.getWidth() / FIXED_GUI_SCALE);
    }

    public static int getFixedScaledHeight() {
        var window = MinecraftClient.getInstance().getWindow();
        return (int) Math.ceil((double) window.getHeight() / FIXED_GUI_SCALE);
    }

    public static float getScaleFactor() {
        var window = MinecraftClient.getInstance().getWindow();
        int currentScale = window.getScaleFactor();
        return (float) currentScale / FIXED_GUI_SCALE;
    }

    public static float convertX(float x) {
        return x * getScaleFactor();
    }

    public static float convertY(float y) {
        return y * getScaleFactor();
    }

    public static float convertSize(float size) {
        return size * getScaleFactor();
    }

    public static Matrix4f createProjection() {
        return new Matrix4f().ortho(0, (float) getFixedScaledWidth(),
                (float) getFixedScaledHeight(), 0, -1000, 1000);
    }

    public static boolean hasScreenOpen() {
        var client = MinecraftClient.getInstance();
        return client.currentScreen != null && !(client.currentScreen instanceof ChatScreen);
    }

    public static void drawRoundedRect(DrawContext context, float x, float y, float width, float height, float radius, int color,
                            boolean overrideContext) {
        drawRoundedRect(createProjection(), x, y, width, height, radius, color, overrideContext);
    }

    public static void drawRoundedRect(DrawContext context, float x, float y, float width, float height, float radius,
                            boolean overrideContext, int... colors) {
        drawRoundedRect(createProjection(), x, y, width, height, radius, radius, radius, radius, overrideContext, colors);
    }

    public static void drawRoundedRect(DrawContext context, float x, float y, float width, float height, float tl, float tr,
                            float br, float bl,
                            boolean overrideContext, int... colors) {
        drawRoundedRect(createProjection(), x, y, width, height, tl, tr, br, bl, overrideContext, colors);
    }

    public static void drawRoundedRect(Matrix4f matrix, float x, float y, float width, float height, float radius, int color,
                            boolean overrideContext) {
        drawRoundedRect(matrix, x, y, width, height, radius, radius, radius, radius, overrideContext, color);
    }

    public static void drawRoundedRect(Matrix4f matrix, float x, float y, float width, float height, float tl, float tr, float br,
                            float bl,
                            boolean overrideContext, int... colors) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> RectPipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, Z_OVERRIDE, colors));
            return;
        }
        RectPipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, Z_OVERRIDE, colors);
    }

    public static void drawRoundedRect(Matrix4f matrix, float x, float y, float width, float height, float radius,
                            boolean overrideContext, int... colors) {
        drawRoundedRect(matrix, x, y, width, height, radius, radius, radius, radius, overrideContext, colors);
    }



    public static void drawOutline(DrawContext context, float x, float y, float width, float height, float radius,
                               float thickness, int color, boolean overrideContext) {
        drawOutline(createProjection(), x, y, width, height, radius, radius, radius, radius, thickness, color,
                overrideContext);
    }

    public static void drawOutline(DrawContext context, float x, float y, float width, float height, float tl, float tr,
                               float br, float bl,
                               float thickness, int color, boolean overrideContext) {
        drawOutline(createProjection(), x, y, width, height, tl, tr, br, bl, thickness, color, overrideContext);
    }

    public static void drawOutline(DrawContext context, float x, float y, float width, float height, float radius,
                               float thickness, boolean overrideContext, int... colors) {
        drawOutline(createProjection(), x, y, width, height, radius, radius, radius, radius, thickness, overrideContext,
                colors);
    }

    public static void drawOutline(DrawContext context, float x, float y, float width, float height, float tl, float tr,
                               float br, float bl,
                               float thickness, boolean overrideContext, int... colors) {
        drawOutline(createProjection(), x, y, width, height, tl, tr, br, bl, thickness, overrideContext, colors);
    }

    public static void drawOutline(Matrix4f matrix, float x, float y, float width, float height, float radius,
                               float thickness, int color, boolean overrideContext) {
        drawOutline(matrix, x, y, width, height, radius, radius, radius, radius, thickness, color, overrideContext);
    }

    public static void drawOutline(Matrix4f matrix, float x, float y, float width, float height, float tl, float tr,
                               float br, float bl,
                               float thickness, int color, boolean overrideContext) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(
                    () -> OutlinePipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, thickness, Z_OVERRIDE, color));
            return;
        }
        OutlinePipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, thickness, Z_OVERRIDE, color);
    }

    public static void drawOutline(Matrix4f matrix, float x, float y, float width, float height, float radius,
                               float thickness, boolean overrideContext, int... colors) {
        drawOutline(matrix, x, y, width, height, radius, radius, radius, radius, thickness, overrideContext, colors);
    }

    public static void drawOutline(Matrix4f matrix, float x, float y, float width, float height, float tl, float tr,
                               float br, float bl,
                               float thickness, boolean overrideContext, int... colors) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(
                    () -> OutlinePipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, thickness, Z_OVERRIDE, colors));
            return;
        }
        OutlinePipeline.draw(matrix, x, y, width, height, tl, tr, br, bl, thickness, Z_OVERRIDE, colors);
    }

    public static void drawBlur(DrawContext context, float x, float y, float width, float height, float radius,
                            float strength, boolean overrideContext) {
        Matrix4f projection = createProjection();
        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> KawasePipeline.draw(projection, x, y, width, height, radius, strength, Z_OVERRIDE));
            return;
        }
        KawasePipeline.draw(projection, x, y, width, height, radius, strength, Z_OVERRIDE);
    }

    public static void drawArc(DrawContext context, float x, float y, float size, float thickness, float degree,
                           float rotation, int color, boolean overrideContext) {
        drawArc(createProjection(), x, y, size, thickness, degree, rotation, color, overrideContext);
    }

    public static void drawArc(DrawContext context, float x, float y, float size, float thickness, float degree,
                           float rotation, boolean overrideContext, int... colors) {
        drawArc(createProjection(), x, y, size, thickness, degree, rotation, overrideContext, colors);
    }

    public static void drawArc(Matrix4f matrix, float x, float y, float size, float thickness, float degree, float rotation,
                           int color, boolean overrideContext) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> ArcPipeline.draw(matrix, x, y, size, thickness, degree, rotation, Z_OVERRIDE, color));
            return;
        }
        ArcPipeline.draw(matrix, x, y, size, thickness, degree, rotation, Z_OVERRIDE, color);
    }

    public static void drawArc(Matrix4f matrix, float x, float y, float size, float thickness, float degree, float rotation,
                           boolean overrideContext, int... colors) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> ArcPipeline.draw(matrix, x, y, size, thickness, degree, rotation, Z_OVERRIDE, colors));
            return;
        }
        ArcPipeline.draw(matrix, x, y, size, thickness, degree, rotation, Z_OVERRIDE, colors);
    }

    public static void arcOutline(DrawContext context, float x, float y, float size, float arcThickness,
                                  float degree, float rotation, float outlineThickness, int fillColor, int outlineColor,
                                  boolean overrideContext) {
        arcOutline(createProjection(), x, y, size, arcThickness, degree, rotation, outlineThickness, fillColor,
                outlineColor, overrideContext);
    }

    public static void arcOutline(Matrix4f matrix, float x, float y, float size, float arcThickness,
                                  float degree, float rotation, float outlineThickness, int fillColor, int outlineColor,
                                  boolean overrideContext) {
        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> ArcOutlinePipeline.draw(matrix, x, y, size, arcThickness, degree, rotation,
                    outlineThickness, fillColor, outlineColor, Z_OVERRIDE));
            return;
        }
        ArcOutlinePipeline.draw(matrix, x, y, size, arcThickness, degree, rotation, outlineThickness, fillColor, outlineColor,
                Z_OVERRIDE);
    }

    public static void drawTexture(DrawContext context, float x, float y, float size, Identifier texture, int color,
                             float radius, boolean overrideContext) {
        drawTexture(createProjection(), x, y, size, texture, color, radius, overrideContext);
    }

    public static void drawTexture(Matrix4f matrix, float x, float y, float size, Identifier texture, int color, float radius,
                             boolean overrideContext) {
        var client = MinecraftClient.getInstance();
        var tex = client.getTextureManager().getTexture(texture);
        if (tex != null) {
            if (overrideContext) {
                OVERRIDE_TASKS.add(
                        () -> TexturePipeline.draw(matrix, x, y, size, tex.getGlTextureView(), color, radius, Z_OVERRIDE));
                return;
            }
            TexturePipeline.draw(matrix, x, y, size, tex.getGlTextureView(), color, radius, Z_OVERRIDE);
        }
    }






    public static void drawLiquidGlass(DrawContext context, float x, float y, float width, float height,
                                   float squirt, float power, float radius, int color, boolean overrideContext) {

        Matrix4f projection = createProjection();
        float[] radii = new float[] { radius * squirt / 2.0f, radius * squirt / 2.0f, radius * squirt / 2.0f,
                radius * squirt / 2.0f };
        float globalAlpha = ((color >> 24) & 0xFF) / 255.0f;
        float fresnelPower = height == 240.0f ? 100.0f : 50.0f;
        int fresnelColor = color | 0xFF000000;
        float baseAlpha = 1.0f;
        boolean fresnelInvert = true;
        float fresnelMix = 0.0f;
        float distortStrength = power;

        if (overrideContext) {
            OVERRIDE_TASKS.add(() -> LiquidGlassPipeline.draw(
                    projection, x, y, width, height, radii, color, globalAlpha, fresnelPower,
                    fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, Z_OVERRIDE));
            return;
        }
        LiquidGlassPipeline.draw(
                projection, x, y, width, height, radii, color, globalAlpha, fresnelPower,
                fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, Z_OVERRIDE);
    }



    public static void addOverrideTask(Runnable task) {
        OVERRIDE_TASKS.add(task);
    }

    public static void renderOverrides(DrawContext context) {
        if (OVERRIDE_TASKS.isEmpty())
            return;

        GL11.glDisable(GL11.GL_DEPTH_TEST);
        OVERRIDE_TASKS.forEach(Runnable::run);
        OVERRIDE_TASKS.clear();
        GL11.glEnable(GL11.GL_DEPTH_TEST);
    }

    public static void clearOverrideTasks() {
        OVERRIDE_TASKS.clear();
    }

    public static boolean hasOverrideTasks() {
        return !OVERRIDE_TASKS.isEmpty();
    }

    public static boolean isOverrideActive() {
        var client = MinecraftClient.getInstance();
        return client.currentScreen == null || client.currentScreen instanceof ChatScreen;
    }
}
