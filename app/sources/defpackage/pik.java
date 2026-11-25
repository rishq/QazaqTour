package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pik {
    public final String a;
    public final long b;
    public final long c;
    public final long d;
    public final Instant e;

    public pik(String str, long j, long j2, long j3, Instant instant) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pik)) {
            return false;
        }
        pik pikVar = (pik) obj;
        return Intrinsics.f(this.a, pikVar.a) && this.b == pikVar.b && this.c == pikVar.c && this.d == pikVar.d && Intrinsics.f(this.e, pikVar.e);
    }

    public final int hashCode() {
        int iB = u.b(u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Instant instant = this.e;
        return iB + (instant == null ? 0 : instant.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "Region(id=", this.a, ", requiredResourceCount=");
        u.B(this.c, ", completedResourceCount=", ", completedResourceSize=", sbT);
        sbT.append(this.d);
        sbT.append(", expires=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
