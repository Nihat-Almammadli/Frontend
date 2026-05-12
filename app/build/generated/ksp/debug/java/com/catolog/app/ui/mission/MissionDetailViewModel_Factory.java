package com.catolog.app.ui.mission;

import androidx.lifecycle.SavedStateHandle;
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
public final class MissionDetailViewModel_Factory implements Factory<MissionDetailViewModel> {
  private final Provider<MissionRepository> repositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public MissionDetailViewModel_Factory(Provider<MissionRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public MissionDetailViewModel get() {
    return newInstance(repositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static MissionDetailViewModel_Factory create(
      javax.inject.Provider<MissionRepository> repositoryProvider,
      javax.inject.Provider<SavedStateHandle> savedStateHandleProvider) {
    return new MissionDetailViewModel_Factory(Providers.asDaggerProvider(repositoryProvider), Providers.asDaggerProvider(savedStateHandleProvider));
  }

  public static MissionDetailViewModel_Factory create(
      Provider<MissionRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new MissionDetailViewModel_Factory(repositoryProvider, savedStateHandleProvider);
  }

  public static MissionDetailViewModel newInstance(MissionRepository repository,
      SavedStateHandle savedStateHandle) {
    return new MissionDetailViewModel(repository, savedStateHandle);
  }
}
