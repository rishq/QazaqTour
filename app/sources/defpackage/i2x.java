package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i2x extends xzk implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context c;
    public final dzk d;
    public final azk e;
    public final boolean f;
    public final int g;
    public final int h;
    public final d0l i;
    public PopupWindow.OnDismissListener l;
    public View m;
    public View n;
    public e0l o;
    public ViewTreeObserver p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean u;
    public final xl1 j = new xl1(this, 4);
    public final i61 k = new i61(this, 3);
    public int t = 0;

    public i2x(Context context, dzk dzkVar, View view, int i, boolean z) {
        this.c = context;
        this.d = dzkVar;
        this.f = z;
        this.e = new azk(dzkVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.m = view;
        this.i = new d0l(context, null, i, 0);
        dzkVar.b(this, context);
    }

    @Override // defpackage.caw
    public final void a() {
        View view;
        if (b()) {
            return;
        }
        if (this.q || (view = this.m) == null) {
            k530.f("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.n = view;
        d0l d0lVar = this.i;
        rl1 rl1Var = d0lVar.z;
        rl1 rl1Var2 = d0lVar.z;
        rl1Var.setOnDismissListener(this);
        d0lVar.q = this;
        d0lVar.y = true;
        rl1Var2.setFocusable(true);
        View view2 = this.n;
        boolean z = this.p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.p = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.j);
        }
        view2.addOnAttachStateChangeListener(this.k);
        d0lVar.p = view2;
        d0lVar.m = this.t;
        boolean z2 = this.r;
        Context context = this.c;
        azk azkVar = this.e;
        if (!z2) {
            this.s = xzk.n(azkVar, context, this.g);
            this.r = true;
        }
        d0lVar.r(this.s);
        rl1Var2.setInputMethodMode(2);
        Rect rect = this.b;
        d0lVar.x = rect != null ? new Rect(rect) : null;
        d0lVar.a();
        ut9 ut9Var = d0lVar.d;
        ut9Var.setOnKeyListener(this);
        if (this.u) {
            dzk dzkVar = this.d;
            if (dzkVar.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) ut9Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(dzkVar.m);
                }
                frameLayout.setEnabled(false);
                ut9Var.addHeaderView(frameLayout, null, false);
            }
        }
        d0lVar.n(azkVar);
        d0lVar.a();
    }

    @Override // defpackage.caw
    public final boolean b() {
        return !this.q && this.i.z.isShowing();
    }

    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        boolean z;
        if (sgxVar.hasVisibleItems()) {
            zzk zzkVar = new zzk(this.c, sgxVar, this.n, this.f, this.h, 0);
            e0l e0lVar = this.o;
            zzkVar.h = e0lVar;
            xzk xzkVar = zzkVar.i;
            if (xzkVar != null) {
                xzkVar.g(e0lVar);
            }
            int size = sgxVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = sgxVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            zzkVar.e(z);
            zzkVar.j = this.l;
            this.l = null;
            this.d.c(false);
            d0l d0lVar = this.i;
            int width = d0lVar.g;
            int iM = d0lVar.m();
            if ((Gravity.getAbsoluteGravity(this.t, this.m.getLayoutDirection()) & 7) == 5) {
                width += this.m.getWidth();
            }
            if (!zzkVar.c()) {
                if (zzkVar.e != null) {
                    zzkVar.g(width, iM, true, true);
                }
            }
            e0l e0lVar2 = this.o;
            if (e0lVar2 != null) {
                e0lVar2.l(sgxVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.caw
    public final void dismiss() {
        if (b()) {
            this.i.dismiss();
        }
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
        if (dzkVar != this.d) {
            return;
        }
        dismiss();
        e0l e0lVar = this.o;
        if (e0lVar != null) {
            e0lVar.f(dzkVar, z);
        }
    }

    @Override // defpackage.f0l
    public final void g(e0l e0lVar) {
        this.o = e0lVar;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        return null;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        this.r = false;
        azk azkVar = this.e;
        if (azkVar != null) {
            azkVar.notifyDataSetChanged();
        }
    }

    @Override // defpackage.f0l
    public final boolean j() {
        return false;
    }

    @Override // defpackage.caw
    public final ut9 o() {
        return this.i.d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.q = true;
        this.d.c(true);
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            this.p.removeGlobalOnLayoutListener(this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        PopupWindow.OnDismissListener onDismissListener = this.l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.xzk
    public final void p(View view) {
        this.m = view;
    }

    @Override // defpackage.xzk
    public final void q(boolean z) {
        this.e.d = z;
    }

    @Override // defpackage.xzk
    public final void r(int i) {
        this.t = i;
    }

    @Override // defpackage.xzk
    public final void s(int i) {
        this.i.g = i;
    }

    @Override // defpackage.xzk
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.l = onDismissListener;
    }

    @Override // defpackage.xzk
    public final void u(boolean z) {
        this.u = z;
    }

    @Override // defpackage.xzk
    public final void v(int i) {
        this.i.i(i);
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
    }
}
