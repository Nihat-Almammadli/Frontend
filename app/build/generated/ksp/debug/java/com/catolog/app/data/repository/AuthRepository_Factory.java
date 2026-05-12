package com.catolog.app.data.repository;

import com.catolog.app.data.remote.ApiService;
import com.catolog.app.util.SessionManager;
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<ApiService> apiProvider;

  private final Provider<SessionManager> sessionProvider;

  public AuthRepository_Factory(Provider<ApiService> apiProvider,
      Provider<SessionManager> sessionProvider) {
    this.apiProvider = apiProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(apiProvider.get(), sessionProvider.get());
  }

  public static AuthRepository_Factory create(javax.inject.Provider<ApiService> apiProvider,
      javax.inject.Provider<SessionManager> sessionProvider) {
    return new AuthRepository_Factory(Providers.asDaggerProvider(apiProvider), Providers.asDaggerProvider(sessionProvider));
  }

  public static AuthRepository_Factory create(Provider<ApiService> apiProvider,
      Provider<SessionManager> sessionProvider) {
    return new AuthRepository_Factory(apiProvider, sessionProvider);
  }

  public static AuthRepository newInstance(ApiService api, SessionManager session) {
    return new AuthRepository(api, session);
  }
}
