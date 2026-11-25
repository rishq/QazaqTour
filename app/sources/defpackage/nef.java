package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nef {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final double f;
    public final List g;

    public nef(long j, String str, String str2, String str3, String str4, double d, List list) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nef)) {
            return false;
        }
        nef nefVar = (nef) obj;
        return this.a == nefVar.a && Intrinsics.f(this.b, nefVar.b) && Intrinsics.f(this.c, nefVar.c) && this.d.equals(nefVar.d) && Intrinsics.f(this.e, nefVar.e) && Double.compare(this.f, nefVar.f) == 0 && Intrinsics.f(this.g, nefVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.a(this.f, fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        String strB = d6e.B("BaseParkPhotoUrl(value=", this.e, ")");
        StringBuilder sbS = rr4.s(this.a, "GuidesLandingPageParkSection(id=", ", name=", this.b);
        rr4.B(sbS, ", stateName=", this.c, ", parkType=", this.d);
        cy3.s(sbS, ", basePhotoUrl=", strB, ", popularity=");
        sbS.append(this.f);
        sbS.append(", parkGuides=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
