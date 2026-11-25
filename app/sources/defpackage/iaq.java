package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iaq {
    public final long a;
    public final y5q b;
    public final String c;
    public final String d;
    public final sxo e;

    public iaq(long j, y5q y5qVar, String str, String str2, sxo sxoVar) {
        this.a = j;
        this.b = y5qVar;
        this.c = str;
        this.d = str2;
        this.e = sxoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iaq) {
            iaq iaqVar = (iaq) obj;
            if (this.a == iaqVar.a && Intrinsics.f(this.b, iaqVar.b) && Intrinsics.f(this.c, iaqVar.c) && this.d.equals(iaqVar.d) && this.e.equals(iaqVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        y5q y5qVar = this.b;
        int iHashCode2 = (iHashCode + (y5qVar == null ? 0 : y5qVar.hashCode())) * 31;
        String str = this.c;
        return this.e.hashCode() + fbu.a((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "PhotoRemoteId(value=", ")");
        StringBuilder sb = new StringBuilder("PhotoStoryFrame(photoId=");
        sb.append(strJ);
        sb.append(", author=");
        sb.append(this.b);
        sb.append(", thumbHash=");
        rr4.B(sb, this.c, ", attribution=", this.d, ", trail=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
