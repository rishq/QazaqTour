package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wz5 {
    public final long a;
    public final sdi b;
    public final int c;
    public final int d;
    public final jpx e;

    public wz5(long j, sdi sdiVar, int i, int i2, jpx jpxVar) {
        sdiVar.getClass();
        this.a = j;
        this.b = sdiVar;
        this.c = i;
        this.d = i2;
        this.e = jpxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz5)) {
            return false;
        }
        wz5 wz5Var = (wz5) obj;
        return this.a == wz5Var.a && Intrinsics.f(this.b, wz5Var.b) && this.c == wz5Var.c && this.d == wz5Var.d && Intrinsics.f(this.e, wz5Var.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.d, d6e.a(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31);
        jpx jpxVar = this.e;
        return iA + (jpxVar == null ? 0 : jpxVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionActionDetails(targetUserId=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        fbu.r(this.c, this.d, ", itemIndex=", ", carouselIndex=", sb);
        sb.append(", suggestionContext=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
