package defpackage;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface yr9 extends j39 {
    static void G0(dvh dvhVar, wrw wrwVar, long j, long j2, float f, float f2, int i) {
        if ((i & 64) != 0) {
            f2 = 1.0f;
        }
        m74 m74Var = dvhVar.b;
        k74 k74Var = m74Var.b.c;
        o71 o71VarJ = m74Var.e;
        if (o71VarJ == null) {
            o71VarJ = jq6.j();
            o71VarJ.m(1);
            m74Var.e = o71VarJ;
        }
        Paint paint = o71VarJ.a;
        wrwVar.a(f2, m74Var.e(), o71VarJ);
        if (!Intrinsics.f(o71VarJ.d, null)) {
            o71VarJ.f(null);
        }
        if (o71VarJ.b != 3) {
            o71VarJ.d(3);
        }
        if (paint.getStrokeWidth() != f) {
            o71VarJ.l(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (o71VarJ.a() != 0) {
            o71VarJ.j(0);
        }
        if (o71VarJ.b() != 0) {
            o71VarJ.k(0);
        }
        if (!Intrinsics.f(o71VarJ.e, null)) {
            o71VarJ.h(null);
        }
        if (!paint.isFilterBitmap()) {
            o71VarJ.g(1);
        }
        k74Var.e(j, j2, o71VarJ);
    }

    static void I(yr9 yr9Var, v71 v71Var, yl3 yl3Var, float f, tdx tdxVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        vbh vbhVar = tdxVar;
        if ((i & 8) != 0) {
            vbhVar = cyc.g;
        }
        yr9Var.Q(v71Var, yl3Var, f2, vbhVar, (i & 32) != 0 ? 3 : 0);
    }

    static void J0(yr9 yr9Var, long j, float f, long j2, float f2, vbh vbhVar, int i) {
        if ((i & 2) != 0) {
            f = bhw.d(yr9Var.e()) / 2.0f;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            j2 = yr9Var.H0();
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        yr9Var.U(j, f3, j3, f2, (i & 16) != 0 ? cyc.g : vbhVar);
    }

    static void K(yr9 yr9Var, yl3 yl3Var, long j, long j2, float f, vbh vbhVar, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        yr9Var.I0(yl3Var, j3, (i & 4) != 0 ? r0(yr9Var.e(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? cyc.g : vbhVar, (i & 64) != 0 ? 3 : 6);
    }

    static void L(yr9 yr9Var, v71 v71Var, long j, float f, vbh vbhVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            vbhVar = cyc.g;
        }
        yr9Var.m(v71Var, j, f2, vbhVar);
    }

    static void O0(yr9 yr9Var, long j, long j2, long j3, float f, int i, w71 w71Var, int i2) {
        yr9Var.q(j, j2, j3, (i2 & 8) != 0 ? 0.0f : f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : w71Var);
    }

    static void W(yr9 yr9Var, yl3 yl3Var, long j, long j2, long j3, vbh vbhVar, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        yr9Var.E(yl3Var, j4, (i & 4) != 0 ? r0(yr9Var.e(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? cyc.g : vbhVar);
    }

    static void g0(yr9 yr9Var, long j, float f, float f2, long j2, long j3, float f3, vbh vbhVar, int i) {
        yr9Var.Y(j, f, f2, (i & 16) != 0 ? 0L : j2, j3, (i & 64) != 0 ? 1.0f : f3, vbhVar);
    }

    static void j0(dvh dvhVar, l61 l61Var, long j, float f, ee3 ee3Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 16) != 0) {
            ee3Var = null;
        }
        m74 m74Var = dvhVar.b;
        m74Var.b.c.h(l61Var, j, m74Var.c(null, cyc.g, f2, ee3Var, 3, 1));
    }

    static void k0(yr9 yr9Var, l61 l61Var, long j, long j2, float f, wz4 wz4Var, int i, int i2) {
        yr9Var.P(l61Var, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, wz4Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void o0(yr9 yr9Var, long j, long j2, long j3, float f, tdx tdxVar, wz4 wz4Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        yr9Var.l0(j, j4, (i & 4) != 0 ? r0(yr9Var.e(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? cyc.g : tdxVar, (i & 32) != 0 ? null : wz4Var, (i & 64) != 0 ? 3 : 0);
    }

    static long r0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void t0(yr9 yr9Var, long j, long j2, long j3, long j4, vbh vbhVar, float f, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        yr9Var.P0(j, j5, (i & 4) != 0 ? r0(yr9Var.e(), j5) : j3, j4, (i & 16) != 0 ? cyc.g : vbhVar, (i & 32) != 0 ? 1.0f : f, (i & 128) != 0 ? 3 : 8);
    }

    rt60 B0();

    void E(yl3 yl3Var, long j, long j2, long j3, float f, vbh vbhVar);

    void E0(ArrayList arrayList, long j, float f);

    default long H0() {
        return o41.y(B0().o());
    }

    void I0(yl3 yl3Var, long j, long j2, float f, vbh vbhVar, int i);

    void P(l61 l61Var, long j, long j2, long j3, float f, wz4 wz4Var, int i);

    void P0(long j, long j2, long j3, long j4, vbh vbhVar, float f, int i);

    void Q(v71 v71Var, yl3 yl3Var, float f, vbh vbhVar, int i);

    void U(long j, float f, long j2, float f2, vbh vbhVar);

    void Y(long j, float f, float f2, long j2, long j3, float f3, vbh vbhVar);

    void c0(vwx vwxVar, long j, vbh vbhVar);

    default long e() {
        return B0().o();
    }

    huh getLayoutDirection();

    default void l(long j, m4f m4fVar, Function1 function1) {
        m4fVar.e(this, getLayoutDirection(), j, new d81(this, (bz0) function1, (byte) 7));
    }

    void l0(long j, long j2, long j3, float f, vbh vbhVar, wz4 wz4Var, int i);

    void m(v71 v71Var, long j, float f, vbh vbhVar);

    void q(long j, long j2, long j3, float f, int i, w71 w71Var);

    void z0(nwr nwrVar, float f, long j);
}
