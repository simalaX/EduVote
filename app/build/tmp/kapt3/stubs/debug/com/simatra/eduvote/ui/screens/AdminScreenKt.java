package com.simatra.eduvote.ui.screens;

import androidx.compose.foundation.*;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.navigation.NavController;
import com.simatra.eduvote.data.models.*;
import com.simatra.eduvote.navigation.Screen;
import com.simatra.eduvote.ui.components.*;
import com.simatra.eduvote.ui.theme.*;
import com.simatra.eduvote.viewmodel.AdminTab;
import com.simatra.eduvote.viewmodel.EduVoteViewModel;
import java.util.Calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000T\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007\u001a\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\u001a\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a\u001e\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\u001a(\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0003\u001a$\u0010\u001e\u001a\u00020\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0001H\u0003\u001a&\u0010 \u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a:\u0010$\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00012\u0006\u0010&\u001a\u00020\u00022\u0012\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"AVATARS", "", "", "MUST_POSITIONS", "MUST_SCHOOLS", "AdminRow", "", "index", "", "admin", "Lcom/simatra/eduvote/data/models/AdminUser;", "onDelete", "Lkotlin/Function0;", "AdminScreen", "navController", "Landroidx/navigation/NavController;", "vm", "Lcom/simatra/eduvote/viewmodel/EduVoteViewModel;", "AdminsTab", "admins", "CandidateRow", "candidate", "Lcom/simatra/eduvote/data/models/Candidate;", "CandidatesTab", "candidates", "ControlTab", "status", "Lcom/simatra/eduvote/data/models/ElectionStatus;", "onReset", "OverviewTab", "ResultsTab", "positions", "VoterRow", "voter", "Lcom/simatra/eduvote/data/models/Voter;", "onDeleteVote", "VotersTab", "voters", "search", "onSearch", "Lkotlin/Function1;", "app_debug"})
public final class AdminScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> MUST_SCHOOLS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> MUST_POSITIONS = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> AVATARS = null;
    
    @androidx.compose.runtime.Composable()
    public static final void AdminScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.viewmodel.EduVoteViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void OverviewTab(com.simatra.eduvote.data.models.ElectionStatus status) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void VotersTab(java.util.List<com.simatra.eduvote.data.models.Voter> voters, java.lang.String search, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSearch, com.simatra.eduvote.viewmodel.EduVoteViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void VoterRow(int index, com.simatra.eduvote.data.models.Voter voter, kotlin.jvm.functions.Function0<kotlin.Unit> onDeleteVote) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CandidatesTab(java.util.List<com.simatra.eduvote.data.models.Candidate> candidates, com.simatra.eduvote.viewmodel.EduVoteViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CandidateRow(com.simatra.eduvote.data.models.Candidate candidate, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ResultsTab(java.util.List<java.lang.String> positions, java.util.List<com.simatra.eduvote.data.models.Candidate> candidates) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ControlTab(com.simatra.eduvote.data.models.ElectionStatus status, com.simatra.eduvote.viewmodel.EduVoteViewModel vm, kotlin.jvm.functions.Function0<kotlin.Unit> onReset) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminsTab(java.util.List<com.simatra.eduvote.data.models.AdminUser> admins, com.simatra.eduvote.viewmodel.EduVoteViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminRow(int index, com.simatra.eduvote.data.models.AdminUser admin, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
}