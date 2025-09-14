package _60trees_.player_music;

import net.fabricmc.api.ClientModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlayerMusicClient implements ClientModInitializer {
	public static final String MOD_ID = "the-players-are-the-music";

	// some logger stuff
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("hello outdated asf java and weird gradle errors (send help)");
	}
}