package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class jb0 implements fsp {
    public static final ib0 Companion = new ib0();
    public static final jb0 g = new jb0(0, 0, 0, 0, 0, 0);
    public static final jb0 h = new jb0(150, 250, 30, 80, 3, 3);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public /* synthetic */ jb0(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, hb0.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb0)) {
            return false;
        }
        jb0 jb0Var = (jb0) obj;
        return this.a == jb0Var.a && this.b == jb0Var.b && this.c == jb0Var.c && this.d == jb0Var.d && this.e == jb0Var.e && this.f == jb0Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "AmplitudeLowBandwidthPayload(enterLowKbps=", ", exitLowKbps=", ", enterForcedOfflineKbps=");
        h18.o(this.c, this.d, ", exitForcedOfflineKbps=", ", minimumSampleCount=", sbS);
        return rr4.g(this.e, this.f, ", failureCountThreshold=", ")", sbS);
    }

    public jb0(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
