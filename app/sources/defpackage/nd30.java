package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nd30 implements od30 {
    public final String a;
    public final qiw b;
    public final String c;
    public final String d;
    public final String e;

    public nd30(String str, qiw qiwVar, String str2, String str3, String str4) {
        str.getClass();
        this.a = str;
        this.b = qiwVar;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd30)) {
            return false;
        }
        nd30 nd30Var = (nd30) obj;
        return Intrinsics.f(this.a, nd30Var.a) && this.b.equals(nd30Var.b) && Intrinsics.f(this.c, nd30Var.c) && Intrinsics.f(this.d, nd30Var.d) && Intrinsics.f(this.e, nd30Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String strQ = ghj.Q(this.a);
        StringBuilder sb = new StringBuilder("Statement(id=");
        sb.append(strQ);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        rr4.B(sb, this.c, ", headline=", this.d, ", body=");
        return u.p(sb, this.e, ")");
    }
}
