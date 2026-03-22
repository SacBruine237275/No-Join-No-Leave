package fr.sacbruine.nojoinnoleave;

import net.neoforged.neoforge.common.ModConfigSpec;


public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue disableShowJoinMessage =
            BUILDER.comment("Disable the message when a player joins")
                    .comment("true = message hidden, false = message shown")
                    .define("disableShowJoinMessage", true);

    public static final ModConfigSpec.BooleanValue disableShowLeaveMessage =
            BUILDER.comment("Disable the message when a player leaves")
                    .comment("true = message hidden, false = message shown")
                    .define("disableShowLeaveMessage", true);

    static final ModConfigSpec SPEC = BUILDER.build();

}
