package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z0z extends xb {
    public final e1z a;
    public final Window.Callback b;
    public final y0z c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final v31 h = new v31(this, (byte) 10);

    public z0z(Toolbar toolbar, CharSequence charSequence, dl1 dl1Var) {
        y0z y0zVar = new y0z(this);
        e1z e1zVar = new e1z(toolbar, false);
        this.a = e1zVar;
        dl1Var.getClass();
        this.b = dl1Var;
        e1zVar.k = dl1Var;
        toolbar.setOnMenuItemClickListener(y0zVar);
        if (!e1zVar.g) {
            e1zVar.h = charSequence;
            if ((e1zVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (e1zVar.g) {
                    tj20.p(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.c = new y0z(this);
    }

    @Override // defpackage.xb
    public final void A(CharSequence charSequence) {
        e1z e1zVar = this.a;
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

    public final Menu C() {
        boolean z = this.e;
        e1z e1zVar = this.a;
        if (!z) {
            uf3 uf3Var = new uf3(this);
            y0z y0zVar = new y0z(this);
            Toolbar toolbar = e1zVar.a;
            toolbar.O = uf3Var;
            toolbar.P = y0zVar;
            ActionMenuView actionMenuView = toolbar.b;
            if (actionMenuView != null) {
                actionMenuView.v = uf3Var;
                actionMenuView.w = y0zVar;
            }
            this.e = true;
        }
        return e1zVar.a.getMenu();
    }

    public final void D(int i, int i2) {
        e1z e1zVar = this.a;
        e1zVar.a((i & i2) | ((~i2) & e1zVar.b));
    }

    @Override // defpackage.xb
    public final boolean a() {
        a aVar;
        ActionMenuView actionMenuView = this.a.a.b;
        return (actionMenuView == null || (aVar = actionMenuView.u) == null || !aVar.b()) ? false : true;
    }

    @Override // defpackage.xb
    public final boolean b() {
        ozk ozkVar;
        v0z v0zVar = this.a.a.N;
        if (v0zVar == null || (ozkVar = v0zVar.c) == null) {
            return false;
        }
        if (v0zVar == null) {
            ozkVar = null;
        }
        if (ozkVar == null) {
            return true;
        }
        ozkVar.collapseActionView();
        return true;
    }

    @Override // defpackage.xb
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList = this.g;
        if (arrayList.size() <= 0) {
            return;
        }
        fbu.u(arrayList.get(0));
        throw null;
    }

    @Override // defpackage.xb
    public final int d() {
        return this.a.b;
    }

    @Override // defpackage.xb
    public final Context e() {
        return this.a.a.getContext();
    }

    @Override // defpackage.xb
    public final CharSequence f() {
        return this.a.a.getTitle();
    }

    @Override // defpackage.xb
    public final void g() {
        this.a.a.setVisibility(8);
    }

    @Override // defpackage.xb
    public final boolean h() {
        e1z e1zVar = this.a;
        Toolbar toolbar = e1zVar.a;
        v31 v31Var = this.h;
        toolbar.removeCallbacks(v31Var);
        Toolbar toolbar2 = e1zVar.a;
        WeakHashMap weakHashMap = tj20.a;
        toolbar2.postOnAnimation(v31Var);
        return true;
    }

    @Override // defpackage.xb
    public final boolean i() {
        return this.a.a.getVisibility() == 0;
    }

    @Override // defpackage.xb
    public final void k() {
        this.a.a.removeCallbacks(this.h);
    }

    @Override // defpackage.xb
    public final boolean l(int i, KeyEvent keyEvent) {
        Menu menuC = C();
        if (menuC == null) {
            return false;
        }
        menuC.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuC.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.xb
    public final boolean m(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            n();
        }
        return true;
    }

    @Override // defpackage.xb
    public final boolean n() {
        return this.a.a.u();
    }

    @Override // defpackage.xb
    public final void o(ColorDrawable colorDrawable) {
        this.a.a.setBackground(colorDrawable);
    }

    @Override // defpackage.xb
    public final void q(boolean z) {
        D(z ? 4 : 0, 4);
    }

    @Override // defpackage.xb
    public final void r(boolean z) {
        D(z ? 2 : 0, 2);
    }

    @Override // defpackage.xb
    public final void s(boolean z) {
        D(z ? 8 : 0, 8);
    }

    @Override // defpackage.xb
    public final void t(int i) {
        e1z e1zVar = this.a;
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
        e1z e1zVar = this.a;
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
    public final void w() {
        e1z e1zVar = this.a;
        e1zVar.e = null;
        e1zVar.c();
    }

    @Override // defpackage.xb
    public final void y(int i) {
        e1z e1zVar = this.a;
        CharSequence text = i != 0 ? e1zVar.a.getContext().getText(i) : null;
        e1zVar.g = true;
        Toolbar toolbar = e1zVar.a;
        e1zVar.h = text;
        if ((e1zVar.b & 8) != 0) {
            toolbar.setTitle(text);
            if (e1zVar.g) {
                tj20.p(toolbar.getRootView(), text);
            }
        }
    }

    @Override // defpackage.xb
    public final void z(CharSequence charSequence) {
        e1z e1zVar = this.a;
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
}
