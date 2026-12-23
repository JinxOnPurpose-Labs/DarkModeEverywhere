package com.buuz135.darkmodeeverywhere;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.io.Reader;
import java.io.Writer;

/** Separate port config: never overwrite or migrate the original mod's JSON/TOML. */
public final class DarkConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("darkmodeeverywhere-26.json");
    private static final class Data { int mode = 1; }
    public static int load() {
        if (!Files.isRegularFile(FILE)) return 1;
        try (Reader reader = Files.newBufferedReader(FILE)) {
            Data data = GSON.fromJson(reader, Data.class);
            return data == null ? 1 : DarkModePolicy.validMode(data.mode);
        } catch (Exception error) {
            DarkModeEverywhere.LOGGER.warn("Cannot read port config; leaving original file untouched and using default.");
            return 1;
        }
    }
    public static void save(int mode) {
        Path temp = FILE.resolveSibling(FILE.getFileName() + ".tmp");
        try {
            Files.createDirectories(FILE.getParent());
            Data data = new Data(); data.mode = DarkModePolicy.validMode(mode);
            try (Writer writer = Files.newBufferedWriter(temp)) { GSON.toJson(data, writer); }
            try { Files.move(temp, FILE, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (java.nio.file.AtomicMoveNotSupportedException e) { Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING); }
        } catch (Exception error) {
            DarkModeEverywhere.LOGGER.warn("Cannot save port mode; selection remains in memory.");
        }
    }
    private DarkConfig() {}
}
