package net.hibiscus.natures_spirit.platform;

import net.hibiscus.natures_spirit.NaturesSpirit;
import net.hibiscus.natures_spirit.platform.services.IPlatformHelper;
import net.hibiscus.natures_spirit.platform.services.IRegistryHelper;

import java.util.ServiceLoader;

public class Services {
  public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

  private static IRegistryHelper registry = null;

  public static IRegistryHelper registry() {
    if (registry == null) {
      registry = load(IRegistryHelper.class);
      return registry;
    }
    return registry;
  }

  public static <T> T load(Class<T> clazz) {
    final T loadedService = ServiceLoader.load(clazz).findFirst().orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
    NaturesSpirit.LOG.debug("Loaded {} for service {}", loadedService, clazz);
    return loadedService;
  }
}
