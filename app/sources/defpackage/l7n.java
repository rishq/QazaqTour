package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l7n implements q7n, p7n {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final f7n d;
    public final String e;
    public final String f;
    public final String g;
    public final m7n h;
    public final mr10 i;

    public l7n(f7n f7nVar, m7n m7nVar, mr10 mr10Var, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = f7nVar;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = m7nVar;
        this.i = mr10Var;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.f;
    }

    @Override // defpackage.r7n
    public final String c() {
        throw null;
    }

    @Override // defpackage.p7n
    public final q7n d(lr10 lr10Var) {
        return new l7n(this.d, this.h, lr10Var, this.a, this.e, this.f, this.g, this.b, this.c);
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7n)) {
            return false;
        }
        l7n l7nVar = (l7n) obj;
        return this.a.equals(l7nVar.a) && this.b == l7nVar.b && this.c == l7nVar.c && Intrinsics.f(this.d, l7nVar.d) && this.e.equals(l7nVar.e) && this.f.equals(l7nVar.f) && this.g.equals(l7nVar.g) && Intrinsics.f(this.h, l7nVar.h) && this.i.equals(l7nVar.i);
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
        int iA = fbu.a(fbu.a(fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        m7n m7nVar = this.h;
        return this.i.hashCode() + ((iA + (m7nVar != null ? cq10.m393hashCodeimpl(m7nVar.a) : 0)) * 31);
    }

    public final hr10 i() {
        hr10 hr10VarZ;
        mr10 mr10Var = this.i;
        boolean z = mr10Var instanceof lr10;
        lr10 lr10Var = z ? (lr10) mr10Var : null;
        if (lr10Var != null && (hr10VarZ = a3j.z(lr10Var)) != null) {
            return hr10VarZ;
        }
        lr10 lr10Var2 = z ? (lr10) mr10Var : null;
        if (lr10Var2 != null) {
            return a3j.y(lr10Var2);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "FollowRequest(id=", uzs.a(this.a), ", isRead=", ", isSeen=");
        sbR.append(this.c);
        sbR.append(", markAsReadLink=");
        sbR.append(this.d);
        sbR.append(", title=");
        rr4.B(sbR, this.e, ", timestamp=", this.f, ", timestampMessage=");
        sbR.append(this.g);
        sbR.append(", viewConnectionsLink=");
        sbR.append(this.h);
        sbR.append(", userConnection=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
