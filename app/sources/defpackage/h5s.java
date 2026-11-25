package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5s {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;

    public h5s(String str, Long l, String str2, String str3, String str4, Long l2) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5s)) {
            return false;
        }
        h5s h5sVar = (h5s) obj;
        return Intrinsics.f(this.a, h5sVar.a) && Intrinsics.f(this.b, h5sVar.b) && Intrinsics.f(this.c, h5sVar.c) && Intrinsics.f(this.d, h5sVar.d) && Intrinsics.f(this.e, h5sVar.e) && Intrinsics.f(this.f, h5sVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.f;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("RecommendedListEventProperties(sectionType=", this.a, ", sectionIndex=", this.b, ", detailedSectionType=");
        rr4.B(sbH, this.c, ", itemType=", this.d, ", itemSlug=");
        sbH.append(this.e);
        sbH.append(", itemIndex=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
