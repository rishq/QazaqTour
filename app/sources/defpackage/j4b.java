package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j4b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;

    public j4b(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        d6e.z(str, str2, str3, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4b)) {
            return false;
        }
        j4b j4bVar = (j4b) obj;
        return Intrinsics.f(this.a, j4bVar.a) && Intrinsics.f(this.b, j4bVar.b) && Intrinsics.f(this.c, j4bVar.c) && Intrinsics.f(this.d, j4bVar.d) && Intrinsics.f(this.e, j4bVar.e) && this.f == j4bVar.f && Intrinsics.f(this.g, j4bVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iB = jg3.b(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
        String str2 = this.g;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HeaderInfo(displayName=", this.a, ", providerKey=", this.b, ", providerName=");
        rr4.B(sbW, this.c, ", evaluationMode=", this.d, ", clientDefault=");
        hza.j(this.e, ", hasOverride=", ", overrideKey=", sbW, this.f);
        return u.p(sbW, this.g, ")");
    }
}
