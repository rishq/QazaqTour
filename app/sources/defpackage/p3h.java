package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p3h {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;

    public p3h(String str, Long l, String str2, String str3, String str4, Long l2) {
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
        if (!(obj instanceof p3h)) {
            return false;
        }
        p3h p3hVar = (p3h) obj;
        return Intrinsics.f(this.a, p3hVar.a) && Intrinsics.f(this.b, p3hVar.b) && Intrinsics.f(this.c, p3hVar.c) && Intrinsics.f(this.d, p3hVar.d) && Intrinsics.f(this.e, p3hVar.e) && Intrinsics.f(this.f, p3hVar.f);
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
        StringBuilder sbH = hza.h("ItemEventProperties(sectionType=", this.a, ", sectionIndex=", this.b, ", detailedSectionType=");
        rr4.B(sbH, this.c, ", itemType=", this.d, ", itemSlug=");
        sbH.append(this.e);
        sbH.append(", itemIndex=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
