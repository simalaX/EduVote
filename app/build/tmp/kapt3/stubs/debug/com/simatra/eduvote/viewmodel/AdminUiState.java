package com.simatra.eduvote.viewmodel;

import androidx.lifecycle.ViewModel;
import com.simatra.eduvote.data.models.*;
import com.simatra.eduvote.data.repository.EduVoteRepository;
import com.simatra.eduvote.data.repository.Result;
import com.simatra.eduvote.utils.SessionManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010)\u001a\u00020\u0012H\u00c6\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\nH\u00d6\u0001R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015\u00a8\u00060"}, d2 = {"Lcom/simatra/eduvote/viewmodel/AdminUiState;", "", "isLoading", "", "voters", "", "Lcom/simatra/eduvote/data/models/Voter;", "candidates", "Lcom/simatra/eduvote/data/models/Candidate;", "positions", "", "status", "Lcom/simatra/eduvote/data/models/ElectionStatus;", "admins", "Lcom/simatra/eduvote/data/models/AdminUser;", "error", "successMsg", "tab", "Lcom/simatra/eduvote/viewmodel/AdminTab;", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/simatra/eduvote/data/models/ElectionStatus;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/simatra/eduvote/viewmodel/AdminTab;)V", "getAdmins", "()Ljava/util/List;", "getCandidates", "getError", "()Ljava/lang/String;", "()Z", "getPositions", "getStatus", "()Lcom/simatra/eduvote/data/models/ElectionStatus;", "getSuccessMsg", "getTab", "()Lcom/simatra/eduvote/viewmodel/AdminTab;", "getVoters", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class AdminUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.simatra.eduvote.data.models.Voter> voters = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.simatra.eduvote.data.models.Candidate> candidates = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> positions = null;
    @org.jetbrains.annotations.Nullable()
    private final com.simatra.eduvote.data.models.ElectionStatus status = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.simatra.eduvote.data.models.AdminUser> admins = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String successMsg = null;
    @org.jetbrains.annotations.NotNull()
    private final com.simatra.eduvote.viewmodel.AdminTab tab = null;
    
    public AdminUiState(boolean isLoading, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.Voter> voters, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.Candidate> candidates, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> positions, @org.jetbrains.annotations.Nullable()
    com.simatra.eduvote.data.models.ElectionStatus status, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.AdminUser> admins, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String successMsg, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.viewmodel.AdminTab tab) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.Voter> getVoters() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.Candidate> getCandidates() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getPositions() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.simatra.eduvote.data.models.ElectionStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.AdminUser> getAdmins() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSuccessMsg() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.viewmodel.AdminTab getTab() {
        return null;
    }
    
    public AdminUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.Voter> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.Candidate> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.simatra.eduvote.data.models.ElectionStatus component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.simatra.eduvote.data.models.AdminUser> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.viewmodel.AdminTab component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.simatra.eduvote.viewmodel.AdminUiState copy(boolean isLoading, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.Voter> voters, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.Candidate> candidates, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> positions, @org.jetbrains.annotations.Nullable()
    com.simatra.eduvote.data.models.ElectionStatus status, @org.jetbrains.annotations.NotNull()
    java.util.List<com.simatra.eduvote.data.models.AdminUser> admins, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String successMsg, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.viewmodel.AdminTab tab) {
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