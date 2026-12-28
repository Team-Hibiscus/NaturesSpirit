package net.hibiscus.natures_spirit.world.trunk;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hibiscus.natures_spirit.registration.NSWorldGen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageAttachment;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class DeodarTrunkPlacer extends TrunkPlacer {

  public static final MapCodec<DeodarTrunkPlacer> CODEC;

  static {
    CODEC = RecordCodecBuilder.mapCodec((instance) ->
        trunkPlacerParts(instance).and(
            IntProvider.codec(1, 16).fieldOf("branch_horizontal_length").forGetter((trunkPlacer) -> trunkPlacer.branchHorizontalLength)
        ).apply(instance, DeodarTrunkPlacer::new));
  }

  private final IntProvider branchHorizontalLength;

  public DeodarTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider branchHorizontalLength) {
    super(baseHeight, firstRandomHeight, secondRandomHeight);
    this.branchHorizontalLength = branchHorizontalLength;
  }

  protected TrunkPlacerType<?> type() {
    return NSWorldGen.DEORDAR_TRUNK_PLACER.get();
  }

  public List<FoliageAttachment> placeTrunk(LevelSimulatedReader world, BiConsumer<BlockPos, BlockState> replacer, RandomSource random, int height, BlockPos startPos, TreeConfiguration config) {
    setDirtAt(world, replacer, random, startPos.below(), config);
    List<FoliageAttachment> list = new ArrayList();
    int length = branchHorizontalLength.sample(random);

    boolean bl = true;

    MutableBlockPos mutable = new MutableBlockPos();
    Direction direction = Plane.HORIZONTAL.getRandomDirection(random);

    double slope = (double) length / (height - 2);

    for (int m = 0; m < height; ++m) {
      this.placeLog(world, replacer, random, startPos.above(m), config);
      if (m > 1 && bl) {
        direction = direction.getClockWise();
        Direction finalDirection = direction;
        Function<BlockState, BlockState> function = (state) -> (BlockState) state.trySetValue(RotatedPillarBlock.AXIS, finalDirection.getAxis());
//        list.add(this.generateBranch(world, replacer, random, height, startPos, config, function, direction, i, i < height - 1, mutable));
      }
      bl = !bl;
    }
    list.add(new FoliageAttachment(startPos.above(height), 0, false));

    return list;
  }

//  private FoliageAttachment generateBranch(LevelSimulatedReader world, BiConsumer<BlockPos, BlockState> replacer, RandomSource random, int height, BlockPos startPos, TreeConfiguration config, Function<BlockState, BlockState> withAxisFunction, Direction direction, int branchStartOffset, boolean branchBelowHeight, MutableBlockPos mutablePos) {
//    mutablePos.set(startPos).move(Direction.UP, branchStartOffset);
//    int j = this.branchHorizontalLength.sample(random) + (branchBelowHeight ? 1 : 0);
//    BlockPos blockPos = startPos.relative(direction, j).above(i);
//    int k = branchBelowHeight ? 2 : 1;
//
//    for (int l = 0; l < k; ++l) {
//      this.placeLog(world, replacer, random, mutablePos.move(direction), config, withAxisFunction);
//    }
//
//    Direction direction2 = blockPos.getY() > mutablePos.getY() ? Direction.UP : Direction.DOWN;
//
//    while (true) {
//      int m = mutablePos.distManhattan(blockPos);
//      if (m == 0) {
//        return new FoliageAttachment(blockPos.above(), 0, false);
//      }
//
//      float f = (float) Math.abs(blockPos.getY() - mutablePos.getY()) / (float) m;
//      boolean bl2 = random.nextFloat() < f;
//      mutablePos.move(bl2 ? direction2 : direction);
//      this.placeLog(world, replacer, random, mutablePos, config, bl2 ? Function.identity() : withAxisFunction);
//    }
//  }
}

