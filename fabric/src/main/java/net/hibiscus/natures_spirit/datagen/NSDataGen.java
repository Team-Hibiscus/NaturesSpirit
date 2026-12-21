package net.hibiscus.natures_spirit.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.NotNull;

import static net.hibiscus.natures_spirit.NaturesSpirit.MOD_ID;

public class NSDataGen implements DataGeneratorEntrypoint {

  @Override
  public void onInitializeDataGenerator(@NotNull FabricDataGenerator fabricDataGenerator) {
    FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

    pack.addProvider(NSWorldGenerator::new);
    pack.addProvider(NSModelGenerator::new);
    pack.addProvider(NSLangGenerator::new);
    pack.addProvider(NSRecipeGenerator::new);
    pack.addProvider(NSBlockLootTableProvider::new);
    NSBlockTagGenerator blockTagProvider = pack.addProvider(NSBlockTagGenerator::new);
    pack.addProvider((output, registries) -> new NSItemTagGenerator(output, registries, blockTagProvider));
  }

  @Override
  public void buildRegistry(@NotNull RegistrySetBuilder registryBuilder) {
    registryBuilder.add(Registries.CONFIGURED_FEATURE, NSConfiguredFeatures::bootstrap);
    registryBuilder.add(Registries.PLACED_FEATURE, NSPlacedFeatures::bootstrap);
  }


  @Override
  public String getEffectiveModId() {
    return MOD_ID;
  }
}

