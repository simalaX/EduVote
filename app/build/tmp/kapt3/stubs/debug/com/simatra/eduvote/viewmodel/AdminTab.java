package com.simatra.eduvote.viewmodel;

import androidx.lifecycle.ViewModel;
import com.simatra.eduvote.data.models.*;
import com.simatra.eduvote.data.repository.EduVoteRepository;
import com.simatra.eduvote.data.repository.Result;
import com.simatra.eduvote.utils.SessionManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Lcom/simatra/eduvote/viewmodel/AdminTab;", "", "(Ljava/lang/String;I)V", "OVERVIEW", "VOTERS", "CANDIDATES", "RESULTS", "CONTROL", "ADMINS", "app_debug"})
public enum AdminTab {
    /*public static final*/ OVERVIEW /* = new OVERVIEW() */,
    /*public static final*/ VOTERS /* = new VOTERS() */,
    /*public static final*/ CANDIDATES /* = new CANDIDATES() */,
    /*public static final*/ RESULTS /* = new RESULTS() */,
    /*public static final*/ CONTROL /* = new CONTROL() */,
    /*public static final*/ ADMINS /* = new ADMINS() */;
    
    AdminTab() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.simatra.eduvote.viewmodel.AdminTab> getEntries() {
        return null;
    }
}