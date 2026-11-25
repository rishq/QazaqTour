package defpackage;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m74 implements yr9 {
    public final l74 b;
    public final rt60 c;
    public o71 d;
    public o71 e;

    public m74() {
        m39 m39Var = e78.b;
        huh huhVar = huh.Ltr;
        l74 l74Var = new l74();
        l74Var.a = m39Var;
        l74Var.b = huhVar;
        l74Var.c = s9a.a;
        l74Var.d = 0L;
        this.b = l74Var;
        rt60 rt60Var = new rt60();
        rt60Var.d = this;
        rt60Var.b = new s0f((Object) rt60Var, (byte) 16);
        this.c = rt60Var;
    }

    public static o71 a(m74 m74Var, long j, vbh vbhVar, float f, wz4 wz4Var, int i) {
        o71 o71VarF = m74Var.f(vbhVar);
        if (f != 1.0f) {
            j = vz4.c(j, vz4.d(j) * f);
        }
        Paint paint = o71VarF.a;
        long jB = uq50.b(paint.getColor());
        int i2 = vz4.k;
        if (!l610.a(jB, j)) {
            o71VarF.e(j);
        }
        if (o71VarF.c != null) {
            o71VarF.i(null);
        }
        if (!Intrinsics.f(o71VarF.d, wz4Var)) {
            o71VarF.f(wz4Var);
        }
        if (o71VarF.b != i) {
            o71VarF.d(i);
        }
        if (paint.isFilterBitmap()) {
            return o71VarF;
        }
        o71VarF.g(1);
        return o71VarF;
    }

    public static o71 d(m74 m74Var, long j, float f, int i, w71 w71Var) {
        o71 o71VarJ = m74Var.e;
        if (o71VarJ == null) {
            o71VarJ = jq6.j();
            o71VarJ.m(1);
            m74Var.e = o71VarJ;
        }
        Paint paint = o71VarJ.a;
        long jB = uq50.b(paint.getColor());
        int i2 = vz4.k;
        if (!l610.a(jB, j)) {
            o71VarJ.e(j);
        }
        if (o71VarJ.c != null) {
            o71VarJ.i(null);
        }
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
        if (o71VarJ.a() != i) {
            o71VarJ.j(i);
        }
        if (o71VarJ.b() != 0) {
            o71VarJ.k(0);
        }
        if (!Intrinsics.f(o71VarJ.e, w71Var)) {
            o71VarJ.h(w71Var);
        }
        if (paint.isFilterBitmap()) {
            return o71VarJ;
        }
        o71VarJ.g(1);
        return o71VarJ;
    }

    @Override // defpackage.yr9
    public final rt60 B0() {
        return this.c;
    }

    @Override // defpackage.yr9
    public final void E(yl3 yl3Var, long j, long j2, long j3, float f, vbh vbhVar) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.b.c.d(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), c(yl3Var, vbhVar, f, null, 3, 1));
    }

    @Override // defpackage.yr9
    public final void E0(ArrayList arrayList, long j, float f) {
        this.b.c.j(arrayList, d(this, j, f, 1, null));
    }

    @Override // defpackage.yr9
    public final void I0(yl3 yl3Var, long j, long j2, float f, vbh vbhVar, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.b.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), c(yl3Var, vbhVar, f, null, i, 1));
    }

    @Override // defpackage.yr9
    public final void P(l61 l61Var, long j, long j2, long j3, float f, wz4 wz4Var, int i) {
        this.b.c.o(l61Var, j, j2, j3, c(null, cyc.g, f, wz4Var, 3, i));
    }

    @Override // defpackage.yr9
    public final void P0(long j, long j2, long j3, long j4, vbh vbhVar, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.b.c.d(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, vbhVar, f, null, i));
    }

    @Override // defpackage.yr9
    public final void Q(v71 v71Var, yl3 yl3Var, float f, vbh vbhVar, int i) {
        this.b.c.p(v71Var, c(yl3Var, vbhVar, f, null, i, 1));
    }

    @Override // defpackage.yr9
    public final void U(long j, float f, long j2, float f2, vbh vbhVar) {
        this.b.c.b(f, j2, a(this, j, vbhVar, f2, null, 3));
    }

    @Override // defpackage.yr9
    public final void Y(long j, float f, float f2, long j2, long j3, float f3, vbh vbhVar) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.b.c.m(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, a(this, j, vbhVar, f3, null, 3));
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.a.b();
    }

    public final o71 c(yl3 yl3Var, vbh vbhVar, float f, wz4 wz4Var, int i, int i2) {
        o71 o71VarF = f(vbhVar);
        if (yl3Var != null) {
            yl3Var.a(f, e(), o71VarF);
        } else {
            Paint paint = o71VarF.a;
            if (o71VarF.c != null) {
                o71VarF.i(null);
            }
            long jB = uq50.b(paint.getColor());
            long j = vz4.b;
            if (!l610.a(jB, j)) {
                o71VarF.e(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                o71VarF.c(f);
            }
        }
        if (!Intrinsics.f(o71VarF.d, wz4Var)) {
            o71VarF.f(wz4Var);
        }
        if (o71VarF.b != i) {
            o71VarF.d(i);
        }
        if (o71VarF.a.isFilterBitmap() == i2) {
            return o71VarF;
        }
        o71VarF.g(i2);
        return o71VarF;
    }

    @Override // defpackage.yr9
    public final void c0(vwx vwxVar, long j, vbh vbhVar) {
        this.b.c.m(Float.intBitsToFloat(0), Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j >> 32)) + Float.intBitsToFloat(0), Float.intBitsToFloat((int) (4294967295L & j)) + Float.intBitsToFloat(0), 180.0f, 180.0f, c(vwxVar, vbhVar, 1.0f, null, 3, 1));
    }

    public final o71 f(vbh vbhVar) {
        if (Intrinsics.f(vbhVar, cyc.g)) {
            o71 o71Var = this.d;
            if (o71Var != null) {
                return o71Var;
            }
            o71 o71VarJ = jq6.j();
            o71VarJ.m(0);
            this.d = o71VarJ;
            return o71VarJ;
        }
        if (!(vbhVar instanceof tdx)) {
            k530.a();
            return null;
        }
        o71 o71VarJ2 = this.e;
        if (o71VarJ2 == null) {
            o71VarJ2 = jq6.j();
            o71VarJ2.m(1);
            this.e = o71VarJ2;
        }
        Paint paint = o71VarJ2.a;
        float strokeWidth = paint.getStrokeWidth();
        tdx tdxVar = (tdx) vbhVar;
        w71 w71Var = tdxVar.k;
        float f = tdxVar.g;
        if (strokeWidth != f) {
            o71VarJ2.l(f);
        }
        int iA = o71VarJ2.a();
        int i = tdxVar.i;
        if (iA != i) {
            o71VarJ2.j(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = tdxVar.h;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iB = o71VarJ2.b();
        int i2 = tdxVar.j;
        if (iB != i2) {
            o71VarJ2.k(i2);
        }
        if (!Intrinsics.f(o71VarJ2.e, w71Var)) {
            o71VarJ2.h(w71Var);
        }
        return o71VarJ2;
    }

    @Override // defpackage.yr9
    public final huh getLayoutDirection() {
        return this.b.b;
    }

    @Override // defpackage.yr9
    public final void l0(long j, long j2, long j3, float f, vbh vbhVar, wz4 wz4Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.b.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), a(this, j, vbhVar, f, wz4Var, i));
    }

    @Override // defpackage.yr9
    public final void m(v71 v71Var, long j, float f, vbh vbhVar) {
        this.b.c.p(v71Var, a(this, j, vbhVar, f, null, 3));
    }

    @Override // defpackage.yr9
    public final void q(long j, long j2, long j3, float f, int i, w71 w71Var) {
        this.b.c.e(j2, j3, d(this, j, f, i, w71Var));
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.a.u0();
    }

    @Override // defpackage.yr9
    public final void z0(nwr nwrVar, float f, long j) {
        this.b.c.b(f, j, c(nwrVar, cyc.g, 1.0f, null, 3, 1));
    }
}
