package com.example.workmate_test_app.di;

@javax.inject.Singleton()
@dagger.Component(modules = {com.example.workmate_test_app.di.AppModule.class, com.example.mainscreen.di.MainFeatureModule.class})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b"}, d2 = {"Lcom/example/workmate_test_app/di/AppComponent;", "Lcom/example/mainscreen/di/MainFeatureInjector;", "injectMain", "", "fragment", "Lcom/example/mainscreen/ui/MainFragment;", "mainViewModelFactory", "Lcom/example/mainscreen/ui/vm/MainViewModelFactory;", "app_debug"})
public abstract interface AppComponent extends com.example.mainscreen.di.MainFeatureInjector {
    
    @java.lang.Override()
    public abstract void injectMain(@org.jetbrains.annotations.NotNull()
    com.example.mainscreen.ui.MainFragment fragment);
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.mainscreen.ui.vm.MainViewModelFactory mainViewModelFactory();
}