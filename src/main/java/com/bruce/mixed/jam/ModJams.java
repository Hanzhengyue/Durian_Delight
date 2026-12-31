package com.bruce.mixed.jam;

import com.bruce.mixed.MixedDelight;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;
import org.slf4j.Logger;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.JarURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

/**
 * 果酱定义加载器（数据包 JSON 驱动）。
 * <p>
 * 在 {@code data/mixed_delight/jam/} 下每个 {@code <name>.json} 定义一种果酱，
 * 游戏启动时自动扫描并注册对应的方块与物品，新增果酱不需要修改 Java 代码。
 */
public final class ModJams {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String JAM_DIR = "data/" + MixedDelight.MOD_ID + "/jam";
    public static final int DEFAULT_PORTIONS = 4;
    /** 每瓶果酱份数上限（与 JamBottleBlock 的 level 方块状态范围一致） */
    public static final int MAX_PORTIONS = 16;

    /** 所有已加载的果酱定义，按文件名排序，key 为 mixed_delight:&lt;name&gt; */
    public static final Map<ResourceLocation, JamType> JAMS = loadJams();

    private ModJams() {
    }

    private static Map<ResourceLocation, JamType> loadJams() {
        // 文件名 -> JSON 内容（TreeMap 保证注册顺序稳定）
        Map<String, JsonObject> raw = new TreeMap<>();
        try {
            Enumeration<URL> urls = ModJams.class.getClassLoader().getResources(JAM_DIR);
            while (urls.hasMoreElements()) {
                URL url = urls.nextElement();
                String protocol = url.getProtocol();
                if ("file".equals(protocol)) {
                    collectFromDirectory(Path.of(url.toURI()), raw);
                } else if ("jar".equals(protocol)) {
                    collectFromJar(url, raw);
                }
            }
            if (raw.isEmpty()) {
                collectFromModFile(raw);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load jam definitions from " + JAM_DIR, e);
        }

        Map<ResourceLocation, JamType> jams = new LinkedHashMap<>();
        for (Map.Entry<String, JsonObject> entry : raw.entrySet()) {
            String fileName = entry.getKey();
            String name = fileName.substring(0, fileName.length() - ".json".length());
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MixedDelight.MOD_ID, name);
            try {
                jams.put(id, parse(id, entry.getValue()));
            } catch (Exception e) {
                throw new IllegalStateException("Invalid jam definition '" + JAM_DIR + "/" + fileName + "'", e);
            }
        }
        LOGGER.info("Loaded {} jam definition(s): {}", jams.size(), jams.keySet());
        return Collections.unmodifiableMap(jams);
    }

    private static void collectFromDirectory(Path dir, Map<String, JsonObject> raw) throws Exception {
        if (!Files.isDirectory(dir)) {
            return;
        }
        try (Stream<Path> files = Files.list(dir)) {
            for (Path file : files.sorted().toList()) {
                String fileName = file.getFileName().toString();
                if (!fileName.endsWith(".json")) {
                    continue;
                }
                try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                    raw.put(fileName, JsonParser.parseReader(reader).getAsJsonObject());
                }
            }
        }
    }

    private static void collectFromJar(URL url, Map<String, JsonObject> raw) throws Exception {
        JarURLConnection connection = (JarURLConnection) url.openConnection();
        // 不关闭 getJarFile() 返回的共享 JarFile，避免影响其他读取方
        JarFile jar = connection.getJarFile();
        String prefix = JAM_DIR + "/";
        List<JarEntry> entries = new ArrayList<>();
        Enumeration<JarEntry> e = jar.entries();
        while (e.hasMoreElements()) {
            JarEntry entry = e.nextElement();
            String entryName = entry.getName();
            if (entry.isDirectory() || !entryName.startsWith(prefix) || !entryName.endsWith(".json")) {
                continue;
            }
            if (entryName.substring(prefix.length()).contains("/")) {
                continue;
            }
            entries.add(entry);
        }
        entries.sort((a, b) -> a.getName().compareTo(b.getName()));
        for (JarEntry entry : entries) {
            String fileName = entry.getName().substring(prefix.length());
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(jar.getInputStream(entry), StandardCharsets.UTF_8))) {
                raw.put(fileName, JsonParser.parseReader(reader).getAsJsonObject());
            }
        }
    }

    private static void collectFromModFile(Map<String, JsonObject> raw) throws Exception {
        Path dir = ModList.get().getModFileById(MixedDelight.MOD_ID).getFile().findResource(JAM_DIR.split("/"));
        if (Files.isDirectory(dir)) {
            collectFromDirectory(dir, raw);
        }
    }

    private static JamType parse(ResourceLocation id, JsonObject json) {
        Map<String, String> names = new LinkedHashMap<>();
        if (json.has("names")) {
            JsonObject namesObj = json.getAsJsonObject("names");
            for (Map.Entry<String, JsonElement> e : namesObj.entrySet()) {
                names.put(e.getKey(), e.getValue().getAsString());
            }
        }
        if (names.isEmpty() && json.has("name")) {
            names.put("en_us", json.get("name").getAsString());
        }

        int color = json.has("color") ? parseColor(json.get("color")) : 0xFFFFFF;
        int portions = json.has("portions")
                ? Math.min(MAX_PORTIONS, Math.max(1, json.get("portions").getAsInt()))
                : DEFAULT_PORTIONS;

        String ns = MixedDelight.MOD_ID;
        String path = id.getPath();
        ResourceLocation jamTexture = resource(json, "jam_texture", ns + ":block/jam/jam_" + path);
        ResourceLocation labelTexture = resource(json, "label_texture", ns + ":block/jam/label_" + path);
        ResourceLocation bottleTexture = resource(json, "bottle_texture", ns + ":block/jam/jam_bottle");
        ResourceLocation itemTexture = resource(json, "item_texture", ns + ":item/jam/jam_bottle_" + path);

        return new JamType(id, Collections.unmodifiableMap(names), color, portions,
                jamTexture, labelTexture, bottleTexture, itemTexture);
    }

    private static ResourceLocation resource(JsonObject json, String key, String defaultValue) {
        String value = json.has(key) ? json.get(key).getAsString() : defaultValue;
        return ResourceLocation.parse(value);
    }

    private static int parseColor(JsonElement element) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String s = element.getAsString().trim();
            if (s.startsWith("#")) {
                s = s.substring(1);
            } else if (s.startsWith("0x") || s.startsWith("0X")) {
                s = s.substring(2);
            }
            return Integer.parseInt(s, 16) & 0xFFFFFF;
        }
        return element.getAsInt() & 0xFFFFFF;
    }
}
