package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m73 {
    public final ViewGroup a;
    public final Context b;
    public final l73 c;
    public final oi6 d;
    public int e;
    public j73 f;
    public final g73 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public ArrayList n;
    public final AccessibilityManager o;
    public final i73 p = new i73(this);
    public static final int[] r = {R.attr.snackbarStyle};
    public static final String s = m73.class.getSimpleName();
    public static final Handler q = new Handler(Looper.getMainLooper(), new f73(0));

    public m73(Context context, ViewGroup viewGroup, View view, oi6 oi6Var) {
        byte b = 0;
        this.g = new g73(this, b);
        if (view == null) {
            k530.l("Transient bottom bar must have non-null content");
            throw null;
        }
        if (oi6Var == null) {
            k530.l("Transient bottom bar must have non-null callback");
            throw null;
        }
        this.a = viewGroup;
        this.d = oi6Var;
        this.b = context;
        isg.u(context, isg.g, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(r);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        l73 l73Var = (l73) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.c = l73Var;
        l73Var.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = l73Var.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.c.setTextColor(a930.L(bb20.y0(snackbarContentLayout, R.attr.colorSurface), actionTextColorAlpha, snackbarContentLayout.c.getCurrentTextColor()));
            }
            snackbarContentLayout.setMaxInlineActionWidth(l73Var.getMaxInlineActionWidth());
        }
        l73Var.addView(view);
        WeakHashMap weakHashMap = tj20.a;
        l73Var.setAccessibilityLiveRegion(1);
        l73Var.setImportantForAccessibility(1);
        l73Var.setFitsSystemWindows(true);
        lj20.c(l73Var, new mpd((Object) this, (byte) 6));
        tj20.o(l73Var, new h73(this, b));
        this.o = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public final void a(hu huVar) {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.n = arrayList;
        }
        arrayList.add(huVar);
    }

    public void b() {
        c(3);
    }

    public final void c(int i) {
        zdk zdkVarM = zdk.m();
        i73 i73Var = this.p;
        synchronized (zdkVarM.b) {
            try {
                if (zdkVarM.w(i73Var)) {
                    zdkVarM.e((vow) zdkVarM.d, i);
                } else {
                    vow vowVar = (vow) zdkVarM.e;
                    if ((vowVar == null || i73Var == null || vowVar.a.get() != i73Var) ? false : true) {
                        zdkVarM.e((vow) zdkVarM.e, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final View d() {
        j73 j73Var = this.f;
        if (j73Var == null) {
            return null;
        }
        return (View) j73Var.c.get();
    }

    public int e() {
        return this.e;
    }

    public final l73 f() {
        return this.c;
    }

    public final void g() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.c.getRootWindowInsets()) == null) {
            return;
        }
        this.k = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        m();
    }

    public final void h(int i) {
        zdk zdkVarM = zdk.m();
        i73 i73Var = this.p;
        synchronized (zdkVarM.b) {
            try {
                if (zdkVarM.w(i73Var)) {
                    zdkVarM.d = null;
                    if (((vow) zdkVarM.e) != null) {
                        zdkVarM.J();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                hu huVar = (hu) this.n.get(size);
                huVar.getClass();
                if (b0f.k(Integer.valueOf(i), 2, 0)) {
                    iu iuVar = huVar.a;
                    SaveToListItem saveToListItem = (SaveToListItem) iuVar.h;
                    if (saveToListItem != null) {
                        iuVar.h = null;
                        ln1.f0((to6) iuVar.g, null, null, new gu(iuVar, saveToListItem, null), 3);
                    }
                }
            }
        }
        ViewParent parent = this.c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.c);
        }
    }

    public final void i() {
        zdk zdkVarM = zdk.m();
        i73 i73Var = this.p;
        synchronized (zdkVarM.b) {
            try {
                if (zdkVarM.w(i73Var)) {
                    zdkVarM.H((vow) zdkVarM.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hu) this.n.get(size)).getClass();
            }
        }
    }

    public final void j(BottomNavigationView bottomNavigationView) {
        j73 j73Var;
        j73 j73Var2 = this.f;
        if (j73Var2 != null) {
            j73Var2.a();
        }
        if (bottomNavigationView == null) {
            j73Var = null;
        } else {
            j73 j73Var3 = new j73(this, bottomNavigationView);
            WeakHashMap weakHashMap = tj20.a;
            if (bottomNavigationView.isAttachedToWindow()) {
                bottomNavigationView.getViewTreeObserver().addOnGlobalLayoutListener(j73Var3);
            }
            bottomNavigationView.addOnAttachStateChangeListener(j73Var3);
            j73Var = j73Var3;
        }
        this.f = j73Var;
    }

    public void k() {
        zdk zdkVarM = zdk.m();
        int iE = e();
        i73 i73Var = this.p;
        synchronized (zdkVarM.b) {
            try {
                if (zdkVarM.w(i73Var)) {
                    vow vowVar = (vow) zdkVarM.d;
                    vowVar.b = iE;
                    ((Handler) zdkVarM.c).removeCallbacksAndMessages(vowVar);
                    zdkVarM.H((vow) zdkVarM.d);
                    return;
                }
                vow vowVar2 = (vow) zdkVarM.e;
                if ((vowVar2 == null || i73Var == null || vowVar2.a.get() != i73Var) ? false : true) {
                    ((vow) zdkVarM.e).b = iE;
                } else {
                    zdkVarM.e = new vow(iE, i73Var);
                }
                vow vowVar3 = (vow) zdkVarM.d;
                if (vowVar3 == null || !zdkVarM.e(vowVar3, 4)) {
                    zdkVarM.d = null;
                    zdkVarM.J();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z = true;
        AccessibilityManager accessibilityManager = this.o;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z = false;
        }
        l73 l73Var = this.c;
        if (z) {
            l73Var.post(new g73(this, (byte) 2));
            return;
        }
        if (l73Var.getParent() != null) {
            l73Var.setVisibility(0);
        }
        i();
    }

    public final void m() {
        l73 l73Var = this.c;
        ViewGroup.LayoutParams layoutParams = l73Var.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || l73Var.j == null) {
            Log.w(s, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (l73Var.getParent() == null) {
            return;
        }
        int i = d() != null ? this.l : this.h;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = l73Var.j;
        marginLayoutParams.bottomMargin = rect.bottom + i;
        marginLayoutParams.leftMargin = rect.left + this.i;
        marginLayoutParams.rightMargin = rect.right + this.j;
        marginLayoutParams.topMargin = rect.top;
        l73Var.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || this.k <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = l73Var.getLayoutParams();
        if ((layoutParams2 instanceof gm6) && (((gm6) layoutParams2).a instanceof SwipeDismissBehavior)) {
            g73 g73Var = this.g;
            l73Var.removeCallbacks(g73Var);
            l73Var.post(g73Var);
        }
    }
}
