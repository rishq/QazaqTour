package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fai {
    public final long a;
    public final int b;
    public final x3f c;

    public fai(long j, int i, x3f x3fVar) {
        x3fVar.getClass();
        this.a = j;
        this.b = i;
        this.c = x3fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fai)) {
            return false;
        }
        fai faiVar = (fai) obj;
        return z1o.d(this.a, faiVar.a) && this.b == faiVar.b && Intrinsics.f(this.c, faiVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "NearestPoint(offset=", z1o.k(this.a), ", pointIndex=", ", point=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
