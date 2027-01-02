package net.hibiscus.natures_spirit.items;

import net.hibiscus.natures_spirit.blocks.PizzaBlock;
import net.hibiscus.natures_spirit.blocks.block_entities.PizzaToppingVariant;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.natures_spirit.registration.NSDataComponents;
import net.hibiscus.natures_spirit.registration.NSStatTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class PizzaItem extends ItemNameBlockItem {

  public PizzaItem(Block block, Properties settings) {
    super(block, settings);
  }

  @Override
  public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
    super.appendHoverText(stack, context, tooltip, type);
    List<PizzaToppingVariant> list = stack.get(NSDataComponents.TOPPINGS.get());
    if (list != null) {
      for (PizzaToppingVariant pizzaToppingVariant : list) {
        tooltip.add(Component.translatable("block.natures_spirit.pizza." + pizzaToppingVariant.translationKey().replace(":", ".")).withStyle(ChatFormatting.GRAY));
      }
    }
  }

  @Override
  public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
    ItemStack itemStack = super.finishUsingItem(stack, world, user);
    Item pizzaSlice = this.asItem() == NSBlocks.WHOLE_PIZZA.get() ? NSBlocks.THREE_QUARTERS_PIZZA.get() : this.asItem() == NSBlocks.THREE_QUARTERS_PIZZA.get() ? NSBlocks.HALF_PIZZA.get() : this.asItem() == NSBlocks.HALF_PIZZA.get() ? NSBlocks.QUARTER_PIZZA.get() : Items.AIR;

    if (user instanceof Player holder) {
      holder.awardStat(NSStatTypes.EAT_PIZZA_SLICE.get());
      List<PizzaToppingVariant> list = stack.get(NSDataComponents.TOPPINGS.get());
      if (list != null) {
        int foodAmount = 2;
        float saturationModifier = 0.2F;
        for (PizzaToppingVariant pizzaToppingVariant : list) {
          foodAmount += pizzaToppingVariant.hunger();
          saturationModifier += pizzaToppingVariant.saturation();
        }
        holder.getFoodData().eat(foodAmount, saturationModifier);
      }
      if (holder.getAbilities().instabuild) {
        return itemStack;
      }
    }
    ItemStack itemStack1 = new ItemStack(pizzaSlice, 1);
    itemStack1.transmuteCopy(stack.getItem(), 1);
    return itemStack1;
  }

  @Override
  public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
    addBitesToPizza(stack);
  }

  public void addBitesToPizza(ItemStack pizza) {
    BlockItemStateProperties blockStateComponent = pizza.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY);
    CustomData blockEntityComponent = pizza.get(DataComponents.BLOCK_ENTITY_DATA);
    int pizzaSlice = this.asItem() == NSBlocks.WHOLE_PIZZA.get() ? 0 : this.asItem() == NSBlocks.THREE_QUARTERS_PIZZA.get() ? 1 : this.asItem() == NSBlocks.HALF_PIZZA.get() ? 2 : 3;
    pizza.set(DataComponents.BLOCK_STATE, blockStateComponent.with(PizzaBlock.BITES, pizzaSlice));
    if (blockEntityComponent == null) {
      CompoundTag nbtCompound = new CompoundTag();
      nbtCompound.putString("id", "natures_spirit:pizza_block_entity");
      pizza.set(DataComponents.BLOCK_ENTITY_DATA, CustomData.of(nbtCompound));
    }
  }
}
