package me.amitshekhar.dagger.learning.data.local;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lme/amitshekhar/dagger/learning/data/local/DatabaseService;", "", "context", "Landroid/content/Context;", "databaseName", "", "version", "", "(Landroid/content/Context;Ljava/lang/String;I)V", "getDummyData", "app_debug"})
public final class DatabaseService {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String databaseName = null;
    private final int version = 0;
    
    @javax.inject.Inject()
    public DatabaseService(@me.amitshekhar.dagger.learning.di.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @me.amitshekhar.dagger.learning.di.DatabaseName()
    @org.jetbrains.annotations.NotNull()
    java.lang.String databaseName, @me.amitshekhar.dagger.learning.di.DatabaseVersion()
    int version) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDummyData() {
        return null;
    }
}