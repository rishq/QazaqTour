package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mm4 {
    public final uhl A;
    public final uhl B;
    public final uhl C;
    public final uhl D;
    public final uhl E;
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

    public mm4() {
        em4 em4Var = em4.b;
        rl9 rl9Var = rl9.b;
        op00 op00Var = op00.b;
        s05 s05Var = s05.b;
        jdx jdxVar = jdx.b;
        nm4 nm4Var = nm4.b;
        om4 om4Var = om4.b;
        ml9 ml9Var = ml9.b;
        rm4 rm4Var = rm4.b;
        ip20 ip20Var = ip20.b;
        ujj ujjVar = ujj.b;
        lyc lycVar = lyc.b;
        vsh vshVar = new vsh();
        vlf vlfVar = vlf.t;
        this.a = b.d(vshVar, vlfVar);
        this.b = b.d(em4Var, vlfVar);
        this.c = b.d(rl9Var, vlfVar);
        this.d = b.d(rl9Var, vlfVar);
        this.e = b.d(op00Var, vlfVar);
        this.f = b.d(s05Var, vlfVar);
        this.g = b.d(jdxVar, vlfVar);
        this.h = b.d(op00Var, vlfVar);
        this.i = b.d(rl9Var, vlfVar);
        this.j = b.d(op00Var, vlfVar);
        this.k = b.d(rl9Var, vlfVar);
        this.l = b.d(op00Var, vlfVar);
        this.m = b.d(nm4Var, vlfVar);
        this.n = b.d(om4Var, vlfVar);
        this.o = b.d(rl9Var, vlfVar);
        this.p = b.d(op00Var, vlfVar);
        this.q = b.d(s05Var, vlfVar);
        this.r = b.d(jdxVar, vlfVar);
        this.s = b.d(op00Var, vlfVar);
        this.t = b.d(rl9Var, vlfVar);
        this.u = b.d(op00Var, vlfVar);
        this.v = b.d(rl9Var, vlfVar);
        this.w = b.d(op00Var, vlfVar);
        this.x = b.d(ml9Var, vlfVar);
        this.y = b.d(op00Var, vlfVar);
        this.z = b.d(rm4Var, vlfVar);
        this.A = b.d(ip20Var, vlfVar);
        this.B = b.d(ujjVar, vlfVar);
        this.C = b.d(ujjVar, vlfVar);
        this.D = b.d(jdxVar, vlfVar);
        this.E = b.d(lycVar, vlfVar);
    }

    public final void a(nth nthVar, rk5 rk5Var, int i) {
        int i2;
        nthVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-49003295);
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
            s7j.a(mthVar, this.b, "circle-elevation-reference", wceVar, 384);
            s7j.a(mthVar, this.c, "circle-sort-key", wceVar, 384);
            s7j.a(mthVar, this.d, "circle-blur", wceVar, 384);
            s7j.a(mthVar, this.e, "circle-blur-transition", wceVar, 384);
            s7j.a(mthVar, this.f, "circle-color", wceVar, 384);
            s7j.a(mthVar, this.g, "circle-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.h, "circle-color-transition", wceVar, 384);
            s7j.a(mthVar, this.i, "circle-emissive-strength", wceVar, 384);
            s7j.a(mthVar, this.j, "circle-emissive-strength-transition", wceVar, 384);
            s7j.a(mthVar, this.k, "circle-opacity", wceVar, 384);
            s7j.a(mthVar, this.l, "circle-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.m, "circle-pitch-alignment", wceVar, 384);
            s7j.a(mthVar, this.n, "circle-pitch-scale", wceVar, 384);
            s7j.a(mthVar, this.o, "circle-radius", wceVar, 384);
            s7j.a(mthVar, this.p, "circle-radius-transition", wceVar, 384);
            s7j.a(mthVar, this.q, "circle-stroke-color", wceVar, 384);
            s7j.a(mthVar, this.r, "circle-stroke-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.s, "circle-stroke-color-transition", wceVar, 384);
            s7j.a(mthVar, this.t, "circle-stroke-opacity", wceVar, 384);
            s7j.a(mthVar, this.u, "circle-stroke-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.v, "circle-stroke-width", wceVar, 384);
            s7j.a(mthVar, this.w, "circle-stroke-width-transition", wceVar, 384);
            s7j.a(mthVar, this.x, "circle-translate", wceVar, 384);
            s7j.a(mthVar, this.y, "circle-translate-transition", wceVar, 384);
            s7j.a(mthVar, this.z, "circle-translate-anchor", wceVar, 384);
            s7j.a(mthVar, this.A, "visibility", wceVar, 384);
            s7j.a(mthVar, this.B, "minzoom", wceVar, 384);
            s7j.a(mthVar, this.C, "maxzoom", wceVar, 384);
            s7j.a(mthVar, this.D, "source-layer", wceVar, 384);
            s7j.a(mthVar, this.E, "filter", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lm4(this, nthVar, i, (byte) 0);
    }
}
