package eu.lunarlupa.simple_starter_kit;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.slf4j.Logger;

import java.util.*;

public class GiveItems {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static void addItems(Player player) {
        List<?> itemList = KitConf.starterItems.get();
        LinkedHashMap<String, Integer> itemsToAdd = parseConfig(itemList);

        for (Map.Entry<String, Integer> entry : itemsToAdd.entrySet()) {
            String key = entry.getKey();
            Integer val = entry.getValue();
            String[] lookupName = key.split(":");
            System.out.println("A");

            if (lookupName.length > 1) give(lookupName[0], lookupName[1], val, player);
            else give("minecraft", lookupName[0], val, player);
        }

    }

    public static void give(String namespace, String itemName, int count, Player player) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(namespace, itemName);

        Item item = BuiltInRegistries.ITEM.get(location);

        if (item != Items.AIR) {
            ItemStack  stack = new ItemStack(item, count);
            ItemHandlerHelper.giveItemToPlayer(player, stack);
        } else LOGGER.atWarn().log(namespace + ":" + itemName + " could not be found.\nAre you sure there isn't a typo?");
        player.setData(Main.FIRST_JOIN, false);
    }

    public static LinkedHashMap<String, Integer> parseConfig(List<?> configList) {
        LinkedHashMap<String, Integer> items = new LinkedHashMap<>();
        ArrayList<String> test = new ArrayList<>();
        int parsedInt = 0;

        for (int i = 0; i < configList.size(); i++){
            String[] item = configList.get(i).toString().split(" ");

            if (item.length > 1 && item[1] != null && !item[1].isEmpty()) {
                try {
                    parsedInt =  Integer.parseInt(item[1]);
                } catch (NumberFormatException e) {
                    LOGGER.atError().log("Could not parse " + configList.get(i) + " as Item Optional<Integer>!");
                    LOGGER.atError().log("Please fix your config. Else this item cannot be given to Player!");
                }
            } else parsedInt = 1;

            items.put(item[0], parsedInt);
        }

        System.out.println("a");
        return items;
    }
}
