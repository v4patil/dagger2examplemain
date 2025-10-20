package me.amitshekhar.dagger.learning;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0018"}, d2 = {"Lme/amitshekhar/dagger/learning/MyApplication;", "Landroid/app/Application;", "()V", "applicationComponent", "Lme/amitshekhar/dagger/learning/di/component/ApplicationComponent;", "getApplicationComponent", "()Lme/amitshekhar/dagger/learning/di/component/ApplicationComponent;", "setApplicationComponent", "(Lme/amitshekhar/dagger/learning/di/component/ApplicationComponent;)V", "databaseService", "Lme/amitshekhar/dagger/learning/data/local/DatabaseService;", "getDatabaseService", "()Lme/amitshekhar/dagger/learning/data/local/DatabaseService;", "setDatabaseService", "(Lme/amitshekhar/dagger/learning/data/local/DatabaseService;)V", "networkService", "Lme/amitshekhar/dagger/learning/data/remote/NetworkService;", "getNetworkService", "()Lme/amitshekhar/dagger/learning/data/remote/NetworkService;", "setNetworkService", "(Lme/amitshekhar/dagger/learning/data/remote/NetworkService;)V", "getDependencies", "", "onCreate", "app_debug"})
public final class MyApplication extends android.app.Application {
    public me.amitshekhar.dagger.learning.di.component.ApplicationComponent applicationComponent;
    @javax.inject.Inject()
    public me.amitshekhar.dagger.learning.data.remote.NetworkService networkService;
    @javax.inject.Inject()
    public me.amitshekhar.dagger.learning.data.local.DatabaseService databaseService;
    
    public MyApplication() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final me.amitshekhar.dagger.learning.di.component.ApplicationComponent getApplicationComponent() {
        return null;
    }
    
    public final void setApplicationComponent(@org.jetbrains.annotations.NotNull()
    me.amitshekhar.dagger.learning.di.component.ApplicationComponent p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final me.amitshekhar.dagger.learning.data.remote.NetworkService getNetworkService() {
        return null;
    }
    
    public final void setNetworkService(@org.jetbrains.annotations.NotNull()
    me.amitshekhar.dagger.learning.data.remote.NetworkService p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final me.amitshekhar.dagger.learning.data.local.DatabaseService getDatabaseService() {
        return null;
    }
    
    public final void setDatabaseService(@org.jetbrains.annotations.NotNull()
    me.amitshekhar.dagger.learning.data.local.DatabaseService p0) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    private final void getDependencies() {
    }
}