package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cow {
    public final pld a;
    public final long b;
    public final long c;
    public final int d;
    public final double e;
    public final long f;
    public final long g;
    public final double h;
    public final String i;

    public cow(pld pldVar, long j, long j2, int i, double d, long j3, long j4, double d2, String str) {
        pldVar.getClass();
        this.a = pldVar;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = d;
        this.f = j3;
        this.g = j4;
        this.h = d2;
        this.i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cow)) {
            return false;
        }
        cow cowVar = (cow) obj;
        return this.a == cowVar.a && this.b == cowVar.b && this.c == cowVar.c && this.d == cowVar.d && Double.compare(this.e, cowVar.e) == 0 && this.f == cowVar.f && this.g == cowVar.g && Double.compare(this.h, cowVar.h) == 0 && Intrinsics.f(this.i, cowVar.i);
    }

    public final int hashCode() {
        int iA = jg3.a(this.h, u.b(u.b(jg3.a(this.e, d6e.a(this.d, u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31, this.f), 31, this.g), 31);
        String str = this.i;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmoothnessResult(outcome=");
        sb.append(this.a);
        sb.append(", startTimeMs=");
        sb.append(this.b);
        u.B(this.c, ", durationMs=", ", frameCount=", sb);
        sb.append(this.d);
        sb.append(", normalizedDroppedFrames=");
        sb.append(this.e);
        u.B(this.f, ", idleThresholdMs=", ", heldIdleThresholdMs=", sb);
        sb.append(this.g);
        jg3.o(sb, ", jankHeuristicMultiplier=", this.h, ", frameTraceBase64=");
        return u.p(sb, this.i, ")");
    }
}
