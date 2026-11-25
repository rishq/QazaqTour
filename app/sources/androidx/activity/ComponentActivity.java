package androidx.activity;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.a;
import com.qazaqtour.qazaqtour.R;
import defpackage.c6o;
import defpackage.cg5;
import defpackage.de1;
import defpackage.dxd;
import defpackage.eg5;
import defpackage.egj;
import defpackage.f8i;
import defpackage.fgl;
import defpackage.fk;
import defpackage.fqu;
import defpackage.g0l;
import defpackage.gg5;
import defpackage.gqu;
import defpackage.h4o;
import defpackage.hg5;
import defpackage.hl20;
import defpackage.hqu;
import defpackage.hw6;
import defpackage.i3e;
import defpackage.i4o;
import defpackage.ijf;
import defpackage.il20;
import defpackage.in3;
import defpackage.iqu;
import defpackage.j7i;
import defpackage.jg5;
import defpackage.jk;
import defpackage.k530;
import defpackage.k7i;
import defpackage.kg5;
import defpackage.kzk;
import defpackage.l8i;
import defpackage.lg5;
import defpackage.ll20;
import defpackage.lzk;
import defpackage.m7i;
import defpackage.myh;
import defpackage.mzk;
import defpackage.ol20;
import defpackage.p310;
import defpackage.p8i;
import defpackage.qg9;
import defpackage.r4o;
import defpackage.rcq;
import defpackage.s96;
import defpackage.scq;
import defpackage.tfl;
import defpackage.ti6;
import defpackage.u4o;
import defpackage.u9z;
import defpackage.uj;
import defpackage.uq50;
import defpackage.v39;
import defpackage.v5o;
import defpackage.vj;
import defpackage.vs5;
import defpackage.vz9;
import defpackage.w7o;
import defpackage.xul;
import defpackage.xvh;
import defpackage.y3o;
import defpackage.yis;
import defpackage.yj;
import defpackage.yul;
import defpackage.z1;
import defpackage.z7i;
import defpackage.zfj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends lg5 implements ol20, ijf, iqu, i4o, yul, jk, r4o, w7o, v5o, c6o, kzk {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final eg5 Companion = new eg5();
    public static final /* synthetic */ int b = 0;
    private ll20 _viewModelStore;
    private final fk activityResultRegistry;
    private int contentLayoutId;
    private final ti6 contextAwareHelper;
    private final xvh defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final xvh fullyDrawnReporter$delegate;
    private boolean hasPictureInPictureSystemFeature;
    private final mzk menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final xvh onBackPressedDispatcher$delegate;
    private final xvh onBackPressedInput$delegate;
    private final CopyOnWriteArrayList<s96> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<s96> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<s96> onNewIntentListeners;
    private final CopyOnWriteArrayList<s96> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<s96> onPictureInPictureUiStateChangedListeners;
    private final CopyOnWriteArrayList<s96> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final hg5 reportFullyDrawnExecutor;
    private final gqu savedStateRegistryController;

    public ComponentActivity() {
        this.contextAwareHelper = new ti6();
        final byte b2 = 3;
        this.menuHostHelper = new mzk(new z1(this, b2));
        hqu hquVar = new hqu(this, new de1(this, (byte) 21));
        this.savedStateRegistryController = new gqu(hquVar);
        this.reportFullyDrawnExecutor = new jg5(this);
        final byte b3 = 0;
        this.fullyDrawnReporter$delegate = myh.b(new Function0(this) { // from class: ag5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ComponentActivity componentActivity = this.c;
                switch (b4) {
                    case 0:
                        return ComponentActivity.o(componentActivity);
                    case 1:
                        int i = ComponentActivity.b;
                        qg9 qg9Var = new qg9();
                        componentActivity.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    case 2:
                        int i2 = ComponentActivity.b;
                        return new kqu(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i3 = ComponentActivity.b;
                        h4o h4oVar = new h4o(new a7(componentActivity, (byte) 29));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().a(new zf5(h4oVar, componentActivity, (byte) 0));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new s41(componentActivity, h4oVar, (byte) 27));
                            }
                        }
                        return h4oVar;
                }
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new kg5(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureUiStateChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        final byte b4 = 1;
        this.onBackPressedInput$delegate = myh.b(new Function0(this) { // from class: ag5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                ComponentActivity componentActivity = this.c;
                switch (b5) {
                    case 0:
                        return ComponentActivity.o(componentActivity);
                    case 1:
                        int i = ComponentActivity.b;
                        qg9 qg9Var = new qg9();
                        componentActivity.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    case 2:
                        int i2 = ComponentActivity.b;
                        return new kqu(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i3 = ComponentActivity.b;
                        h4o h4oVar = new h4o(new a7(componentActivity, (byte) 29));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().a(new zf5(h4oVar, componentActivity, (byte) 0));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new s41(componentActivity, h4oVar, (byte) 27));
                            }
                        }
                        return h4oVar;
                }
            }
        });
        if (getLifecycle() == null) {
            k530.f("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().a(new f8i(this) { // from class: bg5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // defpackage.f8i
            public final void z4(l8i l8iVar, j7i j7iVar) {
                Window window;
                View viewPeekDecorView;
                byte b5 = b3;
                ComponentActivity componentActivity = this.c;
                switch (b5) {
                    case 0:
                        int i = ComponentActivity.b;
                        if (j7iVar == j7i.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.h(componentActivity, l8iVar, j7iVar);
                        break;
                }
            }
        });
        getLifecycle().a(new f8i(this) { // from class: bg5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // defpackage.f8i
            public final void z4(l8i l8iVar, j7i j7iVar) {
                Window window;
                View viewPeekDecorView;
                byte b5 = b4;
                ComponentActivity componentActivity = this.c;
                switch (b5) {
                    case 0:
                        int i = ComponentActivity.b;
                        if (j7iVar == j7i.ON_STOP && (window = componentActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.h(componentActivity, l8iVar, j7iVar);
                        break;
                }
            }
        });
        getLifecycle().a(new yis(this, b4));
        hquVar.d();
        uq50.C(this);
        fqu savedStateRegistry = getSavedStateRegistry();
        cg5 cg5Var = new cg5(this, b3);
        savedStateRegistry.getClass();
        savedStateRegistry.a.g(ACTIVITY_RESULT_TAG, cg5Var);
        addOnContextAvailableListener(new u4o() { // from class: dg5
            @Override // defpackage.u4o
            public final void a(ComponentActivity componentActivity) {
                ComponentActivity.j(this.a, componentActivity);
            }
        });
        final byte b5 = 2;
        this.defaultViewModelProviderFactory$delegate = myh.b(new Function0(this) { // from class: ag5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                ComponentActivity componentActivity = this.c;
                switch (b6) {
                    case 0:
                        return ComponentActivity.o(componentActivity);
                    case 1:
                        int i = ComponentActivity.b;
                        qg9 qg9Var = new qg9();
                        componentActivity.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    case 2:
                        int i2 = ComponentActivity.b;
                        return new kqu(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i3 = ComponentActivity.b;
                        h4o h4oVar = new h4o(new a7(componentActivity, (byte) 29));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().a(new zf5(h4oVar, componentActivity, (byte) 0));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new s41(componentActivity, h4oVar, (byte) 27));
                            }
                        }
                        return h4oVar;
                }
            }
        });
        this.onBackPressedDispatcher$delegate = myh.b(new Function0(this) { // from class: ag5
            public final /* synthetic */ ComponentActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b2;
                ComponentActivity componentActivity = this.c;
                switch (b6) {
                    case 0:
                        return ComponentActivity.o(componentActivity);
                    case 1:
                        int i = ComponentActivity.b;
                        qg9 qg9Var = new qg9();
                        componentActivity.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    case 2:
                        int i2 = ComponentActivity.b;
                        return new kqu(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
                    default:
                        int i3 = ComponentActivity.b;
                        h4o h4oVar = new h4o(new a7(componentActivity, (byte) 29));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                componentActivity.getLifecycle().a(new zf5(h4oVar, componentActivity, (byte) 0));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new s41(componentActivity, h4oVar, (byte) 27));
                            }
                        }
                        return h4oVar;
                }
            }
        });
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            gg5 gg5Var = (gg5) componentActivity.getLastNonConfigurationInstance();
            if (gg5Var != null) {
                componentActivity._viewModelStore = gg5Var.b;
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new ll20();
            }
        }
    }

    public static final void h(ComponentActivity componentActivity, l8i l8iVar, j7i j7iVar) {
        if (j7iVar == j7i.ON_DESTROY) {
            componentActivity.contextAwareHelper.b = null;
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().a();
            }
            jg5 jg5Var = (jg5) componentActivity.reportFullyDrawnExecutor;
            ComponentActivity componentActivity2 = jg5Var.e;
            componentActivity2.getWindow().getDecorView().removeCallbacks(jg5Var);
            componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(jg5Var);
        }
    }

    public static final Bundle i(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        fk fkVar = componentActivity.activityResultRegistry;
        fkVar.getClass();
        LinkedHashMap linkedHashMap = fkVar.b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(fkVar.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(fkVar.g));
        return bundle;
    }

    public static final void j(ComponentActivity componentActivity, Context context) {
        context.getClass();
        fqu savedStateRegistry = componentActivity.getSavedStateRegistry();
        savedStateRegistry.getClass();
        Bundle bundleA = savedStateRegistry.a.a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            fk fkVar = componentActivity.activityResultRegistry;
            LinkedHashMap linkedHashMap = fkVar.b;
            LinkedHashMap linkedHashMap2 = fkVar.a;
            Bundle bundle = fkVar.g;
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                fkVar.d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        p310.c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                fkVar.b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    public static final void m(h4o h4oVar, ComponentActivity componentActivity, l8i l8iVar, j7i j7iVar) {
        if (j7iVar == j7i.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = componentActivity.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            h4oVar.b().c(new y3o(onBackInvokedDispatcher, (byte) 0), 1);
            h4oVar.b().c(new y3o(onBackInvokedDispatcher, (byte) 1), 0);
        }
    }

    public static final i3e o(ComponentActivity componentActivity) {
        return new i3e(componentActivity.reportFullyDrawnExecutor, new in3(componentActivity, (byte) 15));
    }

    public static final void p(ComponentActivity componentActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!Intrinsics.f(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!Intrinsics.f(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        hg5 hg5Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((jg5) hg5Var).a(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(g0l g0lVar, l8i l8iVar) {
        g0lVar.getClass();
        l8iVar.getClass();
        mzk mzkVar = this.menuHostHelper;
        mzkVar.b.add(g0lVar);
        mzkVar.a.run();
        m7i lifecycle = l8iVar.getLifecycle();
        HashMap map = mzkVar.c;
        lzk lzkVar = (lzk) map.remove(g0lVar);
        if (lzkVar != null) {
            lzkVar.a.c(lzkVar.b);
            lzkVar.b = null;
        }
        map.put(g0lVar, new lzk(lifecycle, new dxd(mzkVar, g0lVar, (byte) 2)));
    }

    @Override // defpackage.r4o
    public final void addOnConfigurationChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onConfigurationChangedListeners.add(s96Var);
    }

    public final void addOnContextAvailableListener(u4o u4oVar) {
        u4oVar.getClass();
        ti6 ti6Var = this.contextAwareHelper;
        ti6Var.getClass();
        ComponentActivity componentActivity = ti6Var.b;
        if (componentActivity != null) {
            u4oVar.a(componentActivity);
        }
        ti6Var.a.add(u4oVar);
    }

    @Override // defpackage.v5o
    public final void addOnMultiWindowModeChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onMultiWindowModeChangedListeners.add(s96Var);
    }

    public final void addOnNewIntentListener(s96 s96Var) {
        s96Var.getClass();
        this.onNewIntentListeners.add(s96Var);
    }

    @Override // defpackage.c6o
    public final void addOnPictureInPictureModeChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onPictureInPictureModeChangedListeners.add(s96Var);
    }

    public final void addOnPictureInPictureUiStateChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onPictureInPictureUiStateChangedListeners.add(s96Var);
    }

    @Override // defpackage.w7o
    public final void addOnTrimMemoryListener(s96 s96Var) {
        s96Var.getClass();
        this.onTrimMemoryListeners.add(s96Var);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    public final void enterPictureInPictureMode(scq scqVar) {
        throw null;
    }

    @Override // defpackage.jk
    public final fk getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // defpackage.ijf
    public hw6 getDefaultViewModelCreationExtras() {
        fgl fglVar = new fgl(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = fglVar.a;
        if (application != null) {
            linkedHashMap.put(hl20.d, getApplication());
        }
        linkedHashMap.put(uq50.c, this);
        linkedHashMap.put(uq50.d, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(uq50.e, extras);
        }
        return fglVar;
    }

    @Override // defpackage.ijf
    public il20 getDefaultViewModelProviderFactory() {
        return (il20) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public i3e getFullyDrawnReporter() {
        return (i3e) this.fullyDrawnReporter$delegate.getValue();
    }

    @v39
    public Object getLastCustomNonConfigurationInstance() {
        gg5 gg5Var = (gg5) getLastNonConfigurationInstance();
        if (gg5Var != null) {
            return gg5Var.a;
        }
        return null;
    }

    @Override // defpackage.lg5, defpackage.l8i
    public m7i getLifecycle() {
        return super.getLifecycle();
    }

    @Override // defpackage.yul
    public xul getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b();
    }

    @Override // defpackage.i4o
    public final h4o getOnBackPressedDispatcher() {
        return (h4o) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.savedStateRegistryController.b;
    }

    @Override // defpackage.ol20
    public ll20 getViewModelStore() {
        if (getApplication() == null) {
            k530.f("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ll20 ll20Var = this._viewModelStore;
        if (ll20Var == null) {
            gg5 gg5Var = (gg5) getLastNonConfigurationInstance();
            if (gg5Var != null) {
                this._viewModelStore = gg5Var.b;
            }
            ll20Var = this._viewModelStore;
            if (ll20Var == null) {
                ll20Var = new ll20();
                this._viewModelStore = ll20Var;
            }
        }
        ll20Var.getClass();
        return ll20Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        zfj.S(decorView5, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        egj.c0(decorView6, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.activityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    @v39
    public void onBackPressed() {
        ((qg9) this.onBackPressedInput$delegate.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<s96> it = this.onConfigurationChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.a(bundle);
        ti6 ti6Var = this.contextAwareHelper;
        ti6Var.getClass();
        ti6Var.b = this;
        Iterator it = ti6Var.a.iterator();
        while (it.hasNext()) {
            ((u4o) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = ReportFragment.c;
        a.b(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
        this.hasPictureInPictureSystemFeature = getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        mzk mzkVar = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = mzkVar.b.iterator();
        while (it.hasNext()) {
            ((g0l) it.next()).d(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = this.menuHostHelper.b.iterator();
            while (it.hasNext()) {
                if (((g0l) it.next()).c(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<s96> it = this.onMultiWindowModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new tfl(z, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<s96> it = this.onNewIntentListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((g0l) it.next()).a(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<s96> it = this.onPictureInPictureModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new rcq(z, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        vs5 vs5VarB = vz9.b(pictureInPictureUiState);
        Iterator<s96> it = this.onPictureInPictureUiStateChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(vs5VarB);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((g0l) it.next()).b(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @v39
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        gg5 gg5Var;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ll20 ll20Var = this._viewModelStore;
        if (ll20Var == null && (gg5Var = (gg5) getLastNonConfigurationInstance()) != null) {
            ll20Var = gg5Var.b;
        }
        if (ll20Var == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        gg5 gg5Var2 = new gg5();
        gg5Var2.a = objOnRetainCustomNonConfigurationInstance;
        gg5Var2.b = ll20Var;
        return gg5Var2;
    }

    @Override // defpackage.lg5, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof p8i) {
            m7i lifecycle = getLifecycle();
            lifecycle.getClass();
            ((p8i) lifecycle).h(k7i.CREATED);
        }
        super.onSaveInstanceState(bundle);
        gqu gquVar = this.savedStateRegistryController;
        gquVar.getClass();
        gquVar.a.f(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<s96> it = this.onTrimMemoryListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.b;
    }

    public final <I, O> yj registerForActivityResult(vj vjVar, fk fkVar, uj ujVar) {
        vjVar.getClass();
        fkVar.getClass();
        ujVar.getClass();
        return fkVar.d("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, vjVar, ujVar);
    }

    @Override // defpackage.kzk
    public void removeMenuProvider(g0l g0lVar) {
        g0lVar.getClass();
        this.menuHostHelper.a(g0lVar);
    }

    @Override // defpackage.r4o
    public final void removeOnConfigurationChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onConfigurationChangedListeners.remove(s96Var);
    }

    public final void removeOnContextAvailableListener(u4o u4oVar) {
        u4oVar.getClass();
        ti6 ti6Var = this.contextAwareHelper;
        ti6Var.getClass();
        ti6Var.a.remove(u4oVar);
    }

    @Override // defpackage.v5o
    public final void removeOnMultiWindowModeChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onMultiWindowModeChangedListeners.remove(s96Var);
    }

    public final void removeOnNewIntentListener(s96 s96Var) {
        s96Var.getClass();
        this.onNewIntentListeners.remove(s96Var);
    }

    @Override // defpackage.c6o
    public final void removeOnPictureInPictureModeChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onPictureInPictureModeChangedListeners.remove(s96Var);
    }

    public final void removeOnPictureInPictureUiStateChangedListener(s96 s96Var) {
        s96Var.getClass();
        this.onPictureInPictureUiStateChangedListeners.remove(s96Var);
    }

    @Override // defpackage.w7o
    public final void removeOnTrimMemoryListener(s96 s96Var) {
        s96Var.getClass();
        this.onTrimMemoryListeners.remove(s96Var);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (u9z.d()) {
                Trace.beginSection(u9z.f("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        hg5 hg5Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((jg5) hg5Var).a(decorView);
        super.setContentView(i);
    }

    public final void setPictureInPictureParams(scq scqVar) {
        throw null;
    }

    @Override // android.app.Activity
    @v39
    public void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @v39
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @v39
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @v39
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        hg5 hg5Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((jg5) hg5Var).a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        hg5 hg5Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((jg5) hg5Var).a(decorView);
        super.setContentView(view, layoutParams);
    }

    public final <I, O> yj registerForActivityResult(vj vjVar, uj ujVar) {
        vjVar.getClass();
        ujVar.getClass();
        return registerForActivityResult(vjVar, this.activityResultRegistry, ujVar);
    }

    @Override // android.app.Activity
    @v39
    public void onMultiWindowModeChanged(boolean z) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<s96> it = this.onMultiWindowModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new tfl(z));
        }
    }

    @Override // android.app.Activity
    @v39
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<s96> it = this.onPictureInPictureModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new rcq(z));
        }
    }

    @Override // defpackage.kzk
    public void addMenuProvider(g0l g0lVar) {
        g0lVar.getClass();
        mzk mzkVar = this.menuHostHelper;
        mzkVar.b.add(g0lVar);
        mzkVar.a.run();
    }

    public void addMenuProvider(g0l g0lVar, l8i l8iVar, k7i k7iVar) {
        g0lVar.getClass();
        l8iVar.getClass();
        k7iVar.getClass();
        mzk mzkVar = this.menuHostHelper;
        mzkVar.getClass();
        m7i lifecycle = l8iVar.getLifecycle();
        HashMap map = mzkVar.c;
        lzk lzkVar = (lzk) map.remove(g0lVar);
        if (lzkVar != null) {
            lzkVar.a.c(lzkVar.b);
            lzkVar.b = null;
        }
        map.put(g0lVar, new lzk(lifecycle, new z7i((byte) 2, k7iVar, mzkVar, g0lVar)));
    }

    public ComponentActivity(int i) {
        this();
        this.contentLayoutId = i;
    }
}
