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
public final class LeaderboardRepository_Factory implements Factory<LeaderboardRepository> {
  private final Provider<ApiService> apiProvider;

  public LeaderboardRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public LeaderboardRepository get() {
    return newInstance(apiProvider.get());
  }

  public static LeaderboardRepository_Factory create(Provider<ApiService> apiProvider) {
    return new LeaderboardRepository_Factory(apiProvider);
  }

  public static LeaderboardRepository newInstance(ApiService api) {
    return new LeaderboardRepository(api);
  }
}
