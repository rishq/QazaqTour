package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n7n implements q7n, p7n {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final f7n d;
    public final String e;
    public final m7n f;
    public final String g;
    public final String h;
    public final mr10 i;

    public n7n(f7n f7nVar, m7n m7nVar, mr10 mr10Var, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = f7nVar;
        this.e = str2;
        this.f = m7nVar;
        this.g = str3;
        this.h = str4;
        this.i = mr10Var;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.g;
    }

    @Override // defpackage.r7n
    public final String c() {
        throw null;
    }

    @Override // defpackage.p7n
    public final q7n d(lr10 lr10Var) {
        return new n7n(this.d, this.f, lr10Var, this.a, this.e, this.g, this.h, this.b, this.c);
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7n)) {
            return false;
        }
        n7n n7nVar = (n7n) obj;
        return this.a.equals(n7nVar.a) && this.b == n7nVar.b && this.c == n7nVar.c && Intrinsics.f(this.d, n7nVar.d) && this.e.equals(n7nVar.e) && Intrinsics.f(this.f, n7nVar.f) && this.g.equals(n7nVar.g) && this.h.equals(n7nVar.h) && this.i.equals(n7nVar.i);
    }

    @Override // defpackage.p7n
    public final mr10 f() {
        return this.i;
    }

    @Override // defpackage.p7n
    public final Long g() {
        nx10 nx10Var;
        mr10 mr10Var = this.i;
        lr10 lr10Var = mr10Var instanceof lr10 ? (lr10) mr10Var : null;
        if (lr10Var == null || (nx10Var = lr10Var.b) == null) {
            return null;
        }
        return Long.valueOf(nx10Var.a);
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
        int iA = fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.e);
        m7n m7nVar = this.f;
        return this.i.hashCode() + fbu.a(fbu.a((iA + (m7nVar != null ? cq10.m393hashCodeimpl(m7nVar.a) : 0)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "NewFollower(id=", uzs.a(this.a), ", isRead=", ", isSeen=");
        sbR.append(this.c);
        sbR.append(", markAsReadLink=");
        sbR.append(this.d);
        sbR.append(", title=");
        sbR.append(this.e);
        sbR.append(", viewConnectionsLink=");
        sbR.append(this.f);
        sbR.append(", timestamp=");
        rr4.B(sbR, this.g, ", timestampMessage=", this.h, ", userConnection=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
