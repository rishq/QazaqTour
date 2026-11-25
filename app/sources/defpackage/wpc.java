package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wpc extends xpc {
    public final long b;
    public final String c;
    public final boolean d;
    public final String e;
    public final lr10 f;
    public final ey10 g;
    public final long h;
    public final String i;
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpc(long j, String str, boolean z, String str2, lr10 lr10Var, ey10 ey10Var, long j2, String str3, boolean z2) {
        super(j);
        str.getClass();
        ey10Var.getClass();
        str3.getClass();
        this.b = j;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = lr10Var;
        this.g = ey10Var;
        this.h = j2;
        this.i = str3;
        this.j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wpc)) {
            return false;
        }
        wpc wpcVar = (wpc) obj;
        return this.b == wpcVar.b && Intrinsics.f(this.c, wpcVar.c) && this.d == wpcVar.d && Intrinsics.f(this.e, wpcVar.e) && Intrinsics.f(this.f, wpcVar.f) && Intrinsics.f(this.g, wpcVar.g) && this.h == wpcVar.h && Intrinsics.f(this.i, wpcVar.i) && this.j == wpcVar.j;
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.a(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        lr10 lr10Var = this.f;
        return Boolean.hashCode(this.j) + fbu.a(u.b((this.g.hashCode() + ((iHashCode + (lr10Var != null ? lr10Var.hashCode() : 0)) * 31)) * 31, 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "UserInfoModel(id=", ", name=", this.c);
        sbS.append(", isPro=");
        sbS.append(this.d);
        sbS.append(", timestamp=");
        sbS.append(this.e);
        sbS.append(", connection=");
        sbS.append(this.f);
        sbS.append(", userInfoSuffix=");
        sbS.append(this.g);
        u.B(this.h, ", userRemoteId=", ", userThumbnailUrl=", sbS);
        sbS.append(this.i);
        sbS.append(", isSelfUser=");
        sbS.append(this.j);
        sbS.append(")");
        return sbS.toString();
    }
}
