package com.simatra.eduvote.viewmodel;

import com.simatra.eduvote.data.repository.EduVoteRepository;
import com.simatra.eduvote.utils.SessionManager;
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
    "KotlinInternalInJava"
})
public final class EduVoteViewModel_Factory implements Factory<EduVoteViewModel> {
  private final Provider<EduVoteRepository> repositoryProvider;

  private final Provider<SessionManager> sessionProvider;

  public EduVoteViewModel_Factory(Provider<EduVoteRepository> repositoryProvider,
      Provider<SessionManager> sessionProvider) {
    this.repositoryProvider = repositoryProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public EduVoteViewModel get() {
    return newInstance(repositoryProvider.get(), sessionProvider.get());
  }

  public static EduVoteViewModel_Factory create(Provider<EduVoteRepository> repositoryProvider,
      Provider<SessionManager> sessionProvider) {
    return new EduVoteViewModel_Factory(repositoryProvider, sessionProvider);
  }

  public static EduVoteViewModel newInstance(EduVoteRepository repository, SessionManager session) {
    return new EduVoteViewModel(repository, session);
  }
}
