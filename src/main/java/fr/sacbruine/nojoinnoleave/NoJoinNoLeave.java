package fr.sacbruine.nojoinnoleave;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(NoJoinNoLeave.MODID)
public class NoJoinNoLeave {
    public static final String MODID = "nojoinnoleave";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NoJoinNoLeave(ModContainer container){
        container.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }

}
