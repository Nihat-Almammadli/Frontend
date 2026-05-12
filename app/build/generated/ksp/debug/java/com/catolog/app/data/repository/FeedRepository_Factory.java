package com.catolog.app.data.repository;

import com.catolog.app.data.remote.ApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class FeedRepository_Factory implements Factory<FeedRepository> {
  private final Provider<ApiService> apiProvider;

  public FeedRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public FeedRepository get() {
    return newInstance(apiProvider.get());
  }

  public static FeedRepository_Factory create(javax.inject.Provider<ApiService> apiProvider) {
    return new FeedRepository_Factory(Providers.asDaggerProvider(apiProvider));
  }

  public static FeedRepository_Factory create(Provider<ApiService> apiProvider) {
    return new FeedRepository_Factory(apiProvider);
  }

  public static FeedRepository newInstance(ApiService api) {
    return new FeedRepository(api);
  }
}
