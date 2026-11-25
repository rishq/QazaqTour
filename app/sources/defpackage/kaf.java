package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kaf implements yaf {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;

    public kaf(String str, String str2, String str3, String str4, Integer num) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public static kaf a(kaf kafVar, String str, Integer num, String str2, int i) {
        if ((i & 2) != 0) {
            num = kafVar.b;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            str2 = kafVar.c;
        }
        String str3 = kafVar.d;
        String str4 = kafVar.e;
        str.getClass();
        str4.getClass();
        return new kaf(str, str2, str3, str4, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kaf)) {
            return false;
        }
        kaf kafVar = (kaf) obj;
        return Intrinsics.f(this.a, kafVar.a) && Intrinsics.f(this.b, kafVar.b) && Intrinsics.f(this.c, kafVar.c) && Intrinsics.f(this.d, kafVar.d) && Intrinsics.f(this.e, kafVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideContentSectionLinkClicked(sectionType=");
        sb.append(this.a);
        sb.append(", contentSectionIndex=");
        sb.append(this.b);
        sb.append(", contentSectionTitleSource=");
        rr4.B(sb, this.c, ", clickedText=", this.d, ", url=");
        return u.p(sb, this.e, ")");
    }

    public /* synthetic */ kaf(String str, String str2, String str3, int i) {
        this((i & 1) != 0 ? "" : str, null, str2, str3, null);
    }
}
