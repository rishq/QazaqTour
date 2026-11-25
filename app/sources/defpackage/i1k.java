package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i1k {
    public final long a;
    public final String b;
    public final long c;
    public Integer d;
    public Float e;

    public i1k(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final Float a() {
        Float f = this.e;
        return Float.valueOf(f != null ? f.floatValue() : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1k)) {
            return false;
        }
        i1k i1kVar = (i1k) obj;
        return this.a == i1kVar.a && Intrinsics.f(this.b, i1kVar.b) && this.c == i1kVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        Float fA = a();
        Integer num = this.d;
        StringBuilder sbS = rr4.s(this.c, "mapLayerDownloadLocalId: ", ", ", this.b);
        sbS.append(", ");
        sbS.append(fA);
        sbS.append(" complete, ");
        sbS.append(num);
        return sbS.toString();
    }
}
