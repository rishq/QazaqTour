package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ybi {
    public final uhl A;
    public final uhl B;
    public final uhl C;
    public final uhl D;
    public final uhl E;
    public final uhl F;
    public final uhl G;
    public final uhl H;
    public final uhl I;
    public final uhl J;
    public final uhl K;
    public final uhl L;
    public final uhl M;
    public final uhl N;
    public final uhl O;
    public final uhl P;
    public final uhl Q;
    public final uhl R;
    public final uhl S;
    public final uhl T;
    public final uhl U;
    public final uhl V;
    public final uhl W;
    public final uhl X;
    public final uhl Y;
    public final uhl Z;
    public final uhl a;
    public final uhl a0;
    public final uhl b;
    public final uhl b0;
    public final uhl c;
    public final uhl c0;
    public final uhl d;
    public final uhl d0;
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

    public ybi() {
        t9i t9iVar = t9i.b;
        rl9 rl9Var = rl9.b;
        w9i w9iVar = w9i.b;
        wbi wbiVar = wbi.b;
        oci ociVar = oci.b;
        op00 op00Var = op00.b;
        s05 s05Var = s05.b;
        jdx jdxVar = jdx.b;
        ml9 ml9Var = ml9.b;
        peg pegVar = peg.c;
        mci mciVar = mci.b;
        pl9 pl9Var = pl9.b;
        ip20 ip20Var = ip20.b;
        ujj ujjVar = ujj.b;
        lyc lycVar = lyc.b;
        vsh vshVar = new vsh();
        vlf vlfVar = vlf.t;
        this.a = b.d(vshVar, vlfVar);
        this.b = b.d(t9iVar, vlfVar);
        this.c = b.d(rl9Var, vlfVar);
        this.d = b.d(w9iVar, vlfVar);
        this.e = b.d(wbiVar, vlfVar);
        this.f = b.d(rl9Var, vlfVar);
        this.g = b.d(rl9Var, vlfVar);
        this.h = b.d(rl9Var, vlfVar);
        this.i = b.d(ociVar, vlfVar);
        this.j = b.d(rl9Var, vlfVar);
        this.k = b.d(rl9Var, vlfVar);
        this.l = b.d(op00Var, vlfVar);
        this.m = b.d(s05Var, vlfVar);
        this.n = b.d(jdxVar, vlfVar);
        this.o = b.d(op00Var, vlfVar);
        this.p = b.d(rl9Var, vlfVar);
        this.q = b.d(op00Var, vlfVar);
        this.r = b.d(s05Var, vlfVar);
        this.s = b.d(jdxVar, vlfVar);
        this.t = b.d(op00Var, vlfVar);
        this.u = b.d(rl9Var, vlfVar);
        this.v = b.d(op00Var, vlfVar);
        this.w = b.d(rl9Var, vlfVar);
        this.x = b.d(op00Var, vlfVar);
        this.y = b.d(ml9Var, vlfVar);
        this.z = b.d(rl9Var, vlfVar);
        this.A = b.d(op00Var, vlfVar);
        this.B = b.d(rl9Var, vlfVar);
        this.C = b.d(op00Var, vlfVar);
        this.D = b.d(rl9Var, vlfVar);
        this.E = b.d(op00Var, vlfVar);
        this.F = b.d(s05Var, vlfVar);
        this.G = b.d(jdxVar, vlfVar);
        this.H = b.d(rl9Var, vlfVar);
        this.I = b.d(op00Var, vlfVar);
        this.J = b.d(rl9Var, vlfVar);
        this.K = b.d(op00Var, vlfVar);
        this.L = b.d(rl9Var, vlfVar);
        this.M = b.d(op00Var, vlfVar);
        this.N = b.d(pegVar, vlfVar);
        this.O = b.d(rl9Var, vlfVar);
        this.P = b.d(ml9Var, vlfVar);
        this.Q = b.d(op00Var, vlfVar);
        this.R = b.d(mciVar, vlfVar);
        this.S = b.d(s05Var, vlfVar);
        this.T = b.d(jdxVar, vlfVar);
        this.U = b.d(op00Var, vlfVar);
        this.V = b.d(pl9Var, vlfVar);
        this.W = b.d(ml9Var, vlfVar);
        this.X = b.d(rl9Var, vlfVar);
        this.Y = b.d(op00Var, vlfVar);
        this.Z = b.d(ip20Var, vlfVar);
        this.a0 = b.d(ujjVar, vlfVar);
        this.b0 = b.d(ujjVar, vlfVar);
        this.c0 = b.d(jdxVar, vlfVar);
        this.d0 = b.d(lycVar, vlfVar);
    }

    public final void a(nth nthVar, rk5 rk5Var, int i) {
        int i2;
        nthVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1425444383);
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
            s7j.a(mthVar, this.b, "line-cap", wceVar, 384);
            s7j.a(mthVar, this.c, "line-cross-slope", wceVar, 384);
            s7j.a(mthVar, this.d, "line-elevation-reference", wceVar, 384);
            s7j.a(mthVar, this.e, "line-join", wceVar, 384);
            s7j.a(mthVar, this.f, "line-miter-limit", wceVar, 384);
            s7j.a(mthVar, this.g, "line-round-limit", wceVar, 384);
            s7j.a(mthVar, this.h, "line-sort-key", wceVar, 384);
            s7j.a(mthVar, this.i, "line-width-unit", wceVar, 384);
            s7j.a(mthVar, this.j, "line-z-offset", wceVar, 384);
            s7j.a(mthVar, this.k, "line-blur", wceVar, 384);
            s7j.a(mthVar, this.l, "line-blur-transition", wceVar, 384);
            s7j.a(mthVar, this.m, "line-border-color", wceVar, 384);
            s7j.a(mthVar, this.n, "line-border-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.o, "line-border-color-transition", wceVar, 384);
            s7j.a(mthVar, this.p, "line-border-width", wceVar, 384);
            s7j.a(mthVar, this.q, "line-border-width-transition", wceVar, 384);
            s7j.a(mthVar, this.r, "line-color", wceVar, 384);
            s7j.a(mthVar, this.s, "line-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.t, "line-color-transition", wceVar, 384);
            s7j.a(mthVar, this.u, "line-cutout-fade-width", wceVar, 384);
            s7j.a(mthVar, this.v, "line-cutout-fade-width-transition", wceVar, 384);
            s7j.a(mthVar, this.w, "line-cutout-opacity", wceVar, 384);
            s7j.a(mthVar, this.x, "line-cutout-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.y, "line-dasharray", wceVar, 384);
            s7j.a(mthVar, this.z, "line-depth-occlusion-factor", wceVar, 384);
            s7j.a(mthVar, this.A, "line-depth-occlusion-factor-transition", wceVar, 384);
            s7j.a(mthVar, this.B, "line-emissive-strength", wceVar, 384);
            s7j.a(mthVar, this.C, "line-emissive-strength-transition", wceVar, 384);
            s7j.a(mthVar, this.D, "line-gap-width", wceVar, 384);
            s7j.a(mthVar, this.E, "line-gap-width-transition", wceVar, 384);
            s7j.a(mthVar, this.F, "line-gradient", wceVar, 384);
            s7j.a(mthVar, this.G, "line-gradient-use-theme", wceVar, 384);
            s7j.a(mthVar, this.H, "line-occlusion-opacity", wceVar, 384);
            s7j.a(mthVar, this.I, "line-occlusion-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.J, "line-offset", wceVar, 384);
            s7j.a(mthVar, this.K, "line-offset-transition", wceVar, 384);
            s7j.a(mthVar, this.L, "line-opacity", wceVar, 384);
            s7j.a(mthVar, this.M, "line-opacity-transition", wceVar, 384);
            s7j.b(nthVar, this.N, "line-pattern", wceVar, (i2 & 14) | 384);
            s7j.a(mthVar, this.O, "line-pattern-cross-fade", wceVar, 384);
            s7j.a(mthVar, this.P, "line-translate", wceVar, 384);
            s7j.a(mthVar, this.Q, "line-translate-transition", wceVar, 384);
            s7j.a(mthVar, this.R, "line-translate-anchor", wceVar, 384);
            s7j.a(mthVar, this.S, "line-trim-color", wceVar, 384);
            s7j.a(mthVar, this.T, "line-trim-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.U, "line-trim-color-transition", wceVar, 384);
            s7j.a(mthVar, this.V, "line-trim-fade-range", wceVar, 384);
            s7j.a(mthVar, this.W, "line-trim-offset", wceVar, 384);
            s7j.a(mthVar, this.X, "line-width", wceVar, 384);
            s7j.a(mthVar, this.Y, "line-width-transition", wceVar, 384);
            s7j.a(mthVar, this.Z, "visibility", wceVar, 384);
            s7j.a(mthVar, this.a0, "minzoom", wceVar, 384);
            s7j.a(mthVar, this.b0, "maxzoom", wceVar, 384);
            s7j.a(mthVar, this.c0, "source-layer", wceVar, 384);
            s7j.a(mthVar, this.d0, "filter", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lm4(this, nthVar, i, (byte) 3);
    }

    public final void b(t9i t9iVar) {
        t9iVar.getClass();
        ((nqw) this.b).setValue(t9iVar);
    }

    public final void c(wbi wbiVar) {
        wbiVar.getClass();
        ((nqw) this.e).setValue(wbiVar);
    }
}
