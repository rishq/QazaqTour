package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dv00 {
    public final String a;
    public final String b;
    public final String c;
    public final tfg d;
    public final tfg e;

    public dv00(String str, String str2, String str3, tfg tfgVar, tfg tfgVar2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tfgVar;
        this.e = tfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv00)) {
            return false;
        }
        dv00 dv00Var = (dv00) obj;
        return Intrinsics.f(this.a, dv00Var.a) && Intrinsics.f(this.b, dv00Var.b) && Intrinsics.f(this.c, dv00Var.c) && this.d.equals(dv00Var.d) && this.e.equals(dv00Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.e.b.hashCode() + fbu.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.d.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TripAssistantResultContentViewState(tripName=", this.a, ", location=", this.b, ", summary=");
        sbW.append(this.c);
        sbW.append(", days=");
        sbW.append(this.d);
        sbW.append(", tips=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
