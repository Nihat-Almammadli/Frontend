package com.catolog.app.ui.profile;

import com.catolog.app.data.repository.AuthRepository;
import com.catolog.app.data.repository.ProfileRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<ProfileRepository> profileRepoProvider;

  private final Provider<AuthRepository> authRepoProvider;

  public ProfileViewModel_Factory(Provider<ProfileRepository> profileRepoProvider,
      Provider<AuthRepository> authRepoProvider) {
    this.profileRepoProvider = profileRepoProvider;
    this.authRepoProvider = authRepoProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(profileRepoProvider.get(), authRepoProvider.get());
  }

  public static ProfileViewModel_Factory create(
      javax.inject.Provider<ProfileRepository> profileRepoProvider,
      javax.inject.Provider<AuthRepository> authRepoProvider) {
    return new ProfileViewModel_Factory(Providers.asDaggerProvider(profileRepoProvider), Providers.asDaggerProvider(authRepoProvider));
  }

  public static ProfileViewModel_Factory create(Provider<ProfileRepository> profileRepoProvider,
      Provider<AuthRepository> authRepoProvider) {
    return new ProfileViewModel_Factory(profileRepoProvider, authRepoProvider);
  }

  public static ProfileViewModel newInstance(ProfileRepository profileRepo,
      AuthRepository authRepo) {
    return new ProfileViewModel(profileRepo, authRepo);
  }
}
