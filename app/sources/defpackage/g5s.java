package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g5s {
    public final String a;
    public final String b;
    public final String c;
    public final yku d;
    public final h5s e;

    public g5s(String str, String str2, String str3, yku ykuVar, h5s h5sVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ykuVar;
        this.e = h5sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5s)) {
            return false;
        }
        g5s g5sVar = (g5s) obj;
        return this.a.equals(g5sVar.a) && Intrinsics.f(this.b, g5sVar.b) && Intrinsics.f(this.c, g5sVar.c) && this.d.equals(g5sVar.d) && Intrinsics.f(this.e, g5sVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        h5s h5sVar = this.e;
        return iHashCode3 + (h5sVar != null ? h5sVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RecommendedList(title=", this.a, ", subtitle=", this.b, ", imageUrl=");
        sbW.append(this.c);
        sbW.append(", clickAction=");
        sbW.append(this.d);
        sbW.append(", eventProperties=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
