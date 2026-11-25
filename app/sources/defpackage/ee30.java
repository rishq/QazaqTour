package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ee30 {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public ee30(String str, String str2, String str3, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee30)) {
            return false;
        }
        ee30 ee30Var = (ee30) obj;
        return Intrinsics.f(this.a, ee30Var.a) && Intrinsics.f(this.b, ee30Var.b) && Intrinsics.f(this.c, ee30Var.c) && this.d.equals(ee30Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.d.hashCode() + u.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, 5000L);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("YearInReviewSlides(id=", d6e.B("YearInReviewId(value=", this.a, ")"), ", gridTitle=", this.b, ", footer=");
        sbW.append(this.c);
        sbW.append(", slideDurationMs=5000, slides=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
