package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qpa {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public qpa(long j, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpa)) {
            return false;
        }
        qpa qpaVar = (qpa) obj;
        return this.a == qpaVar.a && Intrinsics.f(this.b, qpaVar.b) && Intrinsics.f(this.c, qpaVar.c) && Intrinsics.f(this.d, qpaVar.d) && Intrinsics.f(this.e, qpaVar.e) && Intrinsics.f(this.f, qpaVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityArea(areaId=", ", name=", this.b);
        rr4.B(sbS, ", mapboxDownloadRegionKey=", this.c, ", areaBoundaryGeometry=", this.d);
        rr4.B(sbS, ", mapResolutionCategory=", this.e, ", layer=", this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
