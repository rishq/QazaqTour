package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class agj {
    public final long a;
    public final mon b;
    public final String c;
    public final String d;
    public final String e;
    public final pun f;

    public agj(long j, mon monVar, String str, String str2, String str3, pun punVar) {
        this.a = j;
        this.b = monVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = punVar;
    }

    public final boolean a() {
        return this.b == null || this.f == pun.PENDING;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agj)) {
            return false;
        }
        agj agjVar = (agj) obj;
        return this.a == agjVar.a && Intrinsics.f(this.b, agjVar.b) && Intrinsics.f(this.c, agjVar.c) && Intrinsics.f(this.d, agjVar.d) && Intrinsics.f(this.e, agjVar.e) && this.f == agjVar.f;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mon monVar = this.b;
        int iHashCode2 = (iHashCode + (monVar == null ? 0 : Long.hashCode(monVar.a))) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iA = fbu.a((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        pun punVar = this.f;
        return iA + (punVar != null ? punVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogbookItemData(observationLocalId=");
        sb.append(this.a);
        sb.append(", observationCanonicalId=");
        sb.append(this.b);
        rr4.B(sb, ", name=", this.c, ", date=", this.d);
        sb.append(", imageFilePath=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
