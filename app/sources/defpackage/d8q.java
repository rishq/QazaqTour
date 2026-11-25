package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d8q {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final np4 e;
    public final p3h f;

    public d8q(String str, String str2, long j, String str3, np4 np4Var, p3h p3hVar) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = np4Var;
        this.f = p3hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d8q) {
            d8q d8qVar = (d8q) obj;
            if (this.a.equals(d8qVar.a) && Intrinsics.f(this.b, d8qVar.b) && this.c == d8qVar.c && Intrinsics.f(this.d, d8qVar.d) && this.e.equals(d8qVar.e) && Intrinsics.f(this.f, d8qVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = u.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iB + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        p3h p3hVar = this.f;
        return iHashCode2 + (p3hVar != null ? p3hVar.hashCode() : 0);
    }

    public final String toString() {
        String strJ = d6e.j(this.c, "PhotoRemoteId(value=", ")");
        StringBuilder sbW = rr4.w("PhotoHighlight(title=", this.a, ", subtitle=", this.b, ", photoId=");
        rr4.B(sbW, strJ, ", thumbHash=", this.d, ", clickAction=");
        sbW.append(this.e);
        sbW.append(", eventProperties=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
