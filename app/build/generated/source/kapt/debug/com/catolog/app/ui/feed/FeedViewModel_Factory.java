package com.catolog.app.ui.feed;

import com.catolog.app.data.repository.FeedRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class FeedViewModel_Factory implements Factory<FeedViewModel> {
  private final Provider<FeedRepository> repoProvider;

  public FeedViewModel_Factory(Provider<FeedRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public FeedViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static FeedViewModel_Factory create(Provider<FeedRepository> repoProvider) {
    return new FeedViewModel_Factory(repoProvider);
  }

  public static FeedViewModel newInstance(FeedRepository repo) {
    return new FeedViewModel(repo);
  }
}
