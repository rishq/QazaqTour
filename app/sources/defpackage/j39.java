package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface j39 {
    default int C0(long j) {
        return Math.round(R(j));
    }

    default long L0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fX0 = x0(ip9.b(j));
        float fX1 = x0(ip9.a(j));
        return (((long) Float.floatToRawIntBits(fX0)) << 32) | (((long) Float.floatToRawIntBits(fX1)) & 4294967295L);
    }

    default int N(float f) {
        float fX0 = x0(f);
        if (Float.isInfinite(fX0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fX0);
    }

    default float R(long j) {
        if (!soy.a(qoy.b(j), 4294967296L)) {
            img.b("Only Sp can convert to Px");
        }
        return x0(t(j));
    }

    float b();

    default long o(float f) {
        float[] fArr = ard.a;
        if (u0() < 1.03f) {
            return roy.l(4294967296L, f / u0());
        }
        zqd zqdVarA = ard.a(u0());
        return roy.l(4294967296L, zqdVarA != null ? zqdVarA.a(f) : f / u0());
    }

    default long p(long j) {
        if (j != 9205357640488583168L) {
            return isg.i(q0(Float.intBitsToFloat((int) (j >> 32))), q0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float p0(int i) {
        return i / b();
    }

    default float q0(float f) {
        return f / b();
    }

    default float t(long j) {
        if (!soy.a(qoy.b(j), 4294967296L)) {
            img.b("Only Sp can convert to Px");
        }
        float[] fArr = ard.a;
        if (u0() < 1.03f) {
            return u0() * qoy.c(j);
        }
        zqd zqdVarA = ard.a(u0());
        if (zqdVarA != null) {
            return zqdVarA.b(qoy.c(j));
        }
        return u0() * qoy.c(j);
    }

    float u0();

    default float x0(float f) {
        return b() * f;
    }

    default long z(float f) {
        return o(q0(f));
    }
}
