package net.hibiscus.natures_spirit.registration;


import net.hibiscus.natures_spirit.util.NSHolder;
import net.hibiscus.natures_spirit.util.NSSupplier;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

public class NSParticleTypes {

  public static final NSHolder<ParticleType<?>, SimpleParticleType> RED_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("red_maple_leaves", () -> new SimpleParticleType(false));
  public static final NSHolder<ParticleType<?>, SimpleParticleType> ORANGE_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("orange_maple_leaves", () -> new SimpleParticleType(false));
  public static final NSHolder<ParticleType<?>, SimpleParticleType> YELLOW_MAPLE_LEAVES_PARTICLE = registry().registerParticleType("yellow_maple_leaves", () -> new SimpleParticleType(false));
  public static final NSHolder<ParticleType<?>, SimpleParticleType> MILK_PARTICLE = registry().registerParticleType("milk", () -> new SimpleParticleType(false));
  public static void init() {}
}
