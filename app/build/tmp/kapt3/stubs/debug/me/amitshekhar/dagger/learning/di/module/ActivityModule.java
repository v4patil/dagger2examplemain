package me.amitshekhar.dagger.learning.di.module;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lme/amitshekhar/dagger/learning/di/module/ActivityModule;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "provideContext", "Landroid/content/Context;", "app_debug"})
public final class ActivityModule {
    @org.jetbrains.annotations.NotNull()
    private final android.app.Activity activity = null;
    
    public ActivityModule(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity) {
        super();
    }
    
    @dagger.Provides()
    @me.amitshekhar.dagger.learning.di.ActivityContext()
    @org.jetbrains.annotations.NotNull()
    public final android.content.Context provideContext() {
        return null;
    }
}