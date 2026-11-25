package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wh20 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final vie g;
    public final Instant h;

    public wh20(long j, long j2, int i, int i2, int i3, boolean z, vie vieVar, Instant instant) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = z;
        this.g = vieVar;
        this.h = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh20)) {
            return false;
        }
        wh20 wh20Var = (wh20) obj;
        return wu9.d(this.a, wh20Var.a) && this.b == wh20Var.b && this.c == wh20Var.c && this.d == wh20Var.d && this.e == wh20Var.e && this.f == wh20Var.f && Intrinsics.f(this.g, wh20Var.g) && Intrinsics.f(this.h, wh20Var.h);
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        int iB = jg3.b(d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31, this.f);
        vie vieVar = this.g;
        int iHashCode = (iB + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        Instant instant = this.h;
        return iHashCode + (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "VideoMetadata(duration=", wu9.r(this.a), ", sizeBytes=");
        fbu.r(this.c, this.d, ", width=", ", height=", sbT);
        sbT.append(", rotationDegrees=");
        sbT.append(this.e);
        sbT.append(", hasVideoTrack=");
        sbT.append(this.f);
        sbT.append(", location=");
        sbT.append(this.g);
        sbT.append(", recordedAt=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
