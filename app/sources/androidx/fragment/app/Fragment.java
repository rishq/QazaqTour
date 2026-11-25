package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import com.alltrails.alltrails.R;
import defpackage.bq8;
import defpackage.cjd;
import defpackage.d2j;
import defpackage.d6e;
import defpackage.de1;
import defpackage.e2j;
import defpackage.fgl;
import defpackage.fk;
import defpackage.fqu;
import defpackage.fzd;
import defpackage.g4w;
import defpackage.gqu;
import defpackage.gzd;
import defpackage.h4e;
import defpackage.hl20;
import defpackage.hqu;
import defpackage.hw6;
import defpackage.hzd;
import defpackage.ijf;
import defpackage.il20;
import defpackage.iqu;
import defpackage.ivd;
import defpackage.j7i;
import defpackage.jvd;
import defpackage.jwd;
import defpackage.k530;
import defpackage.k7i;
import defpackage.kqu;
import defpackage.kvd;
import defpackage.kx50;
import defpackage.l8i;
import defpackage.ll20;
import defpackage.lvd;
import defpackage.m7i;
import defpackage.mgl;
import defpackage.ol20;
import defpackage.p8i;
import defpackage.rr4;
import defpackage.szr;
import defpackage.txd;
import defpackage.uj;
import defpackage.uq50;
import defpackage.v31;
import defpackage.vd;
import defpackage.vj;
import defpackage.wrx;
import defpackage.xqi;
import defpackage.xwd;
import defpackage.yj;
import defpackage.yvw;
import defpackage.zvd;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, l8i, ol20, ijf, iqu {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    kvd mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    il20 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    y mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    jwd mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    p8i mLifecycleRegistry;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    gqu mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    boolean mTransitioning;
    View mView;
    c0 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    y mChildFragmentManager = new xwd();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new v31(this, 5);
    k7i mMaxState = k7i.RESUMED;
    mgl mViewLifecycleOwnerLiveData = new mgl();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<lvd> mOnPreAttachedListeners = new ArrayList<>();
    private final lvd mSavedStateAttachListener = new i(this);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public Fragment() {
        R();
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) r.c(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.setArguments(bundle);
            return fragment;
        } catch (IllegalAccessException e) {
            throw new InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (java.lang.InstantiationException e2) {
            throw new InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }

    public Activity G() {
        return getActivity();
    }

    public final kvd N() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar != null) {
            return kvdVar;
        }
        kvd kvdVar2 = new kvd();
        kvdVar2.i = null;
        Object obj = USE_DEFAULT_TRANSITION;
        kvdVar2.j = obj;
        kvdVar2.k = null;
        kvdVar2.l = obj;
        kvdVar2.m = null;
        kvdVar2.n = obj;
        kvdVar2.q = 1.0f;
        kvdVar2.r = null;
        this.mAnimationInfo = kvdVar2;
        return kvdVar2;
    }

    public final int O() {
        k7i k7iVar = this.mMaxState;
        return (k7iVar == k7i.INITIALIZED || this.mParentFragment == null) ? k7iVar.ordinal() : Math.min(k7iVar.ordinal(), this.mParentFragment.O());
    }

    public View P() {
        return getView();
    }

    public final Fragment Q(boolean z) {
        String str;
        if (z) {
            gzd gzdVar = hzd.a;
            GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(this);
            hzd.c(getTargetFragmentUsageViolation);
            gzd gzdVarA = hzd.a(this);
            if (gzdVarA.a.contains(fzd.DETECT_TARGET_FRAGMENT_USAGE) && hzd.e(gzdVarA, getClass(), GetTargetFragmentUsageViolation.class)) {
                hzd.b(gzdVarA, getTargetFragmentUsageViolation);
            }
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        y yVar = this.mFragmentManager;
        if (yVar == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return yVar.c.b(str);
    }

    public final void R() {
        this.mLifecycleRegistry = new p8i(this, true);
        this.mSavedStateRegistryController = new gqu(new hqu(this, new de1(this, (byte) 21)));
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        lvd lvdVar = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            lvdVar.a();
        } else {
            this.mOnPreAttachedListeners.add(lvdVar);
        }
    }

    public final ivd S(vj vjVar, h4e h4eVar, uj ujVar) {
        if (this.mState > 1) {
            k530.f(rr4.k("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
            return null;
        }
        AtomicReference atomicReference = new AtomicReference();
        jvd jvdVar = new jvd(this, h4eVar, atomicReference, vjVar, ujVar);
        if (this.mState >= 0) {
            jvdVar.a();
        } else {
            this.mOnPreAttachedListeners.add(jvdVar);
        }
        return new ivd(atomicReference);
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        y yVar;
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar != null) {
            kvdVar.s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (yVar = this.mFragmentManager) == null) {
            return;
        }
        g gVarJ = g.j(viewGroup, yVar);
        gVarJ.l();
        if (z) {
            this.mHost.d.post(new vd(gVarJ, (byte) 9));
        } else {
            gVarJ.e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public zvd createFragmentContainer() {
        return new j(this);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment fragmentQ = Q(false);
        if (fragmentQ != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentQ);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            d2j.a(this).c(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ServerSentEventKt.COLON);
        this.mChildFragmentManager.v(d6e.m(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.c.c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final q getActivity() {
        jwd jwdVar = this.mHost;
        if (jwdVar == null) {
            return null;
        }
        return jwdVar.b;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null || (bool = kvdVar.p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null || (bool = kvdVar.o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        kvdVar.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final y getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        k530.f(rr4.k("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public Context getContext() {
        jwd jwdVar = this.mHost;
        if (jwdVar == null) {
            return null;
        }
        return jwdVar.c;
    }

    @Override // defpackage.ijf
    public hw6 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && y.P(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fgl fglVar = new fgl(0);
        LinkedHashMap linkedHashMap = fglVar.a;
        if (application != null) {
            linkedHashMap.put(hl20.d, application);
        }
        linkedHashMap.put(uq50.c, this);
        linkedHashMap.put(uq50.d, this);
        if (getArguments() != null) {
            linkedHashMap.put(uq50.e, getArguments());
        }
        return fglVar;
    }

    @Override // defpackage.ijf
    public il20 getDefaultViewModelProviderFactory() {
        Application application = null;
        if (this.mFragmentManager == null) {
            k530.f("Can't access ViewModels from detached fragment");
            return null;
        }
        il20 il20Var = this.mDefaultFactory;
        if (il20Var != null) {
            return il20Var;
        }
        for (Context applicationContext = requireContext().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && y.P(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        kqu kquVar = new kqu(application, this, getArguments());
        this.mDefaultFactory = kquVar;
        return kquVar;
    }

    public int getEnterAnim() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 0;
        }
        return kvdVar.b;
    }

    public Object getEnterTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        return kvdVar.i;
    }

    public g4w getEnterTransitionCallback() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        kvdVar.getClass();
        return null;
    }

    public int getExitAnim() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 0;
        }
        return kvdVar.c;
    }

    public Object getExitTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        return kvdVar.k;
    }

    public g4w getExitTransitionCallback() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        kvdVar.getClass();
        return null;
    }

    public View getFocusedView() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        return kvdVar.r;
    }

    @Deprecated
    public final y getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        jwd jwdVar = this.mHost;
        if (jwdVar == null) {
            return null;
        }
        return ((p) jwdVar).f;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        jwd jwdVar = this.mHost;
        if (jwdVar == null) {
            k530.f("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        q qVar = ((p) jwdVar).f;
        LayoutInflater layoutInflaterCloneInContext = qVar.getLayoutInflater().cloneInContext(qVar);
        layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.f);
        return layoutInflaterCloneInContext;
    }

    @Override // defpackage.l8i
    public m7i getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public d2j getLoaderManager() {
        return d2j.a(this);
    }

    public int getNextTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 0;
        }
        return kvdVar.f;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final y getParentFragmentManager() {
        y yVar = this.mFragmentManager;
        if (yVar != null) {
            return yVar;
        }
        k530.f(rr4.k("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public boolean getPopDirection() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return false;
        }
        return kvdVar.a;
    }

    public int getPopEnterAnim() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 0;
        }
        return kvdVar.d;
    }

    public int getPopExitAnim() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 0;
        }
        return kvdVar.e;
    }

    public float getPostOnViewCreatedAlpha() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return 1.0f;
        }
        return kvdVar.q;
    }

    public Object getReenterTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        Object obj = kvdVar.l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        gzd gzdVar = hzd.a;
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(this);
        hzd.c(getRetainInstanceUsageViolation);
        gzd gzdVarA = hzd.a(this);
        if (gzdVarA.a.contains(fzd.DETECT_RETAIN_INSTANCE_USAGE) && hzd.e(gzdVarA, getClass(), GetRetainInstanceUsageViolation.class)) {
            hzd.b(gzdVarA, getRetainInstanceUsageViolation);
        }
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        Object obj = kvdVar.j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b;
    }

    public Object getSharedElementEnterTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        return kvdVar.m;
    }

    public Object getSharedElementReturnTransition() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return null;
        }
        Object obj = kvdVar.n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        kvd kvdVar = this.mAnimationInfo;
        return (kvdVar == null || (arrayList = kvdVar.g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        kvd kvdVar = this.mAnimationInfo;
        return (kvdVar == null || (arrayList = kvdVar.h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return Q(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        gzd gzdVar = hzd.a;
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(this);
        hzd.c(getTargetFragmentRequestCodeUsageViolation);
        gzd gzdVarA = hzd.a(this);
        if (gzdVarA.a.contains(fzd.DETECT_TARGET_FRAGMENT_USAGE) && hzd.e(gzdVarA, getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            hzd.b(gzdVarA, getTargetFragmentRequestCodeUsageViolation);
        }
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public l8i getViewLifecycleOwner() {
        c0 c0Var = this.mViewLifecycleOwner;
        if (c0Var != null) {
            return c0Var;
        }
        k530.f(rr4.k("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
        return null;
    }

    public xqi getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // defpackage.ol20
    public ll20 getViewModelStore() {
        if (this.mFragmentManager == null) {
            k530.f("Can't access ViewModels from detached fragment");
            return null;
        }
        if (O() == k7i.INITIALIZED.ordinal()) {
            k530.f("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.mFragmentManager.P.e;
        ll20 ll20Var = (ll20) map.get(this.mWho);
        if (ll20Var != null) {
            return ll20Var;
        }
        ll20 ll20Var2 = new ll20();
        map.put(this.mWho, ll20Var2);
        return ll20Var2;
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        R();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new xwd();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        y yVar = this.mFragmentManager;
        if (yVar != null) {
            Fragment fragment = this.mParentFragment;
            yVar.getClass();
            if (fragment == null ? false : fragment.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            Fragment fragment = this.mParentFragment;
            if (!(fragment == null ? true : fragment.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        kvd kvdVar = this.mAnimationInfo;
        if (kvdVar == null) {
            return false;
        }
        return kvdVar.s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        y yVar = this.mFragmentManager;
        if (yVar == null) {
            return false;
        }
        return yVar.T();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.V();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (y.P(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        jwd jwdVar = this.mHost;
        q qVar = jwdVar == null ? null : jwdVar.b;
        if (qVar != null) {
            this.mCalled = false;
            onAttach((Activity) qVar);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        y yVar = this.mChildFragmentManager;
        if (yVar.w >= 1) {
            return;
        }
        yVar.I = false;
        yVar.J = false;
        yVar.P.h = false;
        yVar.u(1);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        jwd jwdVar = this.mHost;
        q qVar = jwdVar == null ? null : jwdVar.b;
        if (qVar != null) {
            this.mCalled = false;
            onInflate((Activity) qVar, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.V();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (y.P(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        y yVar = this.mChildFragmentManager;
        yVar.I = false;
        yVar.J = false;
        yVar.P.h = false;
        yVar.u(4);
    }

    public void performAttach() {
        Iterator<lvd> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.c);
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onAttach()"));
        }
        y yVar = this.mFragmentManager;
        Iterator it2 = yVar.q.iterator();
        while (it2.hasNext()) {
            ((txd) it2.next()).a(yVar, this);
        }
        y yVar2 = this.mChildFragmentManager;
        yVar2.I = false;
        yVar2.J = false;
        yVar2.P.h = false;
        yVar2.u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.V();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new k(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.f(j7i.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return this.mChildFragmentManager.k(menu, menuInflater) | z;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.V();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new c0(this, getViewModelStore(), new h(this));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        c0 c0Var = this.mViewLifecycleOwner;
        if (viewOnCreateView == null) {
            if (c0Var.f == null) {
                this.mViewLifecycleOwner = null;
                return;
            } else {
                k530.f("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        c0Var.b();
        if (y.P(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        View view = this.mView;
        c0 c0Var2 = this.mViewLifecycleOwner;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, c0Var2);
        View view2 = this.mView;
        c0 c0Var3 = this.mViewLifecycleOwner;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, c0Var3);
        View view3 = this.mView;
        c0 c0Var4 = this.mViewLifecycleOwner;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, c0Var4);
        this.mViewLifecycleOwnerLiveData.k(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.f(j7i.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            c0 c0Var = this.mViewLifecycleOwner;
            c0Var.b();
            if (c0Var.f.d.isAtLeast(k7i.CREATED)) {
                this.mViewLifecycleOwner.a(j7i.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        yvw yvwVar = d2j.a(this).b.c;
        int iD = yvwVar.d();
        for (int i = 0; i < iD; i++) {
            ((e2j) yvwVar.e(i)).n();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onDetach()"));
        }
        y yVar = this.mChildFragmentManager;
        if (yVar.K) {
            return;
        }
        yVar.l();
        this.mChildFragmentManager = new xwd();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(j7i.ON_PAUSE);
        }
        this.mLifecycleRegistry.f(j7i.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return this.mChildFragmentManager.t(menu) | z;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zS = y.S(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zS) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zS);
            onPrimaryNavigationFragmentChanged(zS);
            y yVar = this.mChildFragmentManager;
            yVar.r0();
            yVar.r(yVar.A);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.V();
        this.mChildFragmentManager.z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onResume()"));
        }
        p8i p8iVar = this.mLifecycleRegistry;
        j7i j7iVar = j7i.ON_RESUME;
        p8iVar.f(j7iVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f.f(j7iVar);
        }
        y yVar = this.mChildFragmentManager;
        yVar.I = false;
        yVar.J = false;
        yVar.P.h = false;
        yVar.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.V();
        this.mChildFragmentManager.z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onStart()"));
        }
        p8i p8iVar = this.mLifecycleRegistry;
        j7i j7iVar = j7i.ON_START;
        p8iVar.f(j7iVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f.f(j7iVar);
        }
        y yVar = this.mChildFragmentManager;
        yVar.I = false;
        yVar.J = false;
        yVar.P.h = false;
        yVar.u(5);
    }

    public void performStop() {
        y yVar = this.mChildFragmentManager;
        yVar.J = true;
        yVar.P.h = true;
        yVar.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(j7i.ON_STOP);
        }
        this.mLifecycleRegistry.f(j7i.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        Handler handler;
        N().s = true;
        Handler handler2 = this.mPostponedHandler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.mPostponedDurationRunnable);
        }
        y yVar = this.mFragmentManager;
        if (yVar != null) {
            handler = yVar.x.d;
            this.mPostponedHandler = handler;
        } else {
            handler = new Handler(Looper.getMainLooper());
            this.mPostponedHandler = handler;
        }
        handler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> yj registerForActivityResult(vj vjVar, fk fkVar, uj ujVar) {
        return S(vjVar, new kx50((Object) fkVar, (byte) 24), ujVar);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost == null) {
            k530.f(rr4.k("Fragment ", this, " not attached to Activity"));
            return;
        }
        y parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.F == null) {
            parentFragmentManager.x.getClass();
            strArr.getClass();
        } else {
            parentFragmentManager.G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i));
            parentFragmentManager.F.a(strArr, null);
        }
    }

    public final q requireActivity() {
        q activity = getActivity();
        if (activity != null) {
            return activity;
        }
        k530.f(rr4.k("Fragment ", this, " not attached to an activity."));
        return null;
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        k530.f(rr4.k("Fragment ", this, " does not have any arguments."));
        return null;
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        k530.f(rr4.k("Fragment ", this, " not attached to a context."));
        return null;
    }

    @Deprecated
    public final y requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        k530.f(rr4.k("Fragment ", this, " not attached to a host."));
        return null;
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            k530.f(rr4.k("Fragment ", this, " is not attached to any Fragment or host"));
            return null;
        }
        StringBuilder sb = new StringBuilder("Fragment ");
        sb.append(this);
        cjd.h(sb, " is not a child Fragment, it is directly attached to ", getContext());
        return null;
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        k530.f(rr4.k("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.f0(bundle);
        y yVar = this.mChildFragmentManager;
        yVar.I = false;
        yVar.J = false;
        yVar.P.h = false;
        yVar.u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new wrx(rr4.k("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(j7i.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        N().p = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        N().o = Boolean.valueOf(z);
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        N().b = i;
        N().c = i2;
        N().d = i3;
        N().e = i4;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
        } else {
            k530.f("Fragment already added and state has been saved");
        }
    }

    public void setEnterSharedElementCallback(g4w g4wVar) {
        N().getClass();
    }

    public void setEnterTransition(Object obj) {
        N().i = obj;
    }

    public void setExitSharedElementCallback(g4w g4wVar) {
        N().getClass();
    }

    public void setExitTransition(Object obj) {
        N().k = obj;
    }

    public void setFocusedView(View view) {
        N().r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((p) this.mHost).f.invalidateMenu();
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            k530.f("Fragment already added");
            return;
        }
        if (savedState == null || (bundle = savedState.b) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((p) this.mHost).f.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        N();
        this.mAnimationInfo.f = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo == null) {
            return;
        }
        N().a = z;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        N().q = f;
    }

    public void setReenterTransition(Object obj) {
        N().l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z) {
        gzd gzdVar = hzd.a;
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(this);
        hzd.c(setRetainInstanceUsageViolation);
        gzd gzdVarA = hzd.a(this);
        if (gzdVarA.a.contains(fzd.DETECT_RETAIN_INSTANCE_USAGE) && hzd.e(gzdVarA, getClass(), SetRetainInstanceUsageViolation.class)) {
            hzd.b(gzdVarA, setRetainInstanceUsageViolation);
        }
        this.mRetainInstance = z;
        y yVar = this.mFragmentManager;
        if (yVar == null) {
            this.mRetainInstanceChangedWhileDetached = true;
            return;
        }
        z zVar = yVar.P;
        if (z) {
            zVar.B6(this);
        } else {
            zVar.F6(this);
        }
    }

    public void setReturnTransition(Object obj) {
        N().j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        N().m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        N();
        kvd kvdVar = this.mAnimationInfo;
        kvdVar.g = arrayList;
        kvdVar.h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        N().n = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i) {
        if (fragment != null) {
            gzd gzdVar = hzd.a;
            SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(this, fragment, i);
            hzd.c(setTargetFragmentUsageViolation);
            gzd gzdVarA = hzd.a(this);
            if (gzdVarA.a.contains(fzd.DETECT_TARGET_FRAGMENT_USAGE) && hzd.e(gzdVarA, getClass(), SetTargetFragmentUsageViolation.class)) {
                hzd.b(gzdVarA, setTargetFragmentUsageViolation);
            }
        }
        y yVar = this.mFragmentManager;
        y yVar2 = fragment != null ? fragment.mFragmentManager : null;
        if (yVar != null && yVar2 != null && yVar != yVar2) {
            k530.l(rr4.k("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
            return;
        }
        for (Fragment fragmentQ = fragment; fragmentQ != null; fragmentQ = fragmentQ.Q(false)) {
            if (fragmentQ.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z) {
        gzd gzdVar = hzd.a;
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(this, z);
        hzd.c(setUserVisibleHintViolation);
        gzd gzdVarA = hzd.a(this);
        if (gzdVarA.a.contains(fzd.DETECT_SET_USER_VISIBLE_HINT) && hzd.e(gzdVarA, getClass(), SetUserVisibleHintViolation.class)) {
            hzd.b(gzdVarA, setUserVisibleHintViolation);
        }
        boolean z2 = false;
        if (!this.mUserVisibleHint && z && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            y yVar = this.mFragmentManager;
            a0 a0VarG = yVar.g(this);
            Fragment fragment = a0VarG.c;
            if (fragment.mDeferStart) {
                if (yVar.b) {
                    yVar.L = true;
                } else {
                    fragment.mDeferStart = false;
                    a0VarG.k();
                }
            }
        }
        this.mUserVisibleHint = z;
        if (this.mState < 5 && !z) {
            z2 = true;
        }
        this.mDeferStart = z2;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        jwd jwdVar = this.mHost;
        if (jwdVar != null) {
            return szr.S(((p) jwdVar).f, str);
        }
        return false;
    }

    public void startActivity(Intent intent, Bundle bundle) {
        jwd jwdVar = this.mHost;
        if (jwdVar == null) {
            k530.f(rr4.k("Fragment ", this, " not attached to Activity"));
        } else {
            intent.getClass();
            jwdVar.c.startActivity(intent, bundle);
        }
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost == null) {
            k530.f(rr4.k("Fragment ", this, " not attached to Activity"));
            return;
        }
        y parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.D != null) {
            parentFragmentManager.G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.D.a(intent, null);
            return;
        }
        jwd jwdVar = parentFragmentManager.x;
        jwdVar.getClass();
        intent.getClass();
        if (i == -1) {
            jwdVar.c.startActivity(intent, bundle);
        } else {
            k530.f("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            k530.f(rr4.k("Fragment ", this, " not attached to Activity"));
            return;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        y parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.E == null) {
            jwd jwdVar = parentFragmentManager.x;
            jwdVar.getClass();
            intentSender.getClass();
            if (i == -1) {
                jwdVar.b.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                k530.f("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (y.P(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        bq8 bq8Var = new bq8(intentSender);
        bq8Var.l(intent);
        bq8Var.m(i3, i2);
        IntentSenderRequest intentSenderRequestA = bq8Var.a();
        parentFragmentManager.G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i));
        if (y.P(2)) {
            Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
        }
        parentFragmentManager.E.a(intentSenderRequestA, null);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !N().s) {
            return;
        }
        if (this.mHost == null) {
            N().s = false;
        } else if (Looper.myLooper() != this.mHost.d.getLooper()) {
            this.mHost.d.postAtFrontOfQueue(new vd(this, (byte) 8));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final Bundle b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.b = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.b);
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        public SavedState(Bundle bundle) {
            this.b = bundle;
        }
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final <I, O> yj registerForActivityResult(vj vjVar, uj ujVar) {
        return S(vjVar, new l(this), ujVar);
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void postponeEnterTransition() {
        N().s = true;
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }
}
