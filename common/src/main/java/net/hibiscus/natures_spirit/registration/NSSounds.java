package net.hibiscus.natures_spirit.registration;

import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

import static net.hibiscus.natures_spirit.platform.Services.registry;

@SuppressWarnings("unused")
public class NSSounds {

  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_ASPEN = registry().registerSoundEvent("music.overworld.aspen");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_MAPLE = registry().registerSoundEvent("music.overworld.maple");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_WISTERIA = registry().registerSoundEvent("music.overworld.wisteria");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_REDWOOD = registry().registerSoundEvent("music.overworld.redwood");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_DESERT = registry().registerSoundEvent("music.overworld.desert");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_ARID = registry().registerSoundEvent("music.overworld.arid");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_TROPICAL = registry().registerSoundEvent("music.overworld.tropical");
  public static final Supplier<SoundEvent> MUSIC_OVERWORLD_ALPINE = registry().registerSoundEvent("music.overworld.alpine");
  public static void init() {}
}
