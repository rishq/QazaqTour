package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class quo extends xuo {
    public final String a;
    public final String b;
    public final String c;
    public final u8v d;

    public quo(String str, String str2, String str3, u8v u8vVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof quo)) {
            return false;
        }
        quo quoVar = (quo) obj;
        return this.a.equals(quoVar.a) && this.b.equals(quoVar.b) && this.c.equals(quoVar.c) && Intrinsics.f(this.d, quoVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        u8v u8vVar = this.d;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        String strA = a9v.a(this.c);
        StringBuilder sbW = rr4.w("OnePercentForThePlanetCard(title=", this.a, ", subtitle=", this.b, ", sectionId=");
        sbW.append(strA);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
