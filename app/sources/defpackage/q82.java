package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q82 {
    public final w82 a;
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

    public q82() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        w82 w82Var = new w82(aaaVar);
        s05 s05Var = s05.b;
        op00 op00Var = op00.b;
        jdx jdxVar = jdx.b;
        rl9 rl9Var = rl9.b;
        pl9 pl9Var = pl9.b;
        this.a = w82Var;
        vlf vlfVar = vlf.t;
        this.b = b.d(s05Var, vlfVar);
        this.c = b.d(op00Var, vlfVar);
        this.d = b.d(jdxVar, vlfVar);
        this.e = b.d(s05Var, vlfVar);
        this.f = b.d(op00Var, vlfVar);
        this.g = b.d(jdxVar, vlfVar);
        this.h = b.d(rl9Var, vlfVar);
        this.i = b.d(op00Var, vlfVar);
        this.j = b.d(pl9Var, vlfVar);
        this.k = b.d(op00Var, vlfVar);
        this.l = b.d(s05Var, vlfVar);
        this.m = b.d(op00Var, vlfVar);
        this.n = b.d(jdxVar, vlfVar);
        this.o = b.d(rl9Var, vlfVar);
        this.p = b.d(op00Var, vlfVar);
        this.q = b.d(pl9Var, vlfVar);
        this.r = b.d(op00Var, vlfVar);
    }

    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1367026192);
        if ((((wceVar.h(this) ? 4 : 2) | i) & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            jv1 jv1Var = new jv1(2, this.a, w82.class, "setProperty", "setProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", 0, (byte) 2);
            s7j.a(jv1Var, this.b, "color", wceVar, 384);
            s7j.a(jv1Var, this.c, "color-transition", wceVar, 384);
            s7j.a(jv1Var, this.d, "color-use-theme", wceVar, 384);
            s7j.a(jv1Var, this.e, "high-color", wceVar, 384);
            s7j.a(jv1Var, this.f, "high-color-transition", wceVar, 384);
            s7j.a(jv1Var, this.g, "high-color-use-theme", wceVar, 384);
            s7j.a(jv1Var, this.h, "horizon-blend", wceVar, 384);
            s7j.a(jv1Var, this.i, "horizon-blend-transition", wceVar, 384);
            s7j.a(jv1Var, this.j, "range", wceVar, 384);
            s7j.a(jv1Var, this.k, "range-transition", wceVar, 384);
            s7j.a(jv1Var, this.l, "space-color", wceVar, 384);
            s7j.a(jv1Var, this.m, "space-color-transition", wceVar, 384);
            s7j.a(jv1Var, this.n, "space-color-use-theme", wceVar, 384);
            s7j.a(jv1Var, this.o, "star-intensity", wceVar, 384);
            s7j.a(jv1Var, this.p, "star-intensity-transition", wceVar, 384);
            s7j.a(jv1Var, this.q, "vertical-range", wceVar, 384);
            s7j.a(jv1Var, this.r, "vertical-range-transition", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new a2(this, i, (byte) 3);
    }

    public final s05 b() {
        return (s05) ((nqw) this.b).getValue();
    }

    public final op00 c() {
        return (op00) ((nqw) this.c).getValue();
    }

    public final jdx d() {
        return (jdx) ((nqw) this.d).getValue();
    }

    public final s05 e() {
        return (s05) ((nqw) this.e).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q82.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        q82 q82Var = (q82) obj;
        return Intrinsics.f(this.a, q82Var.a) && Intrinsics.f(b(), q82Var.b()) && Intrinsics.f(c(), q82Var.c()) && Intrinsics.f(d(), q82Var.d()) && Intrinsics.f(e(), q82Var.e()) && Intrinsics.f(f(), q82Var.f()) && Intrinsics.f(g(), q82Var.g()) && Intrinsics.f(h(), q82Var.h()) && Intrinsics.f(i(), q82Var.i()) && Intrinsics.f(j(), q82Var.j()) && Intrinsics.f(k(), q82Var.k()) && Intrinsics.f(l(), q82Var.l()) && Intrinsics.f(m(), q82Var.m()) && Intrinsics.f(n(), q82Var.n()) && Intrinsics.f(o(), q82Var.o()) && Intrinsics.f(p(), q82Var.p()) && Intrinsics.f(q(), q82Var.q()) && Intrinsics.f(r(), q82Var.r());
    }

    public final op00 f() {
        return (op00) ((nqw) this.f).getValue();
    }

    public final jdx g() {
        return (jdx) ((nqw) this.g).getValue();
    }

    public final rl9 h() {
        return (rl9) ((nqw) this.h).getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.a, b(), c(), d(), e(), f(), g(), h(), i(), j(), k(), l(), m(), n(), o(), p(), q(), r());
    }

    public final op00 i() {
        return (op00) ((nqw) this.i).getValue();
    }

    public final pl9 j() {
        return (pl9) ((nqw) this.j).getValue();
    }

    public final op00 k() {
        return (op00) ((nqw) this.k).getValue();
    }

    public final s05 l() {
        return (s05) ((nqw) this.l).getValue();
    }

    public final op00 m() {
        return (op00) ((nqw) this.m).getValue();
    }

    public final jdx n() {
        return (jdx) ((nqw) this.n).getValue();
    }

    public final rl9 o() {
        return (rl9) ((nqw) this.o).getValue();
    }

    public final op00 p() {
        return (op00) ((nqw) this.p).getValue();
    }

    public final pl9 q() {
        return (pl9) ((nqw) this.q).getValue();
    }

    public final op00 r() {
        return (op00) ((nqw) this.r).getValue();
    }

    public final String toString() {
        return "AtmosphereState(color=" + b() + ", colorTransition=" + c() + ", colorUseTheme=" + d() + ", highColor=" + e() + ", highColorTransition=" + f() + ", highColorUseTheme=" + g() + ", horizonBlend=" + h() + ", horizonBlendTransition=" + i() + ", range=" + j() + ", rangeTransition=" + k() + ", spaceColor=" + l() + ", spaceColorTransition=" + m() + ", spaceColorUseTheme=" + n() + ", starIntensity=" + o() + ", starIntensityTransition=" + p() + ", verticalRange=" + q() + ", verticalRangeTransition=" + r() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
