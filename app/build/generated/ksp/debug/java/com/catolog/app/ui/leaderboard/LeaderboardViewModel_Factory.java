package com.catolog.app.ui.leaderboard;

import com.catolog.app.data.repository.LeaderboardRepository;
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
public final class LeaderboardViewModel_Factory implements Factory<LeaderboardViewModel> {
  private final Provider<LeaderboardRepository> repoProvider;

  public LeaderboardViewModel_Factory(Provider<LeaderboardRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public LeaderboardViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static LeaderboardViewModel_Factory create(
      javax.inject.Provider<LeaderboardRepository> repoProvider) {
    return new LeaderboardViewModel_Factory(Providers.asDaggerProvider(repoProvider));
  }

  public static LeaderboardViewModel_Factory create(Provider<LeaderboardRepository> repoProvider) {
    return new LeaderboardViewModel_Factory(repoProvider);
  }

  public static LeaderboardViewModel newInstance(LeaderboardRepository repo) {
    return new LeaderboardViewModel(repo);
  }
}
