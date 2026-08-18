package com.mynametag;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class MyNametagConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("mynametag.json");

	private static boolean enabled = true;

	private MyNametagConfig() {
	}

	public static boolean isEnabled() {
		return enabled;
	}

	public static void setEnabled(boolean value) {
		enabled = value;
		save();
	}

	public static void load() {
		if (!Files.exists(FILE)) {
			save();
			return;
		}

		try {
			JsonObject json = GSON.fromJson(Files.readString(FILE), JsonObject.class);
			if (json != null && json.has("enabled")) {
				enabled = json.get("enabled").getAsBoolean();
			}
		} catch (IOException | RuntimeException ignored) {
			save();
		}
	}

	private static void save() {
		JsonObject json = new JsonObject();
		json.addProperty("enabled", enabled);

		try {
			Files.writeString(FILE, GSON.toJson(json));
		} catch (IOException ignored) {
		}
	}
}
