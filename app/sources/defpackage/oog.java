package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oog {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final List e;
    public final ld4 f;
    public final String g;
    public final zog h;
    public final String i;
    public final String j;

    public oog(String str, String str2, String str3, ArrayList arrayList, List list, ld4 ld4Var, String str4, zog zogVar, String str5, String str6) {
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = list;
        this.f = ld4Var;
        this.g = str4;
        this.h = zogVar;
        this.i = str5;
        this.j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oog)) {
            return false;
        }
        oog oogVar = (oog) obj;
        return Intrinsics.f(this.a, oogVar.a) && Intrinsics.f(this.b, oogVar.b) && Intrinsics.f(this.c, oogVar.c) && this.d.equals(oogVar.d) && Intrinsics.f(this.e, oogVar.e) && Intrinsics.f(this.f, oogVar.f) && Intrinsics.f(this.g, oogVar.g) && Intrinsics.f(this.h, oogVar.h) && Intrinsics.f(this.i, oogVar.i) && Intrinsics.f(this.j, oogVar.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iB = fbu.b(jwo.c(this.d, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.e);
        ld4 ld4Var = this.f;
        int iHashCode3 = (iB + (ld4Var == null ? 0 : ld4Var.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zog zogVar = this.h;
        int iHashCode5 = (iHashCode4 + (zogVar == null ? 0 : zogVar.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("InspirationalContent(heroImageUrl=", this.a, ", heroBadgeUrl=", this.b, ", heroVideoUrl=");
        sbW.append(this.c);
        sbW.append(", sections=");
        sbW.append(this.d);
        sbW.append(", listIds=");
        sbW.append(this.e);
        sbW.append(", challenge=");
        sbW.append(this.f);
        sbW.append(", shareUrl=");
        sbW.append(this.g);
        sbW.append(", eventProperties=");
        sbW.append(this.h);
        sbW.append(", title=");
        return rr4.r(sbW, this.i, ", moreInfoHtml=", this.j, ")");
    }
}
