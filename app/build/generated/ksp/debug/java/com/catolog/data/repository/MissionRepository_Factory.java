package com.catolog.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MissionRepository_Factory implements Factory<MissionRepository> {
  @Override
  public MissionRepository get() {
    return newInstance();
  }

  public static MissionRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MissionRepository newInstance() {
    return new MissionRepository();
  }

  private static final class InstanceHolder {
    static final MissionRepository_Factory INSTANCE = new MissionRepository_Factory();
  }
}
