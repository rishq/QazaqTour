package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nxu {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;
    public final mxu g;
    public final long h;
    public final long i;
    public final long j;

    public nxu(long j, long j2, long j3, long j4, long j5, String str, mxu mxuVar, long j6, long j7, long j8) {
        str.getClass();
        mxuVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = str;
        this.g = mxuVar;
        this.h = j6;
        this.i = j7;
        this.j = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxu)) {
            return false;
        }
        nxu nxuVar = (nxu) obj;
        return this.a == nxuVar.a && this.b == nxuVar.b && this.c == nxuVar.c && this.d == nxuVar.d && this.e == nxuVar.e && Intrinsics.f(this.f, nxuVar.f) && this.g == nxuVar.g && this.h == nxuVar.h && this.i == nxuVar.i && this.j == nxuVar.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + u.b(u.b((this.g.hashCode() + fbu.a(u.b(u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "ScreenLoadResult(startTimeMs=", ", navStartDelayMs=");
        sbP.append(this.b);
        u.B(this.c, ", navDurationMs=", ", firstFrameDurationMs=", sbP);
        sbP.append(this.d);
        u.B(this.e, ", durationMs=", ", screenName=", sbP);
        sbP.append(this.f);
        sbP.append(", outcome=");
        sbP.append(this.g);
        sbP.append(", idleThresholdMs=");
        sbP.append(this.h);
        u.B(this.i, ", timeoutMs=", ", navTimeoutMs=", sbP);
        return d6e.r(sbP, ")", this.j);
    }
}
