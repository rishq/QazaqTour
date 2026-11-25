package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i020 implements j020 {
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
    public final List k;
    public final long l;

    public i020(long j, long j2, long j3, String str, String str2, s320 s320Var, int i, a aVar, boolean z, long j4, List list, long j5) {
        str.getClass();
        s320Var.getClass();
        aVar.getClass();
        list.getClass();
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
        this.k = list;
        this.l = j5;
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
        return this.l;
    }

    @Override // defpackage.j020
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i020)) {
            return false;
        }
        i020 i020Var = (i020) obj;
        if (!l220.b(this.a, i020Var.a) || !j220.b(this.b, i020Var.b) || !h0t.a(this.c, i020Var.c) || !Intrinsics.f(this.d, i020Var.d) || !this.e.equals(i020Var.e) || this.f != i020Var.f || this.g != i020Var.g || !Intrinsics.f(this.h, i020Var.h) || this.i != i020Var.i || !h0t.a(this.j, i020Var.j) || !Intrinsics.f(this.k, i020Var.k)) {
            return false;
        }
        long j = i020Var.l;
        int i = xty.b;
        return wu9.d(this.l, j);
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
        int iB = fbu.b(u.b(jg3.b((this.h.hashCode() + d6e.a(this.g, (this.f.hashCode() + fbu.a(fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31)) * 31, 31, this.i), 31, this.j), 31, this.k);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.l) + iB;
    }

    public final String toString() {
        String strD = l220.d(this.a);
        String strC = j220.c(this.b);
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.j);
        String strB = xty.b(this.l);
        StringBuilder sbW = rr4.w("WithItems(remoteId=", strD, ", localId=", strC, ", userRemoteId=");
        rr4.B(sbW, strValueOf, ", name=", this.d, ", description=");
        sbW.append(this.e);
        sbW.append(", type=");
        sbW.append(this.f);
        sbW.append(", order=");
        sbW.append(this.g);
        sbW.append(", privacyLevel=");
        sbW.append(this.h);
        sbW.append(", isCollaborative=");
        jg3.n(", ownerRemoteId=", strValueOf2, ", items=", sbW, this.i);
        sbW.append(this.k);
        sbW.append(", updatedAt=");
        sbW.append(strB);
        sbW.append(")");
        return sbW.toString();
    }
}
