package bagelman47.forgotten.com;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

import org.lwjgl.util.tinyfd.TinyFileDialogs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FORGOTTEN implements ModInitializer, PreLaunchEntrypoint {
	public static final String MOD_ID = "forgotten";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final String MESSAGE = "Aren't you forgetting something important?";
	private static final String YES_MESSAGE = "Then don't play minecraft.";

	/** runny before minecraft */
	@Override
	public void onPreLaunch() {
		if (FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT) {
			return;
		}

		boolean yes;
		try {
			yes = TinyFileDialogs.tinyfd_messageBox("ERROR", sanitize(MESSAGE), "yesno", "error", false);
		} catch (Throwable t) {
			LOGGER.error("Failed to show message box", t);
			return;
		}

		if (yes) {
			try {
				TinyFileDialogs.tinyfd_messageBox("ERROR", sanitize(YES_MESSAGE), "ok", "error", true);
			} catch (Throwable t) {
				LOGGER.error("Failed to show message box", t);
			}
			System.exit(0);
		}
	}

	/** tinyfd no likey normal quote */
	private static String sanitize(String s) {
		return s.replace('\'', '\u2019').replace('"', '\u201D');
	}

	@Override
	public void onInitialize() {

		LOGGER.error(MESSAGE);
	}
}
