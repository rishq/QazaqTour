package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ca4 {
    public final String a;
    public final String b;
    public final String c;
    public final np4 d;
    public final p3h e;

    public ca4(String str, String str2, String str3, np4 np4Var, p3h p3hVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = np4Var;
        this.e = p3hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca4)) {
            return false;
        }
        ca4 ca4Var = (ca4) obj;
        return this.a.equals(ca4Var.a) && Intrinsics.f(this.b, ca4Var.b) && Intrinsics.f(this.c, ca4Var.c) && this.d.equals(ca4Var.d) && Intrinsics.f(this.e, ca4Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        p3h p3hVar = this.e;
        return iHashCode3 + (p3hVar != null ? p3hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CardItem(title=", this.a, ", subtitle=", this.b, ", imageUrl=");
        sbW.append(this.c);
        sbW.append(", clickAction=");
        sbW.append(this.d);
        sbW.append(", eventProperties=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
