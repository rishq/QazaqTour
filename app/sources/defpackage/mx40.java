package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mx40 implements s540, l150, y070, g150 {
    public final ix40 b;
    public final jx40 c;
    public final li40 e;
    public final Executor f;
    public final vl8 g;
    public final HashSet d = new HashSet();
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final lx40 i = new lx40();
    public boolean j = false;
    public WeakReference k = new WeakReference(this);

    public mx40(ji40 ji40Var, jx40 jx40Var, Executor executor, ix40 ix40Var, vl8 vl8Var) {
        this.b = ix40Var;
        Charset charset = ei40.a;
        ji40Var.a();
        this.e = new li40(ji40Var.b, (byte) 0);
        this.c = jx40Var;
        this.f = executor;
        this.g = vl8Var;
    }

    @Override // defpackage.l150
    public final synchronized void C(Context context) {
        this.i.b = false;
        a();
    }

    @Override // defpackage.y070
    public final synchronized void C2() {
        this.i.b = true;
        a();
    }

    @Override // defpackage.s540
    public final synchronized void H(r540 r540Var) {
        lx40 lx40Var = this.i;
        lx40Var.a = r540Var.j;
        lx40Var.e = r540Var;
        a();
    }

    @Override // defpackage.g150
    public final synchronized void L() {
        byte b = 1;
        if (this.h.compareAndSet(false, true)) {
            ix40 ix40Var = this.b;
            ji40 ji40Var = ix40Var.b;
            hx40 hx40Var = ix40Var.e;
            ji40Var.a();
            lpi lpiVar = ji40Var.b;
            df40 df40Var = new df40("/updateActiveView", hx40Var, b);
            pp40 pp40Var = qp40.g;
            ji40Var.b = ha50.h(lpiVar, df40Var, pp40Var);
            hx40 hx40Var2 = ix40Var.f;
            ji40Var.a();
            ji40Var.b = ha50.h(ji40Var.b, new df40("/untrackActiveViewUnit", hx40Var2, b), pp40Var);
            ix40Var.d = this;
            a();
        }
    }

    @Override // defpackage.y070
    public final synchronized void U2() {
        this.i.b = false;
        a();
    }

    public final synchronized void a() {
        try {
            if (this.k.get() == null) {
                synchronized (this) {
                    b();
                    this.j = true;
                }
                return;
            }
            if (this.j || !this.h.get()) {
                return;
            }
            try {
                lx40 lx40Var = this.i;
                this.g.getClass();
                lx40Var.c = SystemClock.elapsedRealtime();
                JSONObject jSONObjectC = this.c.c(this.i);
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    this.f.execute(new a6e((gt40) it.next(), jSONObjectC, (byte) 28));
                }
                li40 li40Var = this.e;
                li40Var.getClass();
                jg40 jg40Var = new jg40(li40Var, jSONObjectC);
                lpi lpiVar = li40Var.b;
                pp40 pp40Var = qp40.g;
                y460 y460VarH = ha50.h(lpiVar, jg40Var, pp40Var);
                y460VarH.k(new d660(y460VarH, new x860((byte) 3, "ActiveViewListener.callActiveViewJs", false), (byte) 0), pp40Var);
                return;
            } catch (Exception e) {
                zvz.O("Failed to call ActiveViewJS", e);
                return;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    public final void b() {
        Iterator it = this.d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = "/untrackActiveViewUnit";
            String str2 = "/updateActiveView";
            ix40 ix40Var = this.b;
            if (!zHasNext) {
                ji40 ji40Var = ix40Var.b;
                hx40 hx40Var = ix40Var.e;
                lpi lpiVar = ji40Var.b;
                byte b = 1;
                et30 et30Var = new et30(str2, hx40Var, b);
                pp40 pp40Var = qp40.g;
                z460 z460VarG = ha50.g(lpiVar, et30Var, pp40Var);
                ji40Var.b = z460VarG;
                ji40Var.b = ha50.g(z460VarG, new et30(str, ix40Var.f, b), pp40Var);
                return;
            }
            gt40 gt40Var = (gt40) it.next();
            gt40Var.I("/updateActiveView", ix40Var.e);
            gt40Var.I("/untrackActiveViewUnit", ix40Var.f);
        }
    }

    @Override // defpackage.l150
    public final synchronized void s(Context context) {
        this.i.d = "u";
        a();
        b();
        this.j = true;
    }

    @Override // defpackage.l150
    public final synchronized void t(Context context) {
        this.i.b = true;
        a();
    }

    @Override // defpackage.y070
    public final void g0() {
    }

    @Override // defpackage.y070
    public final void i1() {
    }

    @Override // defpackage.y070
    public final void l0() {
    }

    @Override // defpackage.y070
    public final void E1(int i) {
    }
}
