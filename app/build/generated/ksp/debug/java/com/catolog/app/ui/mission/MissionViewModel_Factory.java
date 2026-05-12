package com.catolog.app.ui.mission;

import com.catolog.data.repository.MissionRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class MissionViewModel_Factory implements Factory<MissionViewModel> {
  private final Provider<MissionRepository> repositoryProvider;

  public MissionViewModel_Factory(Provider<MissionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MissionViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static MissionViewModel_Factory create(
      javax.inject.Provider<MissionRepository> repositoryProvider) {
    return new MissionViewModel_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static MissionViewModel_Factory create(Provider<MissionRepository> repositoryProvider) {
    return new MissionViewModel_Factory(repositoryProvider);
  }

  public static MissionViewModel newInstance(MissionRepository repository) {
    return new MissionViewModel(repository);
  }
}
