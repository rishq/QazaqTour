package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t540 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final long p = ((Long) qb40.d.c.a(xa40.m1)).longValue();
    public final Context b;
    public final Application c;
    public final PowerManager d;
    public final KeyguardManager e;
    public fl1 f;
    public WeakReference g;
    public final WeakReference h;
    public final b440 i;
    public final yy3 j = new yy3(p, (byte) 5);
    public boolean k = false;
    public int l = -1;
    public final HashSet m = new HashSet();
    public final DisplayMetrics n;
    public final Rect o;

    public t540(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.d = (PowerManager) applicationContext.getSystemService("power");
        this.e = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.c = (Application) applicationContext;
            this.i = new b440((Application) applicationContext, this);
        }
        this.n = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.o = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.h;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            f(view2);
        }
        this.h = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                e(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final Rect a(Rect rect) {
        float f = rect.left;
        float f2 = this.n.density;
        return new Rect((int) (f / f2), (int) (rect.top / f2), (int) (rect.right / f2), (int) (rect.bottom / f2));
    }

    public final void b(Activity activity, int i) {
        Window window;
        WeakReference weakReference = this.h;
        if (weakReference == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = (View) weakReference.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.l = i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r24v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.util.List] */
    public final void c(int i) {
        WeakReference weakReference;
        int i2;
        View view;
        boolean z;
        boolean localVisibleRect;
        ?? arrayList;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        KeyguardManager keyguardManager = this.e;
        PowerManager powerManager = this.d;
        HashSet hashSet = this.m;
        if (hashSet.isEmpty() || (weakReference = this.h) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            boolean globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
                i2 = 0;
            } catch (Exception e) {
                i2 = 0;
                zvz.U("Failure getting view location.", e);
            }
            if (((Boolean) qb40.d.c.a(xa40.M4)).booleanValue()) {
                i6 = iArr2[i2];
                rect.left = i6;
                rect.top = iArr2[1];
            } else {
                i6 = iArr[i2];
                rect.left = i6;
                rect.top = iArr[1];
            }
            rect.right = view2.getWidth() + i6;
            rect.bottom = view2.getHeight() + rect.top;
            view = view2;
            z = globalVisibleRect;
        } else {
            i2 = 0;
            view = null;
            z = false;
            localVisibleRect = false;
        }
        if (!((Boolean) qb40.d.c.a(xa40.p1)).booleanValue() || view == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            try {
                arrayList = new ArrayList();
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        arrayList.add(a(rect5));
                    }
                    parent = parent.getParent();
                }
            } catch (Exception e2) {
                g470.A.g.h("PositionWatcher.getParentScrollViewRects", e2);
                arrayList = Collections.EMPTY_LIST;
            }
        }
        ?? r29 = arrayList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i7 = this.l;
        if (i7 != -1) {
            windowVisibility = i7;
        }
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        long J = m170.J(view);
        qa40 qa40Var = xa40.ia;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            if (view2 == null || !m170.o(view, powerManager, keyguardManager)) {
                i3 = localVisibleRect;
                i4 = i2;
                i5 = z;
            } else if (z) {
                if (!localVisibleRect) {
                    i3 = i2;
                    i4 = i3;
                } else if (J < ((Integer) qb40Var.c.a(xa40.la)).intValue() || windowVisibility != 0) {
                    i4 = i2;
                    i3 = 1;
                } else {
                    windowVisibility = i2;
                    i3 = 1;
                    i4 = 1;
                }
                i5 = 1;
            } else {
                i3 = localVisibleRect;
                i4 = i2;
                i5 = i4;
            }
        } else if (view2 == null || !m170.o(view, powerManager, keyguardManager)) {
            i3 = localVisibleRect;
            i4 = i2;
            i5 = z;
        } else if (z) {
            if (!localVisibleRect) {
                i3 = i2;
                i4 = i3;
            } else if (windowVisibility == 0) {
                windowVisibility = i2;
                i3 = 1;
                i4 = 1;
            } else {
                i4 = i2;
                i3 = 1;
            }
            i5 = 1;
        } else {
            i3 = localVisibleRect;
            i4 = i2;
            i5 = i4;
        }
        int i8 = windowVisibility;
        if (((Boolean) qb40Var.c.a(xa40.na)).booleanValue()) {
            int i9 = true != m170.o(view, powerManager, keyguardManager) ? i2 : 64;
            int i10 = 1 != i5 ? i2 : 8;
            m170.i(view, (J >= ((long) ((Integer) qb40Var.c.a(xa40.la)).intValue()) ? 32 : i2) | i9 | i10 | (1 != i3 ? i2 : 16) | (i8 == 0 ? 128 : i2) | i4);
        }
        if (i == 1) {
            yy3 yy3Var = this.j;
            synchronized (yy3Var.d) {
                g470Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (yy3Var.c + yy3Var.b <= jElapsedRealtime) {
                    yy3Var.c = jElapsedRealtime;
                } else if (i4 == this.k) {
                    return;
                }
            }
        }
        if (i4 != 0 || this.k) {
            z2 = true;
        } else {
            z2 = true;
            if (i == 1) {
                return;
            }
        }
        SystemClock.elapsedRealtime();
        powerManager.isScreenOn();
        ?? r19 = (view == null || !view.isAttachedToWindow()) ? i2 : z2;
        int windowVisibility2 = view != null ? view.getWindowVisibility() : 8;
        Rect rectA = a(this.o);
        Rect rectA2 = a(rect);
        Rect rectA3 = a(rect2);
        Rect rectA4 = a(rect3);
        Rect rectA5 = a(rect4);
        float f = this.n.density;
        ?? r28 = i4;
        r540 r540Var = new r540(r19, windowVisibility2, rectA, rectA2, rectA3, i5, rectA4, i3, rectA5, r28, r29);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((s540) it.next()).H(r540Var);
        }
        this.k = r28;
    }

    public final void d() {
        m170.l.post(new o340(this, (byte) 3));
    }

    public final void e(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.g = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            fl1 fl1Var = new fl1(this, (byte) 11);
            this.f = fl1Var;
            Context context = this.b;
            mq20 mq20Var = g470.A.x;
            synchronized (mq20Var) {
                if (mq20Var.c) {
                    ((WeakHashMap) mq20Var.e).put(fl1Var, intentFilter);
                } else {
                    xa40.a(context);
                    if (!((Boolean) qb40.d.c.a(xa40.Fa)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                        context.registerReceiver(fl1Var, intentFilter);
                    } else {
                        context.registerReceiver(fl1Var, intentFilter, 4);
                    }
                }
            }
        }
        Application application = this.c;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.i);
            } catch (Exception e) {
                zvz.U("Error registering activity lifecycle callbacks.", e);
            }
        }
    }

    public final void f(View view) {
        try {
            WeakReference weakReference = this.g;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.g = null;
            }
        } catch (Exception e) {
            zvz.U("Error while unregistering listeners from the last ViewTreeObserver.", e);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e2) {
            zvz.U("Error while unregistering listeners from the ViewTreeObserver.", e2);
        }
        fl1 fl1Var = this.f;
        if (fl1Var != null) {
            try {
                g470.A.x.e(this.b, fl1Var);
            } catch (IllegalStateException e3) {
                zvz.U("Failed trying to unregister the receiver", e3);
            } catch (Exception e4) {
                g470.A.g.h("ActiveViewUnit.stopScreenStatusMonitoring", e4);
            }
            this.f = null;
        }
        Application application = this.c;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.i);
            } catch (Exception e5) {
                zvz.U("Error registering activity lifecycle callbacks.", e5);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        c(3);
        d();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c(2);
        d();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.l = -1;
        e(view);
        c(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.l = -1;
        c(3);
        d();
        f(view);
    }
}
