package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class di6 {
    public final String a;
    public final String b;
    public final String c;
    public final ci6 d;
    public final double e;

    public di6(String str, String str2, String str3, ci6 ci6Var, double d) {
        ci6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ci6Var;
        this.e = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di6)) {
            return false;
        }
        di6 di6Var = (di6) obj;
        return this.a.equals(di6Var.a) && this.b.equals(di6Var.b) && Intrinsics.f(this.c, di6Var.c) && this.d == di6Var.d && Double.compare(this.e, di6Var.e) == 0;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Double.hashCode(this.e) + ((this.d.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ContentSubsection(title=", this.a, ", analyticsTitle=", this.b, ", content=");
        sbW.append(this.c);
        sbW.append(", illustration=");
        sbW.append(this.d);
        sbW.append(", order=");
        return d6e.f(this.e, ")", sbW);
    }
}
