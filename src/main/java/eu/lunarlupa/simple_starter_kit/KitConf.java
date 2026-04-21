package eu.lunarlupa.simple_starter_kit;

import com.google.common.base.Strings;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;

import java.util.ArrayList;
import java.util.List;

public class KitConf {
    public static ConfigValue<List<? extends String>> starterItems;

    public static void init(ModConfigSpec.Builder builder) {
        builder.push("starter_items");

        builder.comment("Set the list of items you want the player to start with",
                "To set the items to give to the player declare them like this: \"modid:item NUMBER\" eg.",
                "\"minecraft:leather_cap\", \"minecraft:leather_boots\", \"create:wrench\", \"minecraft:dirt 16\"");
        starterItems = builder.defineList("starterItems", ArrayList::new, o -> !Strings.isNullOrEmpty(String.valueOf(o)));

        builder.pop();
    }

}
