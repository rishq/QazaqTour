package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d430 extends xb implements dc {
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public di8 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public c430 i;
    public c430 j;
    public tb60 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public pvv t;
    public boolean u;
    public boolean v;
    public final b430 w;
    public final b430 x;
    public final swf y;
    public static final AccelerateInterpolator z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public d430(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new b430(this, (byte) 0);
        this.x = new b430(this, (byte) 1);
        this.y = new swf((Object) this, (byte) 29);
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.xb
    public final void A(CharSequence charSequence) {
        e1z e1zVar = (e1z) this.e;
        if (e1zVar.g) {
            return;
        }
        Toolbar toolbar = e1zVar.a;
        e1zVar.h = charSequence;
        if ((e1zVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (e1zVar.g) {
                tj20.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.xb
    public final rc B(tb60 tb60Var) {
        c430 c430Var = this.i;
        if (c430Var != null) {
            c430Var.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.e();
        c430 c430Var2 = new c430(this, this.f.getContext(), tb60Var);
        if (!c430Var2.q()) {
            return null;
        }
        this.i = c430Var2;
        c430Var2.g();
        this.f.c(c430Var2);
        C(true);
        return c430Var2;
    }

    public final void C(boolean z2) {
        om20 om20VarI;
        om20 om20VarI2;
        boolean z3 = this.r;
        if (z2) {
            if (!z3) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                G(false);
            }
        } else if (z3) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            G(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        di8 di8Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((e1z) di8Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((e1z) di8Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            e1z e1zVar = (e1z) di8Var;
            om20VarI = tj20.b(e1zVar.a);
            om20VarI.a(0.0f);
            om20VarI.c(100L);
            om20VarI.d(new d1z(e1zVar, 4));
            om20VarI2 = this.f.i(0, 200L);
        } else {
            e1z e1zVar2 = (e1z) di8Var;
            om20 om20VarB = tj20.b(e1zVar2.a);
            om20VarB.a(1.0f);
            om20VarB.c(200L);
            om20VarB.d(new d1z(e1zVar2, 0));
            om20VarI = this.f.i(8, 100L);
            om20VarI2 = om20VarB;
        }
        pvv pvvVar = new pvv();
        pvvVar.d(om20VarI, om20VarI2);
        pvvVar.i();
    }

    public final void D(View view) {
        di8 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.alltrails.alltrails.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.alltrails.alltrails.R.id.action_bar);
        if (callbackFindViewById instanceof di8) {
            wrapper = (di8) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.alltrails.alltrails.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.alltrails.alltrails.R.id.action_bar_container);
        this.d = actionBarContainer;
        di8 di8Var = this.e;
        if (di8Var == null || this.f == null || actionBarContainer == null) {
            k530.f(d430.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((e1z) di8Var).a.getContext();
        this.a = context;
        if ((((e1z) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        v();
        F(context.getResources().getBoolean(com.alltrails.alltrails.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, kwr.a, com.alltrails.alltrails.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            if (!this.c.n()) {
                k530.f("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.v = true;
                this.c.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = tj20.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void E(int i, int i2) {
        e1z e1zVar = (e1z) this.e;
        int i3 = e1zVar.b;
        if ((i2 & 4) != 0) {
            this.h = true;
        }
        e1zVar.a((i & i2) | ((~i2) & i3));
    }

    public final void F(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((e1z) this.e).getClass();
        } else {
            ((e1z) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((e1z) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void G(boolean z2) {
        byte b = 1;
        boolean z3 = this.r || !(this.p || this.q);
        boolean z4 = this.s;
        swf swfVar = this.y;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.s = false;
                pvv pvvVar = this.t;
                if (pvvVar != null) {
                    pvvVar.a();
                }
                int i = this.n;
                b430 b430Var = this.w;
                if (i != 0 || (!this.u && !z2)) {
                    b430Var.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                pvv pvvVar2 = new pvv();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                om20 om20VarB = tj20.b(this.d);
                om20VarB.e(f);
                View view2 = (View) om20VarB.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(swfVar != null ? new ywx(swfVar, view2, b) : null);
                }
                pvvVar2.c(om20VarB);
                if (this.o && view != null) {
                    om20 om20VarB2 = tj20.b(view);
                    om20VarB2.e(f);
                    pvvVar2.c(om20VarB2);
                }
                pvvVar2.g(z);
                pvvVar2.f();
                pvvVar2.h(b430Var);
                this.t = pvvVar2;
                pvvVar2.i();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.s = true;
        pvv pvvVar3 = this.t;
        if (pvvVar3 != null) {
            pvvVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        b430 b430Var2 = this.x;
        if (i2 == 0 && (this.u || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            pvv pvvVar4 = new pvv();
            om20 om20VarB3 = tj20.b(this.d);
            om20VarB3.e(0.0f);
            View view3 = (View) om20VarB3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(swfVar != null ? new ywx(swfVar, view3, b) : null);
            }
            pvvVar4.c(om20VarB3);
            if (this.o && view != null) {
                view.setTranslationY(f2);
                om20 om20VarB4 = tj20.b(view);
                om20VarB4.e(0.0f);
                pvvVar4.c(om20VarB4);
            }
            pvvVar4.g(A);
            pvvVar4.f();
            pvvVar4.h(b430Var2);
            this.t = pvvVar4;
            pvvVar4.i();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            b430Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = tj20.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    @Override // defpackage.xb
    public final boolean b() {
        v0z v0zVar;
        di8 di8Var = this.e;
        if (di8Var == null || (v0zVar = ((e1z) di8Var).a.N) == null || v0zVar.c == null) {
            return false;
        }
        v0z v0zVar2 = ((e1z) di8Var).a.N;
        ozk ozkVar = v0zVar2 == null ? null : v0zVar2.c;
        if (ozkVar == null) {
            return true;
        }
        ozkVar.collapseActionView();
        return true;
    }

    @Override // defpackage.xb
    public final void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        fbu.u(arrayList.get(0));
        throw null;
    }

    @Override // defpackage.xb
    public final int d() {
        return ((e1z) this.e).b;
    }

    @Override // defpackage.xb
    public final Context e() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(com.alltrails.alltrails.R.attr.actionBarWidgetTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.a, i);
            this.b = contextThemeWrapper;
            return contextThemeWrapper;
        }
        Context context2 = this.a;
        this.b = context2;
        return context2;
    }

    @Override // defpackage.xb
    public final CharSequence f() {
        return ((e1z) this.e).a.getTitle();
    }

    @Override // defpackage.xb
    public final void g() {
        if (this.p) {
            return;
        }
        this.p = true;
        G(false);
    }

    @Override // defpackage.xb
    public final boolean i() {
        int height = this.d.getHeight();
        if (this.s) {
            return height == 0 || this.c.getActionBarHideOffset() < height;
        }
        return false;
    }

    @Override // defpackage.xb
    public final void j() {
        F(this.a.getResources().getBoolean(com.alltrails.alltrails.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.xb
    public final boolean l(int i, KeyEvent keyEvent) {
        dzk dzkVarC;
        c430 c430Var = this.i;
        if (c430Var == null || (dzkVarC = c430Var.c()) == null) {
            return false;
        }
        dzkVarC.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return dzkVarC.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.xb
    public final void o(ColorDrawable colorDrawable) {
        this.d.setPrimaryBackground(colorDrawable);
    }

    @Override // defpackage.xb
    public final void p(boolean z2) {
        if (this.h) {
            return;
        }
        q(z2);
    }

    @Override // defpackage.xb
    public final void q(boolean z2) {
        E(z2 ? 4 : 0, 4);
    }

    @Override // defpackage.xb
    public final void r(boolean z2) {
        E(z2 ? 2 : 0, 2);
    }

    @Override // defpackage.xb
    public final void s(boolean z2) {
        E(z2 ? 8 : 0, 8);
    }

    @Override // defpackage.xb
    public final void t(int i) {
        e1z e1zVar = (e1z) this.e;
        Toolbar toolbar = e1zVar.a;
        Drawable drawableQ = i != 0 ? cn1.Q(toolbar.getContext(), i) : null;
        e1zVar.f = drawableQ;
        if ((e1zVar.b & 4) == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawableQ == null) {
            drawableQ = e1zVar.o;
        }
        toolbar.setNavigationIcon(drawableQ);
    }

    @Override // defpackage.xb
    public final void u(Drawable drawable) {
        e1z e1zVar = (e1z) this.e;
        e1zVar.f = drawable;
        int i = e1zVar.b & 4;
        Toolbar toolbar = e1zVar.a;
        if (i == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = e1zVar.o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // defpackage.xb
    public final void v() {
        this.e.getClass();
    }

    @Override // defpackage.xb
    public final void w() {
        e1z e1zVar = (e1z) this.e;
        e1zVar.e = null;
        e1zVar.c();
    }

    @Override // defpackage.xb
    public final void x(boolean z2) {
        pvv pvvVar;
        this.u = z2;
        if (z2 || (pvvVar = this.t) == null) {
            return;
        }
        pvvVar.a();
    }

    @Override // defpackage.xb
    public final void y(int i) {
        z(this.a.getString(i));
    }

    @Override // defpackage.xb
    public final void z(CharSequence charSequence) {
        e1z e1zVar = (e1z) this.e;
        e1zVar.g = true;
        Toolbar toolbar = e1zVar.a;
        e1zVar.h = charSequence;
        if ((e1zVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (e1zVar.g) {
                tj20.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    public d430(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new b430(this, (byte) 0);
        this.x = new b430(this, (byte) 1);
        this.y = new swf((Object) this, (byte) 29);
        D(dialog.getWindow().getDecorView());
    }
}
