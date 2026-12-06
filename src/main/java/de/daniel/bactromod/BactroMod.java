package de.daniel.bactromod;

import de.daniel.bactromod.config.Config;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(BactroMod.MOD_ID)
public class BactroMod {

    public static final String MOD_ID = "bactromod";
    public static final Logger LOGGER = LoggerFactory.getLogger("BactroMod");

    public BactroMod() {
        LOGGER.info("Initializing BactroMod (Forge port)...");
        Config.load();
    }

}
