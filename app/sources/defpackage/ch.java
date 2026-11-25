package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ch {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final bh g;

    public ch(long j, String str, String str2, String str3, String str4, boolean z, bh bhVar) {
        d6e.z(str, str2, str3, str4);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = bhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch)) {
            return false;
        }
        ch chVar = (ch) obj;
        return q30.a(this.a, chVar.a) && Intrinsics.f(this.b, chVar.b) && Intrinsics.f(this.c, chVar.c) && Intrinsics.f(this.d, chVar.d) && Intrinsics.f(this.e, chVar.e) && this.f == chVar.f && this.g.equals(chVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b(fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ActivityChallenge(id=", q30.b(this.a), ", uid=", uf30.I(this.b), ", logoUrl=");
        rr4.B(sbW, this.c, ", title=", this.d, ", description=");
        hza.j(this.e, ", isCompleted=", ", progress=", sbW, this.f);
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
