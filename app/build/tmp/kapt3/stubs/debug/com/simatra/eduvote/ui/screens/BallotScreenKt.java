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
import com.simatra.eduvote.data.models.Candidate;
import com.simatra.eduvote.navigation.Screen;
import com.simatra.eduvote.ui.components.*;
import com.simatra.eduvote.ui.theme.*;
import com.simatra.eduvote.viewmodel.EduVoteViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u001a<\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003\u001aT\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003\u001a$\u0010\u0016\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003\u00a8\u0006\u0019"}, d2 = {"BallotScreen", "", "navController", "Landroidx/navigation/NavController;", "vm", "Lcom/simatra/eduvote/viewmodel/EduVoteViewModel;", "BallotSection", "position", "", "candidates", "", "Lcom/simatra/eduvote/data/models/Candidate;", "selectedId", "onSelect", "Lkotlin/Function1;", "ConfirmVoteDialog", "positions", "selections", "", "onConfirm", "Lkotlin/Function0;", "onDismiss", "SubmittedScreen", "onHome", "onResults", "app_debug"})
public final class BallotScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void BallotScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.viewmodel.EduVoteViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BallotSection(java.lang.String position, java.util.List<com.simatra.eduvote.data.models.Candidate> candidates, java.lang.String selectedId, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSelect) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ConfirmVoteDialog(java.util.List<java.lang.String> positions, java.util.List<com.simatra.eduvote.data.models.Candidate> candidates, java.util.Map<java.lang.String, java.lang.String> selections, kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SubmittedScreen(kotlin.jvm.functions.Function0<kotlin.Unit> onHome, kotlin.jvm.functions.Function0<kotlin.Unit> onResults) {
    }
}