package com.simatra.eduvote.viewmodel;

import androidx.lifecycle.ViewModel;
import com.simatra.eduvote.data.models.*;
import com.simatra.eduvote.data.repository.EduVoteRepository;
import com.simatra.eduvote.data.repository.Result;
import com.simatra.eduvote.utils.SessionManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u00c6\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/simatra/eduvote/viewmodel/LandingUiState;", "", "phase", "Lcom/simatra/eduvote/data/models/ElectionPhase;", "status", "Lcom/simatra/eduvote/data/models/ElectionStatus;", "isLoading", "", "error", "", "(Lcom/simatra/eduvote/data/models/ElectionPhase;Lcom/simatra/eduvote/data/models/ElectionStatus;ZLjava/lang/String;)V", "getError", "()Ljava/lang/String;", "()Z", "getPhase", "()Lcom/simatra/eduvote/data/models/ElectionPhase;", "getStatus", "()Lcom/simatra/eduvote/data/models/ElectionStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class LandingUiState {
    @org.jetbrains.annotations.NotNull()
    private final com.simatra.eduvote.data.models.ElectionPhase phase = null;
    @org.jetbrains.annotations.Nullable()
    private final com.simatra.eduvote.data.models.ElectionStatus status = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    
    public LandingUiState(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.ElectionPhase phase, @org.jetbrains.annotations.Nullable()
    com.simatra.eduvote.data.models.ElectionStatus status, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.data.models.ElectionPhase getPhase() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.simatra.eduvote.data.models.ElectionStatus getStatus() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public LandingUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.data.models.ElectionPhase component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.simatra.eduvote.data.models.ElectionStatus component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.viewmodel.LandingUiState copy(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.ElectionPhase phase, @org.jetbrains.annotations.Nullable()
    com.simatra.eduvote.data.models.ElectionStatus status, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}