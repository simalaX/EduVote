package com.simatra.eduvote.data.repository;

import com.simatra.eduvote.data.api.EduVoteApiService;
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
    "KotlinInternalInJava"
})
public final class EduVoteRepository_Factory implements Factory<EduVoteRepository> {
  private final Provider<EduVoteApiService> apiProvider;

  public EduVoteRepository_Factory(Provider<EduVoteApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public EduVoteRepository get() {
    return newInstance(apiProvider.get());
  }

  public static EduVoteRepository_Factory create(Provider<EduVoteApiService> apiProvider) {
    return new EduVoteRepository_Factory(apiProvider);
  }

  public static EduVoteRepository newInstance(EduVoteApiService api) {
    return new EduVoteRepository(api);
  }
}
