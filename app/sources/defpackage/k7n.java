package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k7n implements q7n {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final f7n d;
    public final String e;
    public final String f;
    public final String g;
    public final m7n h;
    public final wq10 i;

    public k7n(String str, boolean z, boolean z2, f7n f7nVar, String str2, String str3, String str4, m7n m7nVar, wq10 wq10Var) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = f7nVar;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = m7nVar;
        this.i = wq10Var;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.f;
    }

    @Override // defpackage.r7n
    public final String c() {
        throw null;
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7n)) {
            return false;
        }
        k7n k7nVar = (k7n) obj;
        return this.a.equals(k7nVar.a) && this.b == k7nVar.b && this.c == k7nVar.c && Intrinsics.f(this.d, k7nVar.d) && this.e.equals(k7nVar.e) && this.f.equals(k7nVar.f) && this.g.equals(k7nVar.g) && Intrinsics.f(this.h, k7nVar.h) && this.i.equals(k7nVar.i);
    }

    @Override // defpackage.r7n
    public final String getTitle() {
        return this.e;
    }

    @Override // defpackage.r7n
    public final boolean h() {
        return this.b;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        f7n f7nVar = this.d;
        int iA = fbu.a(fbu.a(fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        m7n m7nVar = this.h;
        return this.i.hashCode() + ((iA + (m7nVar != null ? cq10.m393hashCodeimpl(m7nVar.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "AcceptedFollowRequest(id=", uzs.a(this.a), ", isRead=", ", isSeen=");
        sbR.append(this.c);
        sbR.append(", markAsReadLink=");
        sbR.append(this.d);
        sbR.append(", title=");
        rr4.B(sbR, this.e, ", timestamp=", this.f, ", timestampMessage=");
        sbR.append(this.g);
        sbR.append(", viewConnectionsLink=");
        sbR.append(this.h);
        sbR.append(", user=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
