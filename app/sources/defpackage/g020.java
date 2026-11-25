package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g020 implements j020 {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final String e;
    public final s320 f;
    public final int g;
    public final a h;
    public final boolean i;
    public final long j;
    public final long k;

    public g020(long j, long j2, long j3, String str, String str2, s320 s320Var, int i, a aVar, boolean z, long j4, long j5) {
        str.getClass();
        s320Var.getClass();
        aVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = s320Var;
        this.g = i;
        this.h = aVar;
        this.i = z;
        this.j = j4;
        this.k = j5;
    }

    @Override // defpackage.j020
    public final long a() {
        return this.c;
    }

    @Override // defpackage.j020
    public final long b() {
        return this.a;
    }

    @Override // defpackage.j020
    public final long c() {
        return this.j;
    }

    @Override // defpackage.j020
    public final long d() {
        return this.k;
    }

    @Override // defpackage.j020
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g020)) {
            return false;
        }
        g020 g020Var = (g020) obj;
        if (!l220.b(this.a, g020Var.a) || !j220.b(this.b, g020Var.b) || !h0t.a(this.c, g020Var.c) || !Intrinsics.f(this.d, g020Var.d) || !Intrinsics.f(this.e, g020Var.e) || this.f != g020Var.f || this.g != g020Var.g || !Intrinsics.f(this.h, g020Var.h) || this.i != g020Var.i || !h0t.a(this.j, g020Var.j)) {
            return false;
        }
        long j = g020Var.k;
        int i = xty.b;
        return wu9.d(this.k, j);
    }

    @Override // defpackage.j020
    public final a f() {
        return this.h;
    }

    @Override // defpackage.j020
    public final boolean g() {
        return this.i;
    }

    @Override // defpackage.j020
    public final String getDescription() {
        return this.e;
    }

    @Override // defpackage.j020
    public final String getName() {
        return this.d;
    }

    @Override // defpackage.j020
    public final int getOrder() {
        return this.g;
    }

    @Override // defpackage.j020
    public final s320 getType() {
        return this.f;
    }

    public final int hashCode() {
        int iB = u.b(jg3.b((this.h.hashCode() + d6e.a(this.g, (this.f.hashCode() + fbu.a(fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31)) * 31, 31, this.i), 31, this.j);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.k) + iB;
    }

    public final String toString() {
        String strD = l220.d(this.a);
        String strC = j220.c(this.b);
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.j);
        String strB = xty.b(this.k);
        StringBuilder sbW = rr4.w("Default(remoteId=", strD, ", localId=", strC, ", userRemoteId=");
        rr4.B(sbW, strValueOf, ", name=", this.d, ", description=");
        sbW.append(this.e);
        sbW.append(", type=");
        sbW.append(this.f);
        sbW.append(", order=");
        sbW.append(this.g);
        sbW.append(", privacyLevel=");
        sbW.append(this.h);
        sbW.append(", isCollaborative=");
        jg3.n(", ownerRemoteId=", strValueOf2, ", updatedAt=", sbW, this.i);
        return u.p(sbW, strB, ")");
    }

    public /* synthetic */ g020(long j, long j2, long j3, String str, String str2, s320 s320Var, int i, a aVar, boolean z, long j4, long j5, int i2) {
        this(j, j2, j3, str, str2, s320Var, i, aVar, z, j4, j5);
    }
}
