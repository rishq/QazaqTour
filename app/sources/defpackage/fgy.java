package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fgy {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public fgy(String str, int i, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgy)) {
            return false;
        }
        fgy fgyVar = (fgy) obj;
        return Intrinsics.f(this.a, fgyVar.a) && Intrinsics.f(this.b, fgyVar.b) && this.c == fgyVar.c && Intrinsics.f(this.d, fgyVar.d);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TerrainCondition(title=", this.a, ", description=", this.b, ", currentTemperature=");
        sbW.append(this.c);
        sbW.append(", reviewDescription=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
