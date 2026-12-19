package net.hibiscus.natures_spirit;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.hibiscus.natures_spirit.platform.FabricRegistryHelper;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;


public class NSFabricItemGroups {

  public static final ResourceKey<CreativeModeTab> NS_ITEM_GROUP = register("ns_item_group");

  public static void registerItemGroup() {

    if (NSConfig.creativeTab) {
      build(
          NS_ITEM_GROUP,
          FabricItemGroup.builder().title(Component.translatable("itemGroup." + MOD_ID + ".item_group")).icon(() -> new ItemStack(NSBlocks.REDWOOD_TREE_SET.getSapling().get())).displayItems((itemDisplayParameters, output) -> {
            output.acceptAll(FabricRegistryHelper.ITEMS.stream().map((itemSupplier -> itemSupplier.get().getDefaultInstance())).toList());
          }).build()
      );
    }
  }

  private static ResourceKey<CreativeModeTab> register(String name) {
    return ResourceKey.create(Registries.CREATIVE_MODE_TAB, NaturesSpirit.id(name));
  }

  private static void build(ResourceKey<CreativeModeTab> key, CreativeModeTab itemGroup) {
    Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, itemGroup);
  }
}
