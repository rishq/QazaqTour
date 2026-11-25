package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class il1 extends xk1 implements bzk, LayoutInflater.Factory2 {
    public static final obw F1 = new obw(0);
    public static final int[] G1 = {R.attr.windowBackground};
    public static final boolean H1 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A;
    public Rect A1;
    public ViewGroup B;
    public Rect B1;
    public TextView C;
    public um1 C1;
    public View D;
    public OnBackInvokedDispatcher D1;
    public boolean E;
    public OnBackInvokedCallback E1;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public hl1[] M;
    public hl1 N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public Configuration S;
    public final int T;
    public int U;
    public int V;
    public boolean W;
    public el1 X;
    public el1 Y;
    public boolean Z;
    public int i1;
    public final Object k;
    public final Context l;
    public Window m;
    public dl1 n;
    public final qk1 o;
    public xb p;
    public gsx q;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public pxm t;
    public n030 u;
    public rc v;
    public ActionBarContextView w;
    public PopupWindow x;
    public vd y;
    public boolean z1;
    public om20 z = null;
    public final v31 y1 = new v31(this, 1);

    public il1(Context context, Window window, qk1 qk1Var, Object obj) {
        mk1 mk1Var = null;
        this.T = -100;
        this.l = context;
        this.o = qk1Var;
        this.k = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof mk1)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    mk1Var = (mk1) context;
                    break;
                }
            }
            if (mk1Var != null) {
                this.T = ((il1) mk1Var.getDelegate()).T;
            }
        }
        if (this.T == -100) {
            String name = this.k.getClass().getName();
            obw obwVar = F1;
            Integer num = (Integer) obwVar.get(name);
            if (num != null) {
                this.T = num.intValue();
                obwVar.remove(this.k.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        ll1.d();
    }

    public static x7j q(Context context) {
        x7j x7jVar;
        if (Build.VERSION.SDK_INT >= 33 || (x7jVar = xk1.d) == null) {
            return null;
        }
        x7j x7jVarB = bl1.b(context.getApplicationContext().getResources().getConfiguration());
        x7j x7jVarW = z7j.w(x7jVar, x7jVarB);
        return x7jVarW.a.a.isEmpty() ? x7jVarB : x7jVarW;
    }

    public static Configuration u(Context context, int i, x7j x7jVar, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (x7jVar != null) {
            bl1.d(configuration2, x7jVar);
        }
        return configuration2;
    }

    public final void A() {
        xb d430Var;
        x();
        if (this.G && (d430Var = this.p) == null) {
            Object obj = this.k;
            if (obj instanceof Activity) {
                d430Var = new d430((Activity) obj, this.H);
                this.p = d430Var;
            } else if (obj instanceof Dialog) {
                d430Var = new d430((Dialog) obj);
                this.p = d430Var;
            }
            if (d430Var != null) {
                d430Var.p(this.z1);
            }
        }
    }

    public final void B(int i) {
        this.i1 = (1 << i) | this.i1;
        if (this.Z) {
            return;
        }
        View decorView = this.m.getDecorView();
        WeakHashMap weakHashMap = tj20.a;
        decorView.postOnAnimation(this.y1);
        this.Z = true;
    }

    public final int C(int i, Context context) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            k530.f("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        el1 el1Var = this.Y;
                        if (el1Var == null) {
                            el1Var = new el1(this, context);
                            this.Y = el1Var;
                        }
                        return el1Var.E();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    el1 el1Var2 = this.X;
                    if (el1Var2 == null) {
                        el1Var2 = new el1(this, mxt.o(context));
                        this.X = el1Var2;
                    }
                    return el1Var2.E();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean D() {
        boolean z = this.O;
        this.O = false;
        hl1 hl1VarZ = z(0);
        if (!hl1VarZ.m) {
            rc rcVar = this.v;
            if (rcVar != null) {
                rcVar.a();
                return true;
            }
            A();
            xb xbVar = this.p;
            if (xbVar == null || !xbVar.b()) {
                return false;
            }
        } else if (!z) {
            t(hl1VarZ, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public final void E(hl1 hl1Var, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = hl1Var.m;
        int i2 = hl1Var.a;
        if (z || this.R) {
            return;
        }
        Context context = this.l;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, hl1Var.h)) {
            t(hl1Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && G(hl1Var, keyEvent)) {
            gl1 gl1Var = hl1Var.e;
            if (gl1Var != null && !hl1Var.n) {
                View view = hl1Var.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                hl1Var.l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = hl1Var.c;
                layoutParams2.windowAnimations = hl1Var.d;
                windowManager.addView(hl1Var.e, layoutParams2);
                hl1Var.m = true;
                if (i2 == 0) {
                    I();
                }
            }
            if (gl1Var == null) {
                A();
                xb xbVar = this.p;
                Context contextE = xbVar != null ? xbVar.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    themeNewTheme.applyStyle(i3, true);
                }
                themeNewTheme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                } else {
                    themeNewTheme.applyStyle(com.qazaqtour.qazaqtour.R.style.Theme_AppCompat_CompactMenu, true);
                }
                qj6 qj6Var = new qj6(context, 0);
                qj6Var.getTheme().setTo(themeNewTheme);
                hl1Var.j = qj6Var;
                TypedArray typedArrayObtainStyledAttributes = qj6Var.obtainStyledAttributes(kwr.j);
                hl1Var.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                hl1Var.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                hl1Var.e = new gl1(this, hl1Var.j);
                hl1Var.c = (byte) 81;
            } else if (hl1Var.n && gl1Var.getChildCount() > 0) {
                hl1Var.e.removeAllViews();
            }
            View view2 = hl1Var.g;
            if (view2 == null) {
                if (hl1Var.h != null) {
                    n030 n030Var = this.u;
                    if (n030Var == null) {
                        n030Var = new n030(this);
                        this.u = n030Var;
                    }
                    if (hl1Var.i == null) {
                        gli gliVar = new gli(hl1Var.j);
                        hl1Var.i = gliVar;
                        gliVar.g(n030Var);
                        dzk dzkVar = hl1Var.h;
                        dzkVar.b(hl1Var.i, dzkVar.a);
                    }
                    View view3 = (View) hl1Var.i.b(hl1Var.e);
                    hl1Var.f = view3;
                    if (view3 != null) {
                    }
                }
                hl1Var.n = true;
                return;
            }
            hl1Var.f = view2;
            if (hl1Var.g != null || hl1Var.i.a().getCount() > 0) {
                ViewGroup.LayoutParams layoutParams3 = hl1Var.f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                hl1Var.e.setBackgroundResource(hl1Var.b);
                ViewParent parent = hl1Var.f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(hl1Var.f);
                }
                hl1Var.e.addView(hl1Var.f, layoutParams3);
                if (!hl1Var.f.hasFocus()) {
                    hl1Var.f.requestFocus();
                }
            }
            hl1Var.n = true;
            return;
            i = -2;
            hl1Var.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = hl1Var.c;
            layoutParams4.windowAnimations = hl1Var.d;
            windowManager.addView(hl1Var.e, layoutParams4);
            hl1Var.m = true;
            if (i2 == 0) {
                I();
            }
        }
    }

    public final boolean F(hl1 hl1Var, int i, KeyEvent keyEvent) {
        dzk dzkVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((hl1Var.k || G(hl1Var, keyEvent)) && (dzkVar = hl1Var.h) != null) {
            return dzkVar.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d0 A[PHI: r6
  0x00d0: PHI (r6v2 dzk) = (r6v1 dzk), (r6v8 dzk) binds: [B:34:0x004e, B:60:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x010b  */
    public final boolean G(hl1 hl1Var, KeyEvent keyEvent) {
        dzk dzkVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        pxm pxmVar;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.R) {
            boolean z = hl1Var.k;
            int i = hl1Var.a;
            if (z) {
                return true;
            }
            hl1 hl1Var2 = this.N;
            if (hl1Var2 != null && hl1Var2 != hl1Var) {
                t(hl1Var2, false);
            }
            Window.Callback callback = this.m.getCallback();
            if (callback != null) {
                hl1Var.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.s();
            }
            if (hl1Var.g == null && (!z2 || !(this.p instanceof z0z))) {
                dzk dzkVar2 = hl1Var.h;
                if (dzkVar2 == null || hl1Var.o) {
                    if (dzkVar2 == null) {
                        Context context = this.l;
                        if ((i == 0 || i == 108) && this.s != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                qj6 qj6Var = new qj6(context, 0);
                                qj6Var.getTheme().setTo(themeNewTheme);
                                context = qj6Var;
                            }
                        }
                        dzk dzkVar3 = new dzk(context);
                        dzkVar3.e = this;
                        dzk dzkVar4 = hl1Var.h;
                        if (dzkVar3 != dzkVar4) {
                            if (dzkVar4 != null) {
                                dzkVar4.t(hl1Var.i);
                            }
                            hl1Var.h = dzkVar3;
                            gli gliVar = hl1Var.i;
                            if (gliVar != null) {
                                dzkVar3.b(gliVar, dzkVar3.a);
                            }
                        }
                        dzkVar2 = hl1Var.h;
                        if (dzkVar2 != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                                pxmVar = this.t;
                                if (pxmVar == null) {
                                    pxmVar = new pxm(this);
                                    this.t = pxmVar;
                                }
                                actionBarOverlayLayout2.r(dzkVar2, pxmVar);
                            }
                            hl1Var.h.y();
                            if (callback.onCreatePanelMenu(i, hl1Var.h)) {
                                hl1Var.o = false;
                            } else {
                                dzkVar = hl1Var.h;
                                if (dzkVar != null) {
                                    if (dzkVar != null) {
                                        dzkVar.t(hl1Var.i);
                                    }
                                    hl1Var.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.s) != null) {
                                    actionBarOverlayLayout.r(null, this.t);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            pxmVar = this.t;
                            if (pxmVar == null) {
                                pxmVar = new pxm(this);
                                this.t = pxmVar;
                            }
                            actionBarOverlayLayout2.r(dzkVar2, pxmVar);
                        }
                        hl1Var.h.y();
                        if (callback.onCreatePanelMenu(i, hl1Var.h)) {
                            dzkVar = hl1Var.h;
                            if (dzkVar != null) {
                                if (dzkVar != null) {
                                    dzkVar.t(hl1Var.i);
                                }
                                hl1Var.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.r(null, this.t);
                            }
                        } else {
                            hl1Var.o = false;
                        }
                    }
                }
                hl1Var.h.y();
                Bundle bundle = hl1Var.p;
                if (bundle != null) {
                    hl1Var.h.u(bundle);
                    hl1Var.p = null;
                }
                if (!callback.onPreparePanel(0, hl1Var.g, hl1Var.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                        actionBarOverlayLayout3.r(null, this.t);
                    }
                    hl1Var.h.x();
                    return false;
                }
                hl1Var.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                hl1Var.h.x();
            }
            hl1Var.k = true;
            hl1Var.l = false;
            this.N = hl1Var;
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.D1 != null && (z(0).m || this.v != null)) {
                z = true;
            }
            if (z && this.E1 == null) {
                this.E1 = cl1.b(this.D1, this);
            } else {
                if (z || (onBackInvokedCallback = this.E1) == null) {
                    return;
                }
                cl1.c(this.D1, onBackInvokedCallback);
                this.E1 = null;
            }
        }
    }

    @Override // defpackage.xk1
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.l);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof il1) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.xk1
    public final void b() {
        if (this.p != null) {
            A();
            if (this.p.h()) {
                return;
            }
            B(0);
        }
    }

    @Override // defpackage.xk1
    public final void d() {
        String strE;
        this.P = true;
        o(false, true);
        y();
        Object obj = this.k;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strE = o41.E(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            if (strE != null) {
                xb xbVar = this.p;
                if (xbVar == null) {
                    this.z1 = true;
                } else {
                    xbVar.p(true);
                }
            }
            synchronized (xk1.i) {
                xk1.f(this);
                xk1.h.add(new WeakReference(this));
            }
        }
        this.S = new Configuration(this.l.getResources().getConfiguration());
        this.Q = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.xk1
    public final void e() {
        if (this.k instanceof Activity) {
            synchronized (xk1.i) {
                xk1.f(this);
            }
        }
        if (this.Z) {
            this.m.getDecorView().removeCallbacks(this.y1);
        }
        this.R = true;
        if (this.T != -100) {
            Object obj = this.k;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                F1.put(this.k.getClass().getName(), Integer.valueOf(this.T));
            } else {
                F1.remove(this.k.getClass().getName());
            }
        } else {
            F1.remove(this.k.getClass().getName());
        }
        xb xbVar = this.p;
        if (xbVar != null) {
            xbVar.k();
        }
        el1 el1Var = this.X;
        if (el1Var != null) {
            el1Var.c();
        }
        el1 el1Var2 = this.Y;
        if (el1Var2 != null) {
            el1Var2.c();
        }
    }

    @Override // defpackage.xk1
    public final boolean g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.K && i == 108) {
            return false;
        }
        if (this.G && i == 1) {
            this.G = false;
        }
        if (i == 1) {
            H();
            this.K = true;
            return true;
        }
        if (i == 2) {
            H();
            this.E = true;
            return true;
        }
        if (i == 5) {
            H();
            this.F = true;
            return true;
        }
        if (i == 10) {
            H();
            this.I = true;
            return true;
        }
        if (i == 108) {
            H();
            this.G = true;
            return true;
        }
        if (i != 109) {
            return this.m.requestFeature(i);
        }
        H();
        this.H = true;
        return true;
    }

    @Override // defpackage.xk1
    public final void h(int i) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.l).inflate(i, viewGroup);
        this.n.b(this.m.getCallback());
    }

    @Override // defpackage.xk1
    public final void i(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.n.b(this.m.getCallback());
    }

    @Override // defpackage.bzk
    public final void j(dzk dzkVar) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout == null || !actionBarOverlayLayout.e() || (ViewConfiguration.get(this.l).hasPermanentMenuKey() && !this.s.o())) {
            hl1 hl1VarZ = z(0);
            hl1VarZ.n = true;
            t(hl1VarZ, false);
            E(hl1VarZ, null);
            return;
        }
        Window.Callback callback = this.m.getCallback();
        if (this.s.p()) {
            this.s.k();
            if (this.R) {
                return;
            }
            callback.onPanelClosed(108, z(0).h);
            return;
        }
        if (callback == null || this.R) {
            return;
        }
        if (this.Z && (1 & this.i1) != 0) {
            View decorView = this.m.getDecorView();
            v31 v31Var = this.y1;
            decorView.removeCallbacks(v31Var);
            v31Var.run();
        }
        hl1 hl1VarZ2 = z(0);
        dzk dzkVar2 = hl1VarZ2.h;
        if (dzkVar2 == null || hl1VarZ2.o || !callback.onPreparePanel(0, hl1VarZ2.g, dzkVar2)) {
            return;
        }
        callback.onMenuOpened(108, hl1VarZ2.h);
        this.s.t();
    }

    @Override // defpackage.xk1
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.n.b(this.m.getCallback());
    }

    @Override // defpackage.xk1
    public final void l(CharSequence charSequence) {
        this.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        xb xbVar = this.p;
        if (xbVar != null) {
            xbVar.A(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // defpackage.xk1
    public final rc m(qc qcVar) {
        rc rcVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (qcVar == null) {
            k530.l("ActionMode callback can not be null.");
            return null;
        }
        rc rcVar = this.v;
        if (rcVar != null) {
            rcVar.a();
        }
        tb60 tb60Var = new tb60((Object) this, (Object) qcVar, (byte) 4);
        A();
        xb xbVar = this.p;
        qk1 qk1Var = this.o;
        if (xbVar != null) {
            rc rcVarB = xbVar.B(tb60Var);
            this.v = rcVarB;
            if (rcVarB != null) {
                qk1Var.onSupportActionModeStarted(rcVarB);
            }
        }
        if (this.v == null) {
            om20 om20Var = this.z;
            if (om20Var != null) {
                om20Var.b();
            }
            rc rcVar2 = this.v;
            if (rcVar2 != null) {
                rcVar2.a();
            }
            if (this.R) {
                rcVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    rcVarOnWindowStartingSupportActionMode = qk1Var.onWindowStartingSupportActionMode(tb60Var);
                } catch (AbstractMethodError unused) {
                    rcVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (rcVarOnWindowStartingSupportActionMode != null) {
                this.v = rcVarOnWindowStartingSupportActionMode;
            } else {
                byte b = 1;
                if (this.w == null) {
                    boolean z = this.J;
                    Context context = this.l;
                    if (z) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            qj6 qj6Var = new qj6(context, 0);
                            qj6Var.getTheme().setTo(themeNewTheme);
                            context = qj6Var;
                        }
                        this.w = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.qazaqtour.qazaqtour.R.attr.actionModePopupWindowStyle);
                        this.x = popupWindow;
                        baj.d0(popupWindow);
                        this.x.setContentView(this.w);
                        this.x.setWidth(-1);
                        context.getTheme().resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarSize, typedValue, true);
                        this.w.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.x.setHeight(-2);
                        this.y = new vd(this, b);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(com.qazaqtour.qazaqtour.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            A();
                            xb xbVar2 = this.p;
                            Context contextE = xbVar2 != null ? xbVar2.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.w = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.w != null) {
                    om20 om20Var2 = this.z;
                    if (om20Var2 != null) {
                        om20Var2.b();
                    }
                    this.w.e();
                    x1x x1xVar = new x1x(this.w.getContext(), this.w, tb60Var);
                    if (tb60Var.v(x1xVar, x1xVar.c())) {
                        x1xVar.g();
                        this.w.c(x1xVar);
                        this.v = x1xVar;
                        boolean z2 = this.A && (viewGroup = this.B) != null && viewGroup.isLaidOut();
                        ActionBarContextView actionBarContextView = this.w;
                        if (z2) {
                            actionBarContextView.setAlpha(0.0f);
                            om20 om20VarB = tj20.b(this.w);
                            om20VarB.a(1.0f);
                            this.z = om20VarB;
                            om20VarB.d(new zk1(this, b));
                        } else {
                            actionBarContextView.setAlpha(1.0f);
                            this.w.setVisibility(0);
                            if (this.w.getParent() instanceof View) {
                                View view = (View) this.w.getParent();
                                WeakHashMap weakHashMap = tj20.a;
                                view.requestApplyInsets();
                            }
                        }
                        if (this.x != null) {
                            this.m.getDecorView().post(this.y);
                        }
                    } else {
                        this.v = null;
                    }
                }
            }
            rc rcVar3 = this.v;
            if (rcVar3 != null) {
                qk1Var.onSupportActionModeStarted(rcVar3);
            }
            I();
            this.v = this.v;
        }
        I();
        return this.v;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.bzk
    public final boolean n(dzk dzkVar, MenuItem menuItem) {
        hl1 hl1Var;
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !this.R) {
            dzk dzkVarM = dzkVar.m();
            hl1[] hl1VarArr = this.M;
            int length = hl1VarArr != null ? hl1VarArr.length : 0;
            for (int i = 0; i < length; i++) {
                hl1Var = hl1VarArr[i];
                if (hl1Var != null && hl1Var.h == dzkVarM) {
                    if (hl1Var != null) {
                        return callback.onMenuItemSelected(hl1Var.a, menuItem);
                    }
                }
            }
            hl1Var = null;
            if (hl1Var != null) {
                return callback.onMenuItemSelected(hl1Var.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.R) {
            return false;
        }
        int i2 = this.T;
        if (i2 == -100) {
            i2 = xk1.c;
        }
        Context context = this.l;
        int iC = C(i2, context);
        int i3 = Build.VERSION.SDK_INT;
        x7j x7jVarQ = i3 < 33 ? q(context) : null;
        if (!z2 && x7jVarQ != null) {
            x7jVarQ = bl1.b(context.getResources().getConfiguration());
        }
        Configuration configurationU = u(context, iC, x7jVarQ, null, false);
        boolean z4 = this.W;
        boolean z5 = true;
        Object obj = this.k;
        if (z4 || !(obj instanceof Activity)) {
            this.W = true;
            i = this.V;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.V = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.V = 0;
                }
                this.W = true;
                i = this.V;
            }
        }
        Configuration configuration = this.S;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationU.uiMode & 48;
        x7j x7jVarB = bl1.b(configuration);
        x7j x7jVarB2 = x7jVarQ == null ? null : bl1.b(configurationU);
        int i6 = i4 != i5 ? 512 : 0;
        if (x7jVarB2 != null && !x7jVarB.equals(x7jVarB2)) {
            i6 |= 8196;
        }
        if (((~i) & i6) != 0 && z && this.P && ((H1 || this.Q) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationU.getLayoutDirection());
                }
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i & i6) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            if (x7jVarB2 != null) {
                bl1.d(configuration2, x7jVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i7 = this.U;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.U, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof l8i) {
                    if (((l8i) activity2).getLifecycle().b().isAtLeast(k7i.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.Q && !this.R) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z5 && (obj instanceof mk1)) {
            if ((i6 & 512) != 0) {
                ((mk1) obj).onNightModeChanged(iC);
            }
            if ((i6 & 4) != 0) {
                ((mk1) obj).onLocalesChanged(x7jVarQ);
            }
        }
        if (x7jVarB2 != null) {
            bl1.c(bl1.b(context.getResources().getConfiguration()));
        }
        el1 el1Var = this.X;
        if (i2 == 0) {
            if (el1Var == null) {
                el1Var = new el1(this, mxt.o(context));
                this.X = el1Var;
            }
            el1Var.y();
        } else if (el1Var != null) {
            el1Var.c();
        }
        el1 el1Var2 = this.Y;
        if (i2 == 3) {
            if (el1Var2 == null) {
                el1Var2 = new el1(this, context);
                this.Y = el1Var2;
            }
            el1Var2.y();
        } else if (el1Var2 != null) {
            el1Var2.c();
        }
        return z5;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View sl1Var;
        um1 um1Var = this.C1;
        View view2 = null;
        if (um1Var == null) {
            int[] iArr = kwr.j;
            Context context2 = this.l;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                um1Var = new um1();
                this.C1 = um1Var;
            } else {
                try {
                    um1Var = (um1) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.C1 = um1Var;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    um1Var = new um1();
                    this.C1 = um1Var;
                }
            }
        }
        int i = od20.a;
        um1Var.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kwr.z, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context qj6Var = (resourceId == 0 || ((context instanceof qj6) && ((qj6) context).a == resourceId)) ? context : new qj6(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : HttpConstants.CR;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                sl1Var = new sl1(qj6Var, attributeSet);
                break;
            case 1:
                sl1Var = new rk1(qj6Var, attributeSet);
                break;
            case 2:
                sl1Var = new ql1(qj6Var, attributeSet);
                break;
            case 3:
                sl1Var = um1Var.e(qj6Var, attributeSet);
                break;
            case 4:
                sl1Var = new AppCompatImageButton(qj6Var, attributeSet);
                break;
            case 5:
                sl1Var = new ul1(qj6Var, attributeSet);
                break;
            case 6:
                sl1Var = new AppCompatSpinner(qj6Var, attributeSet);
                break;
            case 7:
                sl1Var = um1Var.d(qj6Var, attributeSet);
                break;
            case 8:
                sl1Var = new sm1(qj6Var, attributeSet);
                break;
            case 9:
                sl1Var = new AppCompatImageView(qj6Var, attributeSet);
                break;
            case 10:
                sl1Var = um1Var.a(qj6Var, attributeSet);
                break;
            case 11:
                sl1Var = um1Var.c(qj6Var, attributeSet);
                break;
            case 12:
                sl1Var = new nl1(qj6Var, attributeSet);
                break;
            case 13:
                sl1Var = um1Var.b(qj6Var, attributeSet);
                break;
            default:
                sl1Var = null;
                break;
        }
        if (sl1Var == null && context != qj6Var) {
            Object[] objArr = um1Var.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, Action.CLASS_ATTRIBUTE);
            }
            try {
                objArr[0] = qj6Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = um1.g;
                        if (i2 < 3) {
                            View viewF = um1Var.f(qj6Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = um1Var.f(qj6Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            sl1Var = view2;
        }
        if (sl1Var != null) {
            Context context3 = sl1Var.getContext();
            if ((context3 instanceof ContextWrapper) && sl1Var.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, um1.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    sl1Var.setOnClickListener(new tm1(sl1Var, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = qj6Var.obtainStyledAttributes(attributeSet, um1.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = tj20.a;
                    new hj20(com.qazaqtour.qazaqtour.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 3).a(sl1Var, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = qj6Var.obtainStyledAttributes(attributeSet, um1.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    tj20.p(sl1Var, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = qj6Var.obtainStyledAttributes(attributeSet, um1.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = tj20.a;
                    new hj20(com.qazaqtour.qazaqtour.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(sl1Var, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return sl1Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    public final void p(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.m != null) {
            k530.f("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof dl1) {
            k530.f("AppCompat has already installed itself into the Window");
            return;
        }
        dl1 dl1Var = new dl1(this, callback);
        this.n = dl1Var;
        window.setCallback(dl1Var);
        Context context = this.l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, G1);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            ll1 ll1VarA = ll1.a();
            synchronized (ll1VarA) {
                drawableE = ll1VarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.m = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.D1) != null) {
            return;
        }
        Object obj = this.k;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.E1) != null) {
            cl1.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.E1 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.D1 = cl1.a(activity);
            } else {
                this.D1 = null;
            }
        } else {
            this.D1 = null;
        }
        I();
    }

    public final void r(int i, hl1 hl1Var, dzk dzkVar) {
        if (dzkVar == null) {
            if (hl1Var == null && i >= 0) {
                hl1[] hl1VarArr = this.M;
                if (i < hl1VarArr.length) {
                    hl1Var = hl1VarArr[i];
                }
            }
            if (hl1Var != null) {
                dzkVar = hl1Var.h;
            }
        }
        if ((hl1Var == null || hl1Var.m) && !this.R) {
            dl1 dl1Var = this.n;
            Window.Callback callback = this.m.getCallback();
            dl1Var.getClass();
            try {
                dl1Var.e = true;
                callback.onPanelClosed(i, dzkVar);
            } finally {
                dl1Var.e = false;
            }
        }
    }

    public final void s(dzk dzkVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.s.f();
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !this.R) {
            callback.onPanelClosed(108, dzkVar);
        }
        this.L = false;
    }

    public final void t(hl1 hl1Var, boolean z) {
        gl1 gl1Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && hl1Var.a == 0 && (actionBarOverlayLayout = this.s) != null && actionBarOverlayLayout.p()) {
            s(hl1Var.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.l.getSystemService("window");
        if (windowManager != null && hl1Var.m && (gl1Var = hl1Var.e) != null) {
            windowManager.removeView(gl1Var);
            if (z) {
                r(hl1Var.a, hl1Var, null);
            }
        }
        hl1Var.k = false;
        hl1Var.l = false;
        hl1Var.m = false;
        hl1Var.f = null;
        hl1Var.n = true;
        if (this.N == hl1Var) {
            this.N = null;
        }
        if (hl1Var.a == 0) {
            I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8 A[RETURN] */
    public final boolean v(KeyEvent keyEvent) {
        int keyCode;
        hl1 hl1VarZ;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean zK;
        boolean zG;
        AudioManager audioManager;
        hl1 hl1VarZ2;
        Object obj = this.k;
        if (((obj instanceof jhh) || (obj instanceof kl1)) && this.m.getDecorView() != null) {
            WeakHashMap weakHashMap = tj20.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            dl1 dl1Var = this.n;
            Window.Callback callback = this.m.getCallback();
            dl1Var.getClass();
            try {
                dl1Var.d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                dl1Var.d = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.O = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                hl1VarZ2 = z(0);
                                if (!hl1VarZ2.m) {
                                    G(hl1VarZ2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.v == null) {
                                hl1VarZ = z(0);
                                actionBarOverlayLayout = this.s;
                                context = this.l;
                                if (actionBarOverlayLayout != null || !actionBarOverlayLayout.e() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                    z = hl1VarZ.m;
                                    if (!z || hl1VarZ.l) {
                                        t(hl1VarZ, true);
                                        zK = z;
                                    } else if (hl1VarZ.k) {
                                        if (hl1VarZ.o) {
                                            hl1VarZ.k = false;
                                            zG = G(hl1VarZ, keyEvent);
                                        } else {
                                            zG = true;
                                        }
                                        if (zG) {
                                            E(hl1VarZ, keyEvent);
                                            zK = true;
                                        } else {
                                            zK = false;
                                        }
                                    } else {
                                        zK = false;
                                    }
                                } else if (this.s.p()) {
                                    zK = this.s.k();
                                } else if (this.R || !G(hl1VarZ, keyEvent)) {
                                    zK = false;
                                } else {
                                    zK = this.s.t();
                                }
                                if (zK) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService(ContentType.Audio.TYPE);
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (D()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                dl1Var.d = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.O = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        hl1VarZ2 = z(0);
                        if (!hl1VarZ2.m) {
                            G(hl1VarZ2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.v == null) {
                        hl1VarZ = z(0);
                        actionBarOverlayLayout = this.s;
                        context = this.l;
                        if (actionBarOverlayLayout != null) {
                            z = hl1VarZ.m;
                            if (z) {
                                t(hl1VarZ, true);
                                zK = z;
                            } else {
                                t(hl1VarZ, true);
                                zK = z;
                            }
                        } else {
                            z = hl1VarZ.m;
                            if (z) {
                                t(hl1VarZ, true);
                                zK = z;
                            } else {
                                t(hl1VarZ, true);
                                zK = z;
                            }
                        }
                        if (zK) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService(ContentType.Audio.TYPE);
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (D()) {
                return false;
            }
        }
        return true;
    }

    public final void w(int i) {
        hl1 hl1VarZ = z(i);
        if (hl1VarZ.h != null) {
            Bundle bundle = new Bundle();
            hl1VarZ.h.v(bundle);
            if (bundle.size() > 0) {
                hl1VarZ.p = bundle;
            }
            hl1VarZ.h.y();
            hl1VarZ.h.clear();
        }
        hl1VarZ.o = true;
        hl1VarZ.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            hl1 hl1VarZ2 = z(0);
            hl1VarZ2.k = false;
            G(hl1VarZ2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.A) {
            return;
        }
        Context context = this.l;
        int[] iArr = kwr.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            k530.f("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.m.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.K) {
            viewGroup = this.I ? (ViewGroup) layoutInflaterFrom.inflate(com.qazaqtour.qazaqtour.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.qazaqtour.qazaqtour.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.qazaqtour.qazaqtour.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.qazaqtour.qazaqtour.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new qj6(context, typedValue.resourceId) : context).inflate(com.qazaqtour.qazaqtour.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.qazaqtour.qazaqtour.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.m.getCallback());
            if (this.H) {
                this.s.m(109);
            }
            if (this.E) {
                this.s.m(2);
            }
            if (this.F) {
                this.s.m(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.G);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.H);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.J);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.I);
            sb.append(", windowNoTitle: ");
            k530.l(u.m(" }", sb, this.K));
            return;
        }
        yk1 yk1Var = new yk1(this);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(viewGroup, yk1Var);
        if (this.s == null) {
            this.C = (TextView) viewGroup.findViewById(com.qazaqtour.qazaqtour.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.qazaqtour.qazaqtour.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.m.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.m.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new yk1(this));
        this.B = viewGroup;
        Object obj = this.k;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.r;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                xb xbVar = this.p;
                if (xbVar != null) {
                    xbVar.A(title);
                } else {
                    TextView textView = this.C;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.m.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(SyslogConstants.LOG_CLOCK)) {
            typedArrayObtainStyledAttributes2.getValue(SyslogConstants.LOG_CLOCK, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.A = true;
        hl1 hl1VarZ = z(0);
        if (this.R || hl1VarZ.h != null) {
            return;
        }
        B(108);
    }

    public final void y() {
        if (this.m == null) {
            Object obj = this.k;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.m != null) {
            return;
        }
        k530.f("We have not been given a Window");
    }

    public final hl1 z(int i) {
        hl1[] hl1VarArr = this.M;
        if (hl1VarArr == null || hl1VarArr.length <= i) {
            hl1[] hl1VarArr2 = new hl1[i + 1];
            if (hl1VarArr != null) {
                System.arraycopy(hl1VarArr, 0, hl1VarArr2, 0, hl1VarArr.length);
            }
            this.M = hl1VarArr2;
            hl1VarArr = hl1VarArr2;
        }
        hl1 hl1Var = hl1VarArr[i];
        if (hl1Var != null) {
            return hl1Var;
        }
        hl1 hl1Var2 = new hl1();
        hl1Var2.a = i;
        hl1Var2.n = false;
        hl1VarArr[i] = hl1Var2;
        return hl1Var2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
