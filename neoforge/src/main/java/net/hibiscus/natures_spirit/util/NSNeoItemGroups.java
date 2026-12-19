package net.hibiscus.natures_spirit.util;

import net.hibiscus.natures_spirit.NSNeoConfig;
import net.hibiscus.natures_spirit.platform.NeoForgeRegistryHelper;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;


public class NSNeoItemGroups {

  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> NS_ITEM_GROUP = CREATIVE_MODE_TABS.register("ns_item_group", () -> CreativeModeTab.builder().icon(() -> new ItemStack(NSBlocks.REDWOOD_TREE_SET.getSapling().get())).title(Component.translatable("itemGroup.natures_spirit.item_group")).displayItems((pParameters, pOutput) -> {
        if (NSNeoConfig.creativeTab) {
          pOutput.acceptAll(NeoForgeRegistryHelper.ITEMS.getEntries().stream().map(itemRegistryObject -> new ItemStack(itemRegistryObject.get())).toList());
        }
      }).build()
  );
}
