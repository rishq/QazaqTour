package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x9r {
    public final String a;
    public final String b;
    public final Double c;
    public final String d;

    public x9r(String str, String str2, Double d, String str3) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9r)) {
            return false;
        }
        x9r x9rVar = (x9r) obj;
        return Intrinsics.f(this.a, x9rVar.a) && Intrinsics.f(this.b, x9rVar.b) && Intrinsics.f(this.c, x9rVar.c) && this.d.equals(x9rVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.c;
        return this.d.hashCode() + ((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PrivateLandFeatureProperties(landUse=", this.a, ", address=", this.b, ", areaAcres=");
        sbW.append(this.c);
        sbW.append(", coordinates=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
