package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u320 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final s320 f;
    public final String g;
    public final boolean h;

    public u320(long j, long j2, String str, String str2, boolean z, s320 s320Var, String str3, boolean z2) {
        s320Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = s320Var;
        this.g = str3;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u320)) {
            return false;
        }
        u320 u320Var = (u320) obj;
        return l220.b(this.a, u320Var.a) && j220.b(this.b, u320Var.b) && this.c.equals(u320Var.c) && Intrinsics.f(this.d, u320Var.d) && this.e == u320Var.e && this.f == u320Var.f && this.g.equals(u320Var.g) && this.h == u320Var.h;
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.h) + fbu.a((this.f.hashCode() + jg3.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("UserListUiModel(remoteId=", l220.d(this.a), ", localId=", j220.c(this.b), ", title=");
        rr4.B(sbW, this.c, ", imageUrl=", this.d, ", selected=");
        sbW.append(this.e);
        sbW.append(", type=");
        sbW.append(this.f);
        sbW.append(", description=");
        sbW.append(this.g);
        sbW.append(", isCollaborative=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
