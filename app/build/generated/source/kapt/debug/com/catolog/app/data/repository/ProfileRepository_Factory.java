package com.catolog.app.data.repository;

import com.catolog.app.data.remote.ApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
    "cast"
})
public final class ProfileRepository_Factory implements Factory<ProfileRepository> {
  private final Provider<ApiService> apiProvider;

  public ProfileRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ProfileRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ProfileRepository_Factory create(Provider<ApiService> apiProvider) {
    return new ProfileRepository_Factory(apiProvider);
  }

  public static ProfileRepository newInstance(ApiService api) {
    return new ProfileRepository(api);
  }
}
