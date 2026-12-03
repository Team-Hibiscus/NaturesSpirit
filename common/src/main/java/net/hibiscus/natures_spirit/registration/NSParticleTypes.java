package net.hibiscus.natures_spirit.registration;


import net.minecraft.core.particles.SimpleParticleType;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSParticleTypes {

  public static final Supplier<SimpleParticleType> RED_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("red_maple_leaves", () -> new SimpleParticleType(false));
  public static final Supplier<SimpleParticleType> ORANGE_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("orange_maple_leaves", () -> new SimpleParticleType(false));
  public static final Supplier<SimpleParticleType> YELLOW_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("yellow_maple_leaves", () -> new SimpleParticleType(false));
  public static final Supplier<SimpleParticleType> MILK_PARTICLE = registry().registerParticleType("milk", () -> new SimpleParticleType(false));
  public static void init() {}
}
