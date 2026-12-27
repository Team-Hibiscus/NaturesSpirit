package net.hibiscus.natures_spirit.entity;


import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DecoratedPotBlock;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;

public class CoconutEntity extends Entity implements Container {


    private final SimpleContainer inv = new SimpleContainer(1);

    public CoconutEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compoundTag) {

    }


    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {

    }


    public SimpleContainer getInv() {
        return this.inv;
    }



    @Override
    public int getContainerSize() {
        return this.inv.getContainerSize();
    }

    @Override
    public boolean isEmpty() {
        return this.inv.isEmpty();
    }

    @Override
    public ItemStack getItem(int i) {
        return this.inv.getItem(i);
    }

    @Override
    public ItemStack removeItem(int i, int amt) {
        return this.inv.removeItem(i,amt);
    }

    @Override
    public ItemStack removeItemNoUpdate(int i) {
        return this.inv.removeItemNoUpdate(i);
    }

    @Override
    public void setItem(int i, ItemStack itemStack) {
        this.inv.setItem(i, itemStack);
    }

    @Override
    public void setChanged() {
        this.inv.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inv.stillValid(player);
    }

    @Override
    public void clearContent() {
        this.inv.clearContent();
    }
}
