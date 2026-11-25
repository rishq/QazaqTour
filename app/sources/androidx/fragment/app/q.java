package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import defpackage.cwd;
import defpackage.d2j;
import defpackage.equ;
import defpackage.fqu;
import defpackage.g4w;
import defpackage.j7i;
import defpackage.k7i;
import defpackage.p8i;
import defpackage.s96;
import defpackage.u4o;
import defpackage.xwd;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends ComponentActivity {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final cwd mFragments = new cwd(new p(this));
    final p8i mFragmentLifecycleRegistry = new p8i(this, true);
    boolean mStopped = true;

    public q() {
        final byte b = 1;
        fqu savedStateRegistry = getSavedStateRegistry();
        equ equVar = new equ() { // from class: androidx.fragment.app.m
            @Override // defpackage.equ
            public final Bundle a() {
                q qVar = this.b;
                qVar.markFragmentsCreated();
                qVar.mFragmentLifecycleRegistry.f(j7i.ON_STOP);
                return new Bundle();
            }
        };
        savedStateRegistry.getClass();
        savedStateRegistry.a.g(LIFECYCLE_TAG, equVar);
        final byte b2 = 0;
        addOnConfigurationChangedListener(new s96(this) { // from class: androidx.fragment.app.n
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b3 = b2;
                q qVar = this.b;
                switch (b3) {
                    case 0:
                        qVar.mFragments.a();
                        break;
                    default:
                        qVar.mFragments.a();
                        break;
                }
            }
        });
        addOnNewIntentListener(new s96(this) { // from class: androidx.fragment.app.n
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b3 = b;
                q qVar = this.b;
                switch (b3) {
                    case 0:
                        qVar.mFragments.a();
                        break;
                    default:
                        qVar.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new u4o() { // from class: androidx.fragment.app.o
            @Override // defpackage.u4o
            public final void a(ComponentActivity componentActivity) {
                p pVar = this.a.mFragments.a;
                pVar.e.b(pVar, pVar, null);
            }
        });
    }

    public static boolean r(y yVar, k7i k7iVar) {
        boolean zR = false;
        for (Fragment fragment : yVar.c.f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zR |= r(fragment.getChildFragmentManager(), k7iVar);
                }
                c0 c0Var = fragment.mViewLifecycleOwner;
                if (c0Var != null) {
                    c0Var.b();
                    if (c0Var.f.d.isAtLeast(k7i.STARTED)) {
                        fragment.mViewLifecycleOwner.f.h(k7iVar);
                        zR = true;
                    }
                }
                if (fragment.mLifecycleRegistry.d.isAtLeast(k7i.STARTED)) {
                    fragment.mLifecycleRegistry.h(k7iVar);
                    zR = true;
                }
            }
        }
        return zR;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.a.e.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                d2j.a(this).c(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.a.e.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public y getSupportFragmentManager() {
        return this.mFragments.a.e;
    }

    @Deprecated
    public d2j getSupportLoaderManager() {
        return d2j.a(this);
    }

    public void markFragmentsCreated() {
        while (r(getSupportFragmentManager(), k7i.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(j7i.ON_CREATE);
        xwd xwdVar = this.mFragments.a.e;
        xwdVar.I = false;
        xwdVar.J = false;
        xwdVar.P.h = false;
        xwdVar.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.e.l();
        this.mFragmentLifecycleRegistry.f(j7i.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.a.e.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.e.u(5);
        this.mFragmentLifecycleRegistry.f(j7i.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.e.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(j7i.ON_RESUME);
        xwd xwdVar = this.mFragments.a.e;
        xwdVar.I = false;
        xwdVar.J = false;
        xwdVar.P.h = false;
        xwdVar.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            xwd xwdVar = this.mFragments.a.e;
            xwdVar.I = false;
            xwdVar.J = false;
            xwdVar.P.h = false;
            xwdVar.u(4);
        }
        this.mFragments.a.e.z(true);
        this.mFragmentLifecycleRegistry.f(j7i.ON_START);
        xwd xwdVar2 = this.mFragments.a.e;
        xwdVar2.I = false;
        xwdVar2.J = false;
        xwdVar2.P.h = false;
        xwdVar2.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        xwd xwdVar = this.mFragments.a.e;
        xwdVar.J = true;
        xwdVar.P.h = true;
        xwdVar.u(4);
        this.mFragmentLifecycleRegistry.f(j7i.ON_STOP);
    }

    public void setEnterSharedElementCallback(g4w g4wVar) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(g4w g4wVar) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
