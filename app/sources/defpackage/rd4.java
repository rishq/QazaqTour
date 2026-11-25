package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rd4 {
    public final ld4 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final lyw g;
    public final np4 h;
    public final np4 i;
    public final p3h j;

    public rd4(ld4 ld4Var, String str, String str2, String str3, String str4, String str5, lyw lywVar, np4 np4Var, np4 np4Var2, p3h p3hVar) {
        this.a = ld4Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = lywVar;
        this.h = np4Var;
        this.i = np4Var2;
        this.j = p3hVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof rd4) {
                rd4 rd4Var = (rd4) obj;
                if (this.a.equals(rd4Var.a) && this.b.equals(rd4Var.b) && Intrinsics.f(this.c, rd4Var.c) && Intrinsics.f(this.d, rd4Var.d) && Intrinsics.f(this.e, rd4Var.e)) {
                    String str = rd4Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (zEquals && Intrinsics.f(this.g, rd4Var.g) && this.h.equals(rd4Var.h) && Intrinsics.f(this.i, rd4Var.i) && Intrinsics.f(this.j, rd4Var.j)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        lyw lywVar = this.g;
        int iHashCode5 = (this.h.hashCode() + ((iHashCode4 + (lywVar == null ? 0 : lywVar.hashCode())) * 31)) * 31;
        np4 np4Var = this.i;
        int iHashCode6 = (iHashCode5 + (np4Var == null ? 0 : np4Var.hashCode())) * 31;
        p3h p3hVar = this.j;
        return iHashCode6 + (p3hVar != null ? p3hVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f;
        String strR = str == null ? "null" : e250.R(str);
        StringBuilder sb = new StringBuilder("ChallengeCard(challenge=");
        sb.append(this.a);
        sb.append(", ctaTitle=");
        sb.append(this.b);
        sb.append(", badgeLabel=");
        rr4.B(sb, this.c, ", backgroundColor=", this.d, ", darkModeBackgroundColor=");
        rr4.B(sb, this.e, ", backgroundImageUrl=", strR, ", sponsor=");
        sb.append(this.g);
        sb.append(", clickAction=");
        sb.append(this.h);
        sb.append(", backgroundClickAction=");
        sb.append(this.i);
        sb.append(", eventProperties=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
