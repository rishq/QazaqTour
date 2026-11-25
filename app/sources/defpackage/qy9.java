package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qy9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    public qy9(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
    }

    public static qy9 a(qy9 qy9Var, String str, String str2, String str3, String str4, String str5, int i) {
        if ((i & 1) != 0) {
            str = qy9Var.a;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = qy9Var.b;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = qy9Var.c;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = qy9Var.d;
        }
        String str9 = str4;
        boolean z = qy9Var.e;
        String str10 = qy9Var.f;
        if ((i & 64) != 0) {
            str5 = qy9Var.g;
        }
        qy9Var.getClass();
        str6.getClass();
        str7.getClass();
        return new qy9(str6, str7, str8, str9, str10, str5, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy9)) {
            return false;
        }
        qy9 qy9Var = (qy9) obj;
        return this.a.equals(qy9Var.a) && this.b.equals(qy9Var.b) && Intrinsics.f(this.c, qy9Var.c) && Intrinsics.f(this.d, qy9Var.d) && this.e == qy9Var.e && this.f.equals(qy9Var.f) && Intrinsics.f(this.g, qy9Var.g);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iA2 = fbu.a(jg3.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e), 31, this.f);
        String str3 = this.g;
        return iA2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("State(name=", this.a, ", jsonText=", this.b, ", nameError=");
        rr4.B(sbW, this.c, ", jsonError=", this.d, ", isEditing=");
        jg3.n(", title=", this.f, ", initError=", sbW, this.e);
        return u.p(sbW, this.g, ")");
    }
}
