package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rua implements qua {
    public final obr a;
    public final qwl b;
    public final fxm c;
    public final zsv d;
    public final zrv e;
    public final ufy f;
    public final h620 g;
    public final v2y h;

    public rua(zkg zkgVar, xs5 xs5Var, a9o a9oVar, n640 n640Var, ka30 ka30Var, Context context, ilg ilgVar) {
        zkgVar.getClass();
        xs5Var.getClass();
        a9oVar.getClass();
        n640Var.getClass();
        ka30Var.getClass();
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        byte b = 1;
        boolean z = false;
        boolean z2 = i >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-process-state-service-init");
        }
        try {
            Context context2 = (Context) n640Var.c;
            context2.getClass();
            z8i z8iVarB = keh.B(xs5Var, (Application) context2, context);
            obr obrVar = new obr(((blg) zkgVar).a, z8iVarB);
            z8iVarB.a(obrVar);
            if (z2) {
                Trace.endSection();
            }
            this.a = obrVar;
            a0t a0tVar = a0t.l;
            qwl qwlVar = new qwl();
            qwlVar.b = a0tVar;
            this.b = qwlVar;
            v2y v2yVarB = myh.b(new ym6(n640Var, (byte) 3));
            boolean z3 = i >= 29 && Trace.isEnabled();
            if (z3) {
                Trace.beginSection("emb-network-connectivity-service-init");
            }
            try {
                vy2 vy2VarA = ka30Var.a(da30.f);
                bp2 bp2Var = ((zs5) xs5Var).j;
                xp30 xp30Var = bp2Var.a;
                mys mysVar = bp2Var.b;
                Boolean boolB = xp30Var.B(mysVar != null ? mysVar.v : null);
                fxm qwmVar = boolB != null ? boolB.booleanValue() : false ? new qwm(vy2VarA, ((blg) zkgVar).a, v2yVarB) : new k7a((Context) n640Var.c, vy2VarA, ((blg) zkgVar).a, v2yVarB);
                if (z3) {
                    Trace.endSection();
                }
                this.c = qwmVar;
                blg blgVar = (blg) zkgVar;
                zsv zsvVar = new zsv(myh.b(new ym6(n640Var, (byte) 4)), blgVar.a);
                this.d = zsvVar;
                this.e = new zrv(ilgVar, zsvVar);
                d9o d9oVar = (d9o) a9oVar;
                ufy ufyVar = new ufy(blgVar.b, d9oVar.r, new yv8(a9oVar, (byte) 1), d9oVar.q);
                this.f = ufyVar;
                if (i >= 29 && Trace.isEnabled()) {
                    z = true;
                }
                if (z) {
                    Trace.beginSection("emb-session-properties-init");
                }
                try {
                    h620 h620Var = new h620(myh.b(new ym6(n640Var, (byte) 5)), xs5Var, ufyVar, ((blg) zkgVar).f);
                    if (z) {
                        Trace.endSection();
                    }
                    this.g = h620Var;
                    this.h = myh.b(new zm6(n640Var, zkgVar, b));
                } catch (Throwable th) {
                    if (z) {
                        Trace.endSection();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (z3) {
                    Trace.endSection();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (z2) {
                Trace.endSection();
            }
            throw th3;
        }
    }

    public static final j8a b(n640 n640Var, zkg zkgVar) {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-user-service-init");
        }
        try {
            return new j8a(n640Var.y(), ((blg) zkgVar).b, ((blg) zkgVar).a);
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final x520 a() {
        return (x520) this.h.getValue();
    }
}
