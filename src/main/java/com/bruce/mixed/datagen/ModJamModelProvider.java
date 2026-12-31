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

/**
 * 根据模板 models/block/jam/jam_bottle_full.json 为每种果酱生成果酱瓶方块模型：
 *  - 完整模型 jam_bottle_&lt;果酱名&gt;（剩余份数 = portions）
 *  - 每少一份果酱生成一个液面更低的模型 jam_bottle_&lt;果酱名&gt;_&lt;剩余份数&gt;
 * 只替换贴图引用并缩放模板中名为 "jam" 的元素，不需要为每种果酱/每个液面手动复制模型文件。
 */
public class ModJamModelProvider implements DataProvider {
    private static final String TEMPLATE_PATH = "/assets/mixed_delight/models/block/jam/jam_bottle_full.json";
    private static final String[] SIDE_FACES = {"north", "east", "south", "west"};
    private final PackOutput output;

    public ModJamModelProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        Path resourceRoot = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK);
        JsonObject template = loadTemplate();
        List<CompletableFuture<?>> futures = new ArrayList<>();
        for (JamType jam : ModJams.JAMS.values()) {
            for (int remaining = 1; remaining <= jam.portions(); remaining++) {
                futures.add(writeModel(cache, resourceRoot, template, jam, remaining));
            }
        }
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    private static CompletableFuture<?> writeModel(CachedOutput cache, Path resourceRoot, JsonObject template,
                                                   JamType jam, int remaining) {
        JsonObject model = template.deepCopy();
        JsonObject textures = model.getAsJsonObject("textures");
        if (textures == null) {
            throw new IllegalStateException("Jam bottle template has no textures: " + TEMPLATE_PATH);
        }
        textures.addProperty("3", jam.labelTexture().toString());
        textures.addProperty("4", jam.jamTexture().toString());
        textures.addProperty("5", jam.bottleTexture().toString());
        textures.addProperty("particle", jam.jamTexture().toString());
        // 果酱瓶贴图带有透明区域，必须使用 cutout 渲染类型，否则透明像素会渲染成黑色
        if (!model.has("render_type")) {
            model.addProperty("render_type", "minecraft:cutout");
        }
        applyJamLevel(model, jam, remaining);

        // PackOutput.Target.RESOURCE_PACK 的输出目录已经包含 assets/
        Path path = resourceRoot.resolve(MixedDelight.MOD_ID + "/models/" + jam.bottleModelPath(remaining) + ".json");
        return DataProvider.saveStable(cache, model, path);
    }

    /**
     * 按剩余份数缩放模板中名为 "jam" 的元素：
     * 降低元素顶部高度，并同步缩短四个侧面的贴图 V 范围（底部贴图保持不动），
     * 使瓶中果酱液面随份数减少而下降。
     */
    private static void applyJamLevel(JsonObject model, JamType jam, int remaining) {
        float fraction = remaining / (float) jam.portions();
        JsonArray elements = model.getAsJsonArray("elements");
        if (elements == null) {
            throw new IllegalStateException("Jam bottle template has no elements: " + TEMPLATE_PATH);
        }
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

            JsonObject faces = element.getAsJsonObject("faces");
            if (faces == null) {
                throw new IllegalStateException("Jam element in bottle template has no faces: " + TEMPLATE_PATH);
            }
            for (String faceName : SIDE_FACES) {
                JsonObject face = faces.getAsJsonObject(faceName);
                JsonArray uv = face != null ? face.getAsJsonArray("uv") : null;
                if (uv == null) {
                    throw new IllegalStateException("Jam element in bottle template is missing face/uv '"
                            + faceName + "': " + TEMPLATE_PATH);
                }
                float v1 = uv.get(1).getAsFloat();
                float v2 = uv.get(3).getAsFloat();
                uv.set(1, new JsonPrimitive(round(v2 - (v2 - v1) * fraction)));
            }
            return;
        }
        throw new IllegalStateException("Jam bottle template has no element named 'jam': " + TEMPLATE_PATH);
    }

    private static float round(float value) {
        return Math.round(value * 10000.0F) / 10000.0F;
    }

    private static JsonObject loadTemplate() {
        try (InputStream in = ModJamModelProvider.class.getResourceAsStream(TEMPLATE_PATH)) {
            if (in == null) {
                throw new IllegalStateException("Missing jam bottle template: " + TEMPLATE_PATH);
            }
            return JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read jam bottle template: " + TEMPLATE_PATH, e);
        }
    }

    @Override
    public String getName() {
        return "Jam Bottle Models";
    }
}
