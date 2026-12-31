package com.bruce.mixed.datagen;

import com.bruce.mixed.MixedDelight;
import com.bruce.mixed.jam.JamType;
import com.bruce.mixed.jam.ModJams;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;


public class ModJamModelProvider implements DataProvider {
    private static final String TEMPLATE_PATH = "/assets/mixed_delight/models/block/jam/jam_bottle_full.json";
    private final PackOutput output;

    public ModJamModelProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        Path resourceRoot = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK);
        String template = loadTemplate();
        List<CompletableFuture<?>> futures = new ArrayList<>();
        for (JamType jam : ModJams.JAMS.values()) {
            // 完整果酱模型
            futures.add(writeModel(cache, resourceRoot, template, jam, jam.portions(), jam.bottleBlockName()));
            // 每减少一份果酱的模型（1 ~ portions-1）
            for (int remaining = 1; remaining < jam.portions(); remaining++) {
                futures.add(writeModel(cache, resourceRoot, template, jam, remaining,
                        jam.bottleBlockName() + "_" + remaining));
            }
        }
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    private static CompletableFuture<?> writeModel(CachedOutput cache, Path resourceRoot, String template,
                                                   JamType jam, int remaining, String fileName) {
        JsonObject model = JsonParser.parseString(template).getAsJsonObject();
        JsonObject textures = model.has("textures") ? model.getAsJsonObject("textures") : new JsonObject();
        textures.addProperty("3", jam.labelTexture().toString());
        textures.addProperty("4", jam.jamTexture().toString());
        textures.addProperty("5", jam.bottleTexture().toString());
        textures.addProperty("particle", jam.jamTexture().toString());
        model.add("textures", textures);
        // 果酱瓶贴图带有透明区域，必须使用 cutout 渲染类型，否则透明像素会渲染成黑色
        if (!model.has("render_type")) {
            model.addProperty("render_type", "minecraft:cutout");
        }
        applyJamLevel(model, jam, remaining);

        // PackOutput.Target.RESOURCE_PACK 的输出目录已经包含 assets/
        Path path = resourceRoot.resolve(MixedDelight.MOD_ID + "/models/block/jam/" + fileName + ".json");
        return DataProvider.saveStable(cache, model, path);
    }

    private static void applyJamLevel(JsonObject model, JamType jam, int remaining) {
        float fraction = Math.max(0.0F, Math.min(1.0F, remaining / (float) jam.portions()));
        if (!model.has("elements") || !model.get("elements").isJsonArray()) {
            return;
        }
        JsonArray elements = model.getAsJsonArray("elements");
        for (JsonElement elementEl : elements) {
            if (!elementEl.isJsonObject()) {
                continue;
            }
            JsonObject element = elementEl.getAsJsonObject();
            if (!element.has("name") || !"jam".equals(element.get("name").getAsString())) {
                continue;
            }
            JsonArray from = element.getAsJsonArray("from");
            JsonArray to = element.getAsJsonArray("to");
            float bottom = from.get(1).getAsFloat();
            float top = to.get(1).getAsFloat();
            to.set(1, new JsonPrimitive(round(bottom + (top - bottom) * fraction)));

            if (element.has("faces") && element.get("faces").isJsonObject()) {
                JsonObject faces = element.getAsJsonObject("faces");
                for (String faceName : new String[]{"north", "east", "south", "west"}) {
                    if (!faces.has(faceName) || !faces.get(faceName).isJsonObject()) {
                        continue;
                    }
                    JsonObject face = faces.getAsJsonObject(faceName);
                    if (!face.has("uv") || !face.get("uv").isJsonArray()) {
                        continue;
                    }
                    JsonArray uv = face.getAsJsonArray("uv");
                    float v1 = uv.get(1).getAsFloat();
                    float v2 = uv.get(3).getAsFloat();
                    uv.set(1, new JsonPrimitive(round(v2 - (v2 - v1) * fraction)));
                }
            }
            return;
        }
    }

    private static float round(float value) {
        return Math.round(value * 10000.0F) / 10000.0F;
    }

    private static String loadTemplate() {
        try (InputStream in = ModJamModelProvider.class.getResourceAsStream(TEMPLATE_PATH)) {
            if (in == null) {
                throw new IllegalStateException("Missing jam bottle template: " + TEMPLATE_PATH);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read jam bottle template: " + TEMPLATE_PATH, e);
        }
    }

    @Override
    public String getName() {
        return "Jam Bottle Models";
    }
}
