package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ir10 {
    public static final ir10 e = new ir10("", "", "", 0.0d);
    public final String a;
    public final String b;
    public final String c;
    public final double d;

    public ir10(String str, String str2, String str3, double d) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir10)) {
            return false;
        }
        ir10 ir10Var = (ir10) obj;
        return Intrinsics.f(this.a, ir10Var.a) && this.b.equals(ir10Var.b) && Intrinsics.f(this.c, ir10Var.c) && Double.compare(this.d, ir10Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Reason(label=", this.a, ", shortLabel=", this.b, ", type=");
        sbW.append(this.c);
        sbW.append(", score=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
