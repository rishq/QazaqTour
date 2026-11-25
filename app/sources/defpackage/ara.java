package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ara {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final long e;

    public ara(long j, long j2, long j3, String str, long j4) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ara)) {
            return false;
        }
        ara araVar = (ara) obj;
        return this.a == araVar.a && this.b == araVar.b && this.c == araVar.c && Intrinsics.f(this.d, araVar.d) && this.e == araVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityParkTopSightPhoto(_rowId=", ", canonicalParkId=");
        sbP.append(this.b);
        u.B(this.c, ", canonicalTopSightId=", ", topSightName=", sbP);
        sh5.t(this.e, this.d, ", canonicalPhotoId=", sbP);
        sbP.append(")");
        return sbP.toString();
    }
}
