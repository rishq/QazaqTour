package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mxr {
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

    public mxr() {
        jdx jdxVar = jdx.b;
        rl9 rl9Var = rl9.b;
        op00 op00Var = op00.b;
        s05 s05Var = s05.b;
        ml9 ml9Var = ml9.b;
        pl9 pl9Var = pl9.b;
        nxr nxrVar = nxr.b;
        ip20 ip20Var = ip20.b;
        ujj ujjVar = ujj.b;
        lyc lycVar = lyc.b;
        vsh vshVar = new vsh();
        vlf vlfVar = vlf.t;
        this.a = b.d(vshVar, vlfVar);
        this.b = b.d(jdxVar, vlfVar);
        this.c = b.d(rl9Var, vlfVar);
        this.d = b.d(op00Var, vlfVar);
        this.e = b.d(rl9Var, vlfVar);
        this.f = b.d(op00Var, vlfVar);
        this.g = b.d(s05Var, vlfVar);
        this.h = b.d(jdxVar, vlfVar);
        this.i = b.d(ml9Var, vlfVar);
        this.j = b.d(op00Var, vlfVar);
        this.k = b.d(pl9Var, vlfVar);
        this.l = b.d(op00Var, vlfVar);
        this.m = b.d(rl9Var, vlfVar);
        this.n = b.d(op00Var, vlfVar);
        this.o = b.d(rl9Var, vlfVar);
        this.p = b.d(op00Var, vlfVar);
        this.q = b.d(rl9Var, vlfVar);
        this.r = b.d(op00Var, vlfVar);
        this.s = b.d(rl9Var, vlfVar);
        this.t = b.d(rl9Var, vlfVar);
        this.u = b.d(op00Var, vlfVar);
        this.v = b.d(rl9Var, vlfVar);
        this.w = b.d(op00Var, vlfVar);
        this.x = b.d(nxrVar, vlfVar);
        this.y = b.d(rl9Var, vlfVar);
        this.z = b.d(op00Var, vlfVar);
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
        wceVar.H0(-432756223);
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
            s7j.a(mthVar, this.b, "raster-array-band", wceVar, 384);
            s7j.a(mthVar, this.c, "raster-brightness-max", wceVar, 384);
            s7j.a(mthVar, this.d, "raster-brightness-max-transition", wceVar, 384);
            s7j.a(mthVar, this.e, "raster-brightness-min", wceVar, 384);
            s7j.a(mthVar, this.f, "raster-brightness-min-transition", wceVar, 384);
            s7j.a(mthVar, this.g, "raster-color", wceVar, 384);
            s7j.a(mthVar, this.h, "raster-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.i, "raster-color-mix", wceVar, 384);
            s7j.a(mthVar, this.j, "raster-color-mix-transition", wceVar, 384);
            s7j.a(mthVar, this.k, "raster-color-range", wceVar, 384);
            s7j.a(mthVar, this.l, "raster-color-range-transition", wceVar, 384);
            s7j.a(mthVar, this.m, "raster-contrast", wceVar, 384);
            s7j.a(mthVar, this.n, "raster-contrast-transition", wceVar, 384);
            s7j.a(mthVar, this.o, "raster-elevation", wceVar, 384);
            s7j.a(mthVar, this.p, "raster-elevation-transition", wceVar, 384);
            s7j.a(mthVar, this.q, "raster-emissive-strength", wceVar, 384);
            s7j.a(mthVar, this.r, "raster-emissive-strength-transition", wceVar, 384);
            s7j.a(mthVar, this.s, "raster-fade-duration", wceVar, 384);
            s7j.a(mthVar, this.t, "raster-hue-rotate", wceVar, 384);
            s7j.a(mthVar, this.u, "raster-hue-rotate-transition", wceVar, 384);
            s7j.a(mthVar, this.v, "raster-opacity", wceVar, 384);
            s7j.a(mthVar, this.w, "raster-opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.x, "raster-resampling", wceVar, 384);
            s7j.a(mthVar, this.y, "raster-saturation", wceVar, 384);
            s7j.a(mthVar, this.z, "raster-saturation-transition", wceVar, 384);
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
        f6sVarE.d = new lm4(this, nthVar, i, (byte) 4);
    }
}
