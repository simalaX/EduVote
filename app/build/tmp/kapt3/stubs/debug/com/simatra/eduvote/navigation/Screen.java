package com.simatra.eduvote.navigation;

import androidx.compose.runtime.Composable;
import androidx.navigation.NavHostController;
import com.simatra.eduvote.ui.screens.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0007\b\t\n\u000b\f\rB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Admin", "AdminLogin", "Ballot", "Landing", "Register", "Results", "VoterLogin", "Lcom/simatra/eduvote/navigation/Screen$Admin;", "Lcom/simatra/eduvote/navigation/Screen$AdminLogin;", "Lcom/simatra/eduvote/navigation/Screen$Ballot;", "Lcom/simatra/eduvote/navigation/Screen$Landing;", "Lcom/simatra/eduvote/navigation/Screen$Register;", "Lcom/simatra/eduvote/navigation/Screen$Results;", "Lcom/simatra/eduvote/navigation/Screen$VoterLogin;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$Admin;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class Admin extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.Admin INSTANCE = null;
        
        private Admin() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$AdminLogin;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class AdminLogin extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.AdminLogin INSTANCE = null;
        
        private AdminLogin() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$Ballot;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class Ballot extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.Ballot INSTANCE = null;
        
        private Ballot() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$Landing;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class Landing extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.Landing INSTANCE = null;
        
        private Landing() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$Register;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class Register extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.Register INSTANCE = null;
        
        private Register() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$Results;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class Results extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.Results INSTANCE = null;
        
        private Results() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/simatra/eduvote/navigation/Screen$VoterLogin;", "Lcom/simatra/eduvote/navigation/Screen;", "()V", "app_debug"})
    public static final class VoterLogin extends com.simatra.eduvote.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.simatra.eduvote.navigation.Screen.VoterLogin INSTANCE = null;
        
        private VoterLogin() {
        }
    }
}