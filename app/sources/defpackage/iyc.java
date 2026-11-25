package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iyc {
    public final uhl A;
    public final uhl B;
    public final uhl C;
    public final uhl D;
    public final uhl E;
    public final uhl F;
    public final uhl G;
    public final uhl a;
    public final uhl b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public final uhl f;
    public final uhl g;
    public final uhl h;
    public final uhl i;
    public final uhl j;
    public final uhl k;
    public final uhl l;
    public final uhl m;
    public final uhl n;
    public final uhl o;
    public final uhl p;
    public final uhl q;
    public final uhl r;
    public final uhl s;
    public final uhl t;
    public final uhl u;
    public final uhl v;
    public final uhl w;
    public final uhl x;
    public final uhl y;
    public final uhl z;

    public iyc() {
        lg3 lg3Var = lg3.b;
        fyc fycVar = fyc.b;
        rl9 rl9Var = rl9.b;
        s05 s05Var = s05.b;
        jdx jdxVar = jdx.b;
        op00 op00Var = op00.b;
        peg pegVar = peg.c;
        ml9 ml9Var = ml9.b;
        kyc kycVar = kyc.b;
        ip20 ip20Var = ip20.b;
        ujj ujjVar = ujj.b;
        lyc lycVar = lyc.b;
        vsh vshVar = new vsh();
        vlf vlfVar = vlf.t;
        this.a = b.d(vshVar, vlfVar);
        this.b = b.d(lg3Var, vlfVar);
        this.c = b.d(fycVar, vlfVar);
        this.d = b.d(rl9Var, vlfVar);
        this.e = b.d(lg3Var, vlfVar);
        this.f = b.d(s05Var, vlfVar);
        this.g = b.d(jdxVar, vlfVar);
        this.h = b.d(op00Var, vlfVar);
        this.i = b.d(s05Var, vlfVar);
        this.j = b.d(jdxVar, vlfVar);
        this.k = b.d(op00Var, vlfVar);
        this.l = b.d(rl9Var, vlfVar);
        this.m = b.d(op00Var, vlfVar);
        this.n = b.d(rl9Var, vlfVar);
        this.o = b.d(op00Var, vlfVar);
        this.p = b.d(s05Var, vlfVar);
        this.q = b.d(jdxVar, vlfVar);
        this.r = b.d(op00Var, vlfVar);
        this.s = b.d(pegVar, vlfVar);
        this.t = b.d(rl9Var, vlfVar);
        this.u = b.d(ml9Var, vlfVar);
        this.v = b.d(op00Var, vlfVar);
        this.w = b.d(kycVar, vlfVar);
        this.x = b.d(s05Var, vlfVar);
        this.y = b.d(jdxVar, vlfVar);
        this.z = b.d(op00Var, vlfVar);
        this.A = b.d(rl9Var, vlfVar);
        this.B = b.d(op00Var, vlfVar);
        this.C = b.d(ip20Var, vlfVar);
        this.D = b.d(ujjVar, vlfVar);
        this.E = b.d(ujjVar, vlfVar);
        this.F = b.d(jdxVar, vlfVar);
        this.G = b.d(lycVar, vlfVar);
    }

    public final void a(nth nthVar, rk5 rk5Var, int i) {
        int i2;
        nthVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-298559999);
        if ((i & 14) == 0) {
            i2 = (wceVar.h(nthVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            mth mthVar = nthVar.n;
            s7j.a(mthVar, this.b, "fill-construct-bridge-guard-rail", wceVar, 384);
            s7j.a(mthVar, this.c, "fill-elevation-reference", wceVar, 384);
            s7j.a(mthVar, this.d, "fill-sort-key", wceVar, 384);
            s7j.a(mthVar, this.e, "fill-antialias", wceVar, 384);
            s7j.a(mthVar, this.f, "fill-bridge-guard-rail-color", wceVar, 384);
            s7j.a(mthVar, this.g, "fill-bridge-guard-rail-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.h, "fill-bridge-guard-rail-color-transition", wceVar, 384);
            s7j.a(mthVar, this.i, "fill-color", wceVar, 384);
            s7j.a(mthVar, this.j, "fill-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.k, "fill-color-transition", wceVar, 384);
            s7j.a(mthVar, this.l, "fill-emissive-strength", wceVar, 384);
            s7j.a(mthVar, this.m, "fill-emissive-strength-transition", wceVar, 384);
            s7j.a(mthVar, this.n, "fill-opacity", wceVar, 384);
            s7j.a(mthVar, this.o, "fill-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.p, "fill-outline-color", wceVar, 384);
            s7j.a(mthVar, this.q, "fill-outline-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.r, "fill-outline-color-transition", wceVar, 384);
            s7j.b(nthVar, this.s, "fill-pattern", wceVar, (i2 & 14) | 384);
            s7j.a(mthVar, this.t, "fill-pattern-cross-fade", wceVar, 384);
            s7j.a(mthVar, this.u, "fill-translate", wceVar, 384);
            s7j.a(mthVar, this.v, "fill-translate-transition", wceVar, 384);
            s7j.a(mthVar, this.w, "fill-translate-anchor", wceVar, 384);
            s7j.a(mthVar, this.x, "fill-tunnel-structure-color", wceVar, 384);
            s7j.a(mthVar, this.y, "fill-tunnel-structure-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.z, "fill-tunnel-structure-color-transition", wceVar, 384);
            s7j.a(mthVar, this.A, "fill-z-offset", wceVar, 384);
            s7j.a(mthVar, this.B, "fill-z-offset-transition", wceVar, 384);
            s7j.a(mthVar, this.C, "visibility", wceVar, 384);
            s7j.a(mthVar, this.D, "minzoom", wceVar, 384);
            s7j.a(mthVar, this.E, "maxzoom", wceVar, 384);
            s7j.a(mthVar, this.F, "source-layer", wceVar, 384);
            s7j.a(mthVar, this.G, "filter", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lm4(this, nthVar, i, (byte) 2);
    }
}
