package org.javahound.simple_starter_kit;

import net.neoforged.neoforge.common.ModConfigSpec;
import java.util.ArrayList;
import java.util.List;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final List<String> DEFAULT_ITEMS = List.of(
            "minecraft:leather_helmet",
            "minecraft:leather_boots",
            "minecraft:cooked_beef 8",
            "minecraft:wooden_sword",
            "minecraft:wooden_pickaxe"
    );

    private static List<String> items;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> STRING_ITEMS = BUILDER
            .comment("Set the list of items you want the player to start with",
                     "To set the items to give to the player declare them like this: \"modid:item NUMBER\" eg.",
                     "\"minecraft:leather_cap\", \"minecraft:leather_boots\", \"create:wrench\", \"minecraft:dirt 16\"")
            .defineListAllowEmpty(
                    "stringItems",
                    DEFAULT_ITEMS,
                    element -> element instanceof String
            );

    public static final ModConfigSpec SPEC = BUILDER.build();

    public static List<String> getStringList() {
        return new ArrayList<>(STRING_ITEMS.get());
    }

    public static void saveNewStringList(List<String> newItems) {
        STRING_ITEMS.set(new ArrayList<>(newItems));
        SPEC.save();
    }
}
