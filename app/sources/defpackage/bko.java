package defpackage;

import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bko {
    public final long a;
    public final ZoneId b;

    public bko(long j, ZoneId zoneId) {
        zoneId.getClass();
        this.a = j;
        this.b = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bko)) {
            return false;
        }
        bko bkoVar = (bko) obj;
        long j = bkoVar.a;
        int i = xty.b;
        return wu9.d(this.a, j) && Intrinsics.f(this.b, bkoVar.b);
    }

    public final int hashCode() {
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TimeWithZoneId(time=" + xty.b(this.a) + ", zoneId=" + this.b + ")";
    }
}
