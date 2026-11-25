package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d2p extends n7l implements suh, xr9 {
    public b2p p;
    public boolean q;
    public zy r;
    public zh6 s;
    public float t;
    public wz4 u;

    public static boolean d1(long j) {
        return !bhw.b(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean e1(long j) {
        return !bhw.b(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        if (!c1()) {
            return znkVar.B(i);
        }
        long jF1 = f1(e96.b(0, i, 0, 0, 13));
        return Math.max(b96.i(jF1), znkVar.B(i));
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        if (!c1()) {
            return znkVar.c(i);
        }
        long jF1 = f1(e96.b(0, i, 0, 0, 13));
        return Math.max(b96.i(jF1), znkVar.c(i));
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        if (!c1()) {
            return znkVar.G(i);
        }
        long jF1 = f1(e96.b(0, 0, 0, i, 7));
        return Math.max(b96.j(jF1), znkVar.G(i));
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(f1(j));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new ld1(jdqVarS, (byte) 1));
    }

    public final boolean c1() {
        return this.q && this.p.g() != 9205357640488583168L;
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m74 m74Var = dvhVar.b;
        long jG = this.p.g();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e1(jG) ? Float.intBitsToFloat((int) (jG >> 32)) : Float.intBitsToFloat((int) (m74Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(d1(jG) ? Float.intBitsToFloat((int) (jG & 4294967295L)) : Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)))) & 4294967295L);
        long jC0 = (Float.intBitsToFloat((int) (m74Var.e() >> 32)) == 0.0f || Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)) == 0.0f) ? 0L : yg8.c0(jFloatToRawIntBits, this.s.a(jFloatToRawIntBits, m74Var.e()));
        long jA = this.r.a((((long) Math.round(Float.intBitsToFloat((int) (jC0 >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jC0 & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (m74Var.e() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)))) & 4294967295L), dvhVar.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((s0f) m74Var.c.b).C(f, f2);
        try {
            this.p.e(dvhVar, jC0, this.t, this.u);
            ((s0f) m74Var.c.b).C(-f, -f2);
            dvhVar.a();
        } catch (Throwable th) {
            ((s0f) m74Var.c.b).C(-f, -f2);
            throw th;
        }
    }

    public final long f1(long j) {
        boolean z = false;
        boolean z2 = b96.d(j) && b96.c(j);
        if (b96.f(j) && b96.e(j)) {
            z = true;
        }
        if ((!c1() && z2) || z) {
            return b96.a(j, b96.h(j), 0, b96.g(j), 0, 10);
        }
        long jG = this.p.g();
        int iRound = e1(jG) ? Math.round(Float.intBitsToFloat((int) (jG >> 32))) : b96.j(j);
        int iRound2 = d1(jG) ? Math.round(Float.intBitsToFloat((int) (jG & 4294967295L))) : b96.i(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e96.f(iRound2, j))) & 4294967295L) | (((long) Float.floatToRawIntBits(e96.g(iRound, j))) << 32);
        if (c1()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!e1(this.p.g()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.p.g() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!d1(this.p.g()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.p.g() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : yg8.c0(jFloatToRawIntBits2, this.s.a(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return b96.a(j, e96.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, e96.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        if (!c1()) {
            return znkVar.M(i);
        }
        long jF1 = f1(e96.b(0, 0, 0, i, 7));
        return Math.max(b96.j(jF1), znkVar.M(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.p + ", sizeToIntrinsics=" + this.q + ", alignment=" + this.r + ", alpha=" + this.t + ", colorFilter=" + this.u + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
