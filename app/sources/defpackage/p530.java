package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.b;
import com.alltrails.alltrails.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p530 {
    public static final WeakHashMap x = new WeakHashMap();
    public final ab1 a;
    public final ab1 b;
    public final ab1 c;
    public final ab1 d;
    public final ab1 e;
    public final ab1 f;
    public final ab1 g;
    public final ab1 h;
    public final ab1 i;
    public final fc20 j;
    public final uhl k;
    public final hb10 l;
    public final hb10 m;
    public final fc20 n;
    public final fc20 o;
    public final fc20 p;
    public final fc20 q;
    public final fc20 r;
    public final fc20 s;
    public final fc20 t;
    public final boolean u;
    public int v;
    public final dog w;

    public p530(View view) {
        ab1 ab1Var = new ab1(4, "captionBar");
        this.a = ab1Var;
        ab1 ab1Var2 = new ab1(128, "displayCutout");
        this.b = ab1Var2;
        ab1 ab1Var3 = new ab1(8, "ime");
        this.c = ab1Var3;
        ab1 ab1Var4 = new ab1(32, "mandatorySystemGestures");
        this.d = ab1Var4;
        ab1 ab1Var5 = new ab1(2, "navigationBars");
        this.e = ab1Var5;
        ab1 ab1Var6 = new ab1(1, "statusBars");
        this.f = ab1Var6;
        ab1 ab1Var7 = new ab1(519, "systemBars");
        this.g = ab1Var7;
        ab1 ab1Var8 = new ab1(16, "systemGestures");
        this.h = ab1Var8;
        ab1 ab1Var9 = new ab1(64, "tappableElement");
        this.i = ab1Var9;
        fc20 fc20Var = new fc20(new hog(0, 0, 0, 0), "waterfall");
        this.j = fc20Var;
        this.k = b.d(null, vlf.t);
        hb10 hb10Var = new hb10(new hb10(ab1Var7, ab1Var3), ab1Var2);
        this.l = hb10Var;
        hb10 hb10Var2 = new hb10(new hb10(new hb10(ab1Var9, ab1Var4), ab1Var8), fc20Var);
        this.m = hb10Var2;
        new hb10(hb10Var, hb10Var2);
        this.n = wsy.g(4, "captionBarIgnoringVisibility");
        this.o = wsy.g(2, "navigationBarsIgnoringVisibility");
        this.p = wsy.g(1, "statusBarsIgnoringVisibility");
        this.q = wsy.g(519, "systemBarsIgnoringVisibility");
        this.r = wsy.g(64, "tappableElementIgnoringVisibility");
        this.s = new fc20(new hog(0, 0, 0, 0), "imeAnimationTarget");
        this.t = new fc20(new hog(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.u = bool != null ? bool.booleanValue() : false;
        this.w = new dog(this);
        WeakHashMap weakHashMap = tj20.a;
        i530 i530VarA = mj20.a(view);
        if (i530VarA != null) {
            f530 f530Var = i530VarA.a;
            ab1Var.f(f530Var.u(4));
            ab1Var2.f(f530Var.u(128));
            ab1Var3.f(f530Var.u(8));
            ab1Var4.f(f530Var.u(32));
            ab1Var5.f(f530Var.u(2));
            ab1Var6.f(f530Var.u(1));
            ab1Var7.f(f530Var.u(519));
            ab1Var8.f(f530Var.u(16));
            ab1Var9.f(f530Var.u(64));
        }
    }

    public static void b(p530 p530Var, i530 i530Var) {
        boolean z = false;
        p530Var.a.g(i530Var, 0);
        p530Var.c.g(i530Var, 0);
        p530Var.b.g(i530Var, 0);
        p530Var.e.g(i530Var, 0);
        p530Var.f.g(i530Var, 0);
        p530Var.g.g(i530Var, 0);
        p530Var.h.g(i530Var, 0);
        p530Var.i.g(i530Var, 0);
        p530Var.d.g(i530Var, 0);
        p530Var.n.f(bty.c(i530Var.a.j(4)));
        p530Var.o.f(bty.c(i530Var.a.j(2)));
        p530Var.p.f(bty.c(i530Var.a.j(1)));
        p530Var.q.f(bty.c(i530Var.a.j(519)));
        p530Var.r.f(bty.c(i530Var.a.j(64)));
        ui9 ui9VarH = i530Var.a.h();
        p530Var.j.f(bty.c(ui9VarH != null ? ui9VarH.a() : zng.e));
        v71 v71Var = null;
        if (ui9VarH != null) {
            Path pathH = Build.VERSION.SDK_INT >= 31 ? t41.h(ui9VarH.a) : null;
            if (pathH != null) {
                v71Var = new v71(pathH);
            }
        }
        ((nqw) p530Var.k).setValue(v71Var);
        synchronized (cqw.c) {
            ohl ohlVar = cqw.j.h;
            if (ohlVar != null && ohlVar.h()) {
                z = true;
            }
        }
        if (z) {
            cqw.c();
        }
    }

    public final void a(View view) {
        if (this.v == 0) {
            WeakHashMap weakHashMap = tj20.a;
            dog dogVar = this.w;
            lj20.c(view, dogVar);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(dogVar);
            o430.a(view, dogVar);
        }
        this.v++;
    }
}
