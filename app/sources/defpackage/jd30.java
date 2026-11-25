package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jd30 implements od30 {
    public final String a;
    public final qiw b;
    public final sc30 c;
    public final String d;
    public final String e;
    public final String f;

    public jd30(String str, qiw qiwVar, sc30 sc30Var, String str2, String str3, String str4) {
        str.getClass();
        this.a = str;
        this.b = qiwVar;
        this.c = sc30Var;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd30)) {
            return false;
        }
        jd30 jd30Var = (jd30) obj;
        return Intrinsics.f(this.a, jd30Var.a) && this.b.equals(jd30Var.b) && this.c.equals(jd30Var.c) && Intrinsics.f(this.d, jd30Var.d) && Intrinsics.f(this.e, jd30Var.e) && Intrinsics.f(this.f, jd30Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String strQ = ghj.Q(this.a);
        StringBuilder sb = new StringBuilder("Illustrated(id=");
        sb.append(strQ);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", illustration=");
        sb.append(this.c);
        sb.append(", eyebrow=");
        sb.append(this.d);
        sb.append(", headline=");
        return rr4.r(sb, this.e, ", body=", this.f, ")");
    }
}
