package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class blv extends bl20 {
    public final wde c;
    public final zt9 d;
    public final yde e;
    public final x66 f;
    public final xcj g;
    public final yif h;
    public final pyx i;
    public final ofy j;
    public final cl20 k;
    public final eh4 l;
    public final e6x m;
    public final e6x n;
    public final e6x o;

    public blv(wde wdeVar, zt9 zt9Var, yde ydeVar, x66 x66Var, xcj xcjVar, yif yifVar, pyx pyxVar, ofy ofyVar) {
        wdeVar.getClass();
        ydeVar.getClass();
        yifVar.getClass();
        ofyVar.getClass();
        this.c = wdeVar;
        this.d = zt9Var;
        this.e = ydeVar;
        this.f = x66Var;
        this.g = xcjVar;
        this.h = yifVar;
        this.i = pyxVar;
        this.j = ofyVar;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.k = new cl20(this, sm3VarI);
        this.l = j740.S(sm3VarI);
        e6x e6xVarO = al6.O(clv.b);
        this.m = e6xVarO;
        this.n = e6xVarO;
        this.o = al6.O(null);
    }

    public static void C6(blv blvVar, String str, Throwable th, int i) {
        sh0 sh0Var;
        Object value;
        jk4 jk4Var = (i & 1) != 0 ? qkv.b : tkv.b;
        if ((i & 4) != 0) {
            th = null;
        }
        blvVar.getClass();
        tfj.k(blvVar.j.a(), "SendToGarminViewModel", "Send to Garmin failed: ".concat(str), th, null, null, 24);
        xcj xcjVar = blvVar.g;
        iy5 iy5Var = iy5.Garmin;
        xcjVar.getClass();
        iy5Var.getClass();
        hz0 hz0Var = xcjVar.a;
        int i2 = xjv.a[iy5Var.ordinal()];
        if (i2 == 1) {
            sh0Var = sh0.SendRouteToGarmin;
        } else {
            if (i2 != 2) {
                k530.a();
                return;
            }
            sh0Var = sh0.SendRouteToCoros;
        }
        hz0Var.b(new ata(sh0Var));
        e6x e6xVar = blvVar.m;
        do {
            value = e6xVar.getValue();
            ((clv) value).getClass();
        } while (!e6xVar.k(value, new clv(jk4Var)));
    }

    public final void B6(r30 r30Var, v30 v30Var) {
        iy5 iy5Var = iy5.Garmin;
        Continuation continuation = null;
        Long lValueOf = v30Var != null ? Long.valueOf(v30Var.a) : null;
        xcj xcjVar = this.g;
        xcjVar.getClass();
        iy5Var.getClass();
        xcjVar.a.b(new nqy(u8o.P(iy5Var), lValueOf));
        ln1.f0(a930.G(this), null, null, new k3v(this, r30Var, v30Var, continuation, (byte) 8), 3);
    }

    public final void D6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            ((clv) value).getClass();
        } while (!e6xVar.k(value, new clv(rkv.b)));
        ln1.f0(a930.G(this), null, null, new egt(this, null, (byte) 15), 3);
    }
}
