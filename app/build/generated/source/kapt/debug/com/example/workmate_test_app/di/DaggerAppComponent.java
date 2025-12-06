package com.example.workmate_test_app.di;

import com.example.mainscreen.di.MainFeatureModule;
import com.example.mainscreen.di.MainFeatureModule_ProvideMainViewModelFactory;
import com.example.mainscreen.ui.MainFragment;
import com.example.mainscreen.ui.MainFragment_MembersInjector;
import com.example.mainscreen.ui.vm.MainViewModelFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import javax.annotation.processing.Generated;

@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class DaggerAppComponent {
  private DaggerAppComponent() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static AppComponent create() {
    return new Builder().build();
  }

  public static final class Builder {
    private MainFeatureModule mainFeatureModule;

    private Builder() {
    }

    public Builder mainFeatureModule(MainFeatureModule mainFeatureModule) {
      this.mainFeatureModule = Preconditions.checkNotNull(mainFeatureModule);
      return this;
    }

    public AppComponent build() {
      if (mainFeatureModule == null) {
        this.mainFeatureModule = new MainFeatureModule();
      }
      return new AppComponentImpl(mainFeatureModule);
    }
  }

  private static final class AppComponentImpl implements AppComponent {
    private final AppComponentImpl appComponentImpl = this;

    private Provider<MainViewModelFactory> provideMainViewModelProvider;

    private AppComponentImpl(MainFeatureModule mainFeatureModuleParam) {

      initialize(mainFeatureModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final MainFeatureModule mainFeatureModuleParam) {
      this.provideMainViewModelProvider = DoubleCheck.provider(MainFeatureModule_ProvideMainViewModelFactory.create(mainFeatureModuleParam));
    }

    @Override
    public void injectMain(MainFragment fragment) {
      injectMainFragment(fragment);
    }

    @Override
    public MainViewModelFactory mainViewModelFactory() {
      return provideMainViewModelProvider.get();
    }

    private MainFragment injectMainFragment(MainFragment instance) {
      MainFragment_MembersInjector.injectViewModelFactory(instance, provideMainViewModelProvider.get());
      return instance;
    }
  }
}
