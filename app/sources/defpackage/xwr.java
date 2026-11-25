package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xwr {
    public final zwr a;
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

    static {
        new xwr(false);
    }

    public xwr(boolean z) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        zwr zwrVar = new zwr(aaaVar, z);
        rl9 rl9Var = rl9.b;
        op00 op00Var = op00.b;
        s05 s05Var = s05.b;
        jdx jdxVar = jdx.b;
        ml9 ml9Var = ml9.b;
        this.a = zwrVar;
        vlf vlfVar = vlf.t;
        this.b = b.d(rl9Var, vlfVar);
        this.c = b.d(op00Var, vlfVar);
        this.d = b.d(s05Var, vlfVar);
        this.e = b.d(op00Var, vlfVar);
        this.f = b.d(jdxVar, vlfVar);
        this.g = b.d(rl9Var, vlfVar);
        this.h = b.d(op00Var, vlfVar);
        this.i = b.d(ml9Var, vlfVar);
        this.j = b.d(op00Var, vlfVar);
        this.k = b.d(rl9Var, vlfVar);
        this.l = b.d(op00Var, vlfVar);
        this.m = b.d(ml9Var, vlfVar);
        this.n = b.d(op00Var, vlfVar);
        this.o = b.d(rl9Var, vlfVar);
        this.p = b.d(op00Var, vlfVar);
        this.q = b.d(rl9Var, vlfVar);
        this.r = b.d(op00Var, vlfVar);
        this.s = b.d(rl9Var, vlfVar);
        this.t = b.d(s05Var, vlfVar);
        this.u = b.d(op00Var, vlfVar);
        this.v = b.d(jdxVar, vlfVar);
        this.w = b.d(op00Var, vlfVar);
    }

    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-414290590);
        if ((((wceVar.h(this) ? 4 : 2) | i) & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            mth mthVar = new mth(2, this.a, zwr.class, "setProperty", "setProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", 0, (byte) 19);
            s7j.a(mthVar, this.b, "center-thinning", wceVar, 384);
            s7j.a(mthVar, this.c, "center-thinning-transition", wceVar, 384);
            s7j.a(mthVar, this.d, "color", wceVar, 384);
            s7j.a(mthVar, this.e, "color-transition", wceVar, 384);
            s7j.a(mthVar, this.f, "color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.g, "density", wceVar, 384);
            s7j.a(mthVar, this.h, "density-transition", wceVar, 384);
            s7j.a(mthVar, this.i, "direction", wceVar, 384);
            s7j.a(mthVar, this.j, "direction-transition", wceVar, 384);
            s7j.a(mthVar, this.k, "distortion-strength", wceVar, 384);
            s7j.a(mthVar, this.l, "distortion-strength-transition", wceVar, 384);
            s7j.a(mthVar, this.m, "droplet-size", wceVar, 384);
            s7j.a(mthVar, this.n, "droplet-size-transition", wceVar, 384);
            s7j.a(mthVar, this.o, "intensity", wceVar, 384);
            s7j.a(mthVar, this.p, "intensity-transition", wceVar, 384);
            s7j.a(mthVar, this.q, "opacity", wceVar, 384);
            s7j.a(mthVar, this.r, "opacity-transition", wceVar, 384);
            s7j.a(mthVar, this.s, "vignette", wceVar, 384);
            s7j.a(mthVar, this.t, "vignette-color", wceVar, 384);
            s7j.a(mthVar, this.u, "vignette-color-transition", wceVar, 384);
            s7j.a(mthVar, this.v, "vignette-color-use-theme", wceVar, 384);
            s7j.a(mthVar, this.w, "vignette-transition", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new a2(this, i, (byte) 9);
    }

    public final rl9 b() {
        return (rl9) ((nqw) this.b).getValue();
    }

    public final op00 c() {
        return (op00) ((nqw) this.c).getValue();
    }

    public final s05 d() {
        return (s05) ((nqw) this.d).getValue();
    }

    public final op00 e() {
        return (op00) ((nqw) this.e).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!xwr.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        xwr xwrVar = (xwr) obj;
        return Intrinsics.f(this.a, xwrVar.a) && Intrinsics.f(b(), xwrVar.b()) && Intrinsics.f(c(), xwrVar.c()) && Intrinsics.f(d(), xwrVar.d()) && Intrinsics.f(e(), xwrVar.e()) && Intrinsics.f(f(), xwrVar.f()) && Intrinsics.f(g(), xwrVar.g()) && Intrinsics.f(h(), xwrVar.h()) && Intrinsics.f(i(), xwrVar.i()) && Intrinsics.f(j(), xwrVar.j()) && Intrinsics.f(k(), xwrVar.k()) && Intrinsics.f(l(), xwrVar.l()) && Intrinsics.f(m(), xwrVar.m()) && Intrinsics.f(n(), xwrVar.n()) && Intrinsics.f(o(), xwrVar.o()) && Intrinsics.f(p(), xwrVar.p()) && Intrinsics.f(q(), xwrVar.q()) && Intrinsics.f(r(), xwrVar.r()) && Intrinsics.f(s(), xwrVar.s()) && Intrinsics.f(t(), xwrVar.t()) && Intrinsics.f(u(), xwrVar.u()) && Intrinsics.f(v(), xwrVar.v()) && Intrinsics.f(w(), xwrVar.w());
    }

    public final jdx f() {
        return (jdx) ((nqw) this.f).getValue();
    }

    public final rl9 g() {
        return (rl9) ((nqw) this.g).getValue();
    }

    public final op00 h() {
        return (op00) ((nqw) this.h).getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.a, b(), c(), d(), e(), f(), g(), h(), i(), j(), k(), l(), m(), n(), o(), p(), q(), r(), s(), t(), u(), v(), w());
    }

    public final ml9 i() {
        return (ml9) ((nqw) this.i).getValue();
    }

    public final op00 j() {
        return (op00) ((nqw) this.j).getValue();
    }

    public final rl9 k() {
        return (rl9) ((nqw) this.k).getValue();
    }

    public final op00 l() {
        return (op00) ((nqw) this.l).getValue();
    }

    public final ml9 m() {
        return (ml9) ((nqw) this.m).getValue();
    }

    public final op00 n() {
        return (op00) ((nqw) this.n).getValue();
    }

    public final rl9 o() {
        return (rl9) ((nqw) this.o).getValue();
    }

    public final op00 p() {
        return (op00) ((nqw) this.p).getValue();
    }

    public final rl9 q() {
        return (rl9) ((nqw) this.q).getValue();
    }

    public final op00 r() {
        return (op00) ((nqw) this.r).getValue();
    }

    public final rl9 s() {
        return (rl9) ((nqw) this.s).getValue();
    }

    public final s05 t() {
        return (s05) ((nqw) this.t).getValue();
    }

    public final String toString() {
        return "RainState(centerThinning=" + b() + ", centerThinningTransition=" + c() + ", color=" + d() + ", colorTransition=" + e() + ", colorUseTheme=" + f() + ", density=" + g() + ", densityTransition=" + h() + ", direction=" + i() + ", directionTransition=" + j() + ", distortionStrength=" + k() + ", distortionStrengthTransition=" + l() + ", dropletSize=" + m() + ", dropletSizeTransition=" + n() + ", intensity=" + o() + ", intensityTransition=" + p() + ", opacity=" + q() + ", opacityTransition=" + r() + ", vignette=" + s() + ", vignetteColor=" + t() + ", vignetteColorTransition=" + u() + ", vignetteColorUseTheme=" + v() + ", vignetteTransition=" + w() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public final op00 u() {
        return (op00) ((nqw) this.u).getValue();
    }

    public final jdx v() {
        return (jdx) ((nqw) this.v).getValue();
    }

    public final op00 w() {
        return (op00) ((nqw) this.w).getValue();
    }
}
