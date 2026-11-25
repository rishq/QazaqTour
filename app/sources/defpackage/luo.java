package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class luo extends xuo {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final u8v e;

    public luo(String str, String str2, ArrayList arrayList, String str3, u8v u8vVar) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof luo)) {
            return false;
        }
        luo luoVar = (luo) obj;
        return this.a.equals(luoVar.a) && Intrinsics.f(this.b, luoVar.b) && this.c.equals(luoVar.c) && this.d.equals(luoVar.d) && Intrinsics.f(this.e, luoVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = fbu.a(jwo.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d);
        u8v u8vVar = this.e;
        return iA + (u8vVar != null ? u8vVar.hashCode() : 0);
    }

    public final String toString() {
        String strA = a9v.a(this.d);
        StringBuilder sbW = rr4.w("ChallengeCarousel(title=", this.a, ", backgroundColor=", this.b, ", cards=");
        sbW.append(this.c);
        sbW.append(", sectionId=");
        sbW.append(strA);
        sbW.append(", eventProperties=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
