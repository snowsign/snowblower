package net.snowsign.snowblower;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Snowblower implements ModInitializer {
    public static Logger LOGGER = LoggerFactory.getLogger("snowblower");

    @Override
    public void onInitialize() {
        Snowblower.LOGGER.info("Loaded");
    }
}
