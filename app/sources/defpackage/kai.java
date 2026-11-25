package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kai {
    public final List a;
    public final long b;
    public final float c;
    public final float d;
    public final long e;

    public kai(List list, long j, float f, float f2, long j2) {
        list.getClass();
        this.a = list;
        this.b = j;
        this.c = f;
        this.d = f2;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kai)) {
            return false;
        }
        kai kaiVar = (kai) obj;
        if (!Intrinsics.f(this.a, kaiVar.a)) {
            return false;
        }
        long j = kaiVar.b;
        int i = vz4.k;
        return l610.a(this.b, j) && Float.compare(this.c, kaiVar.c) == 0 && Float.compare(this.d, kaiVar.d) == 0 && l610.a(this.e, kaiVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.e) + h18.b(h18.b(u.b(iHashCode, 31, this.b), this.c, 31), this.d, 31);
    }

    public final String toString() {
        String strI = vz4.i(this.b);
        String strI2 = vz4.i(this.e);
        StringBuilder sb = new StringBuilder("Resolved(pointIndices=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(strI);
        sb.append(", strokeWidthPx=");
        sb.append(this.c);
        sb.append(", borderWidthPx=");
        sb.append(this.d);
        sb.append(", borderColor=");
        return u.p(sb, strI2, ")");
    }
}
