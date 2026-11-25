package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h020 implements j020 {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final String e;
    public final s320 f;
    public final int g;
    public final a h;
    public final boolean i;
    public final Map j;
    public final boolean k;
    public final long l;
    public final long m;

    public h020(long j, long j2, long j3, String str, String str2, s320 s320Var, int i, a aVar, boolean z, Map map, boolean z2, long j4, long j5) {
        str.getClass();
        s320Var.getClass();
        aVar.getClass();
        map.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = s320Var;
        this.g = i;
        this.h = aVar;
        this.i = z;
        this.j = map;
        this.k = z2;
        this.l = j4;
        this.m = j5;
    }

    public static h020 i(h020 h020Var, LinkedHashMap linkedHashMap, boolean z) {
        long j = h020Var.a;
        long j2 = h020Var.b;
        long j3 = h020Var.c;
        String str = h020Var.d;
        String str2 = h020Var.e;
        s320 s320Var = h020Var.f;
        int i = h020Var.g;
        a aVar = h020Var.h;
        boolean z2 = h020Var.i;
        long j4 = h020Var.l;
        long j5 = h020Var.m;
        str.getClass();
        s320Var.getClass();
        aVar.getClass();
        return new h020(j, j2, j3, str, str2, s320Var, i, aVar, z2, linkedHashMap, z, j4, j5);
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
        return this.m;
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
        if (!(obj instanceof h020)) {
            return false;
        }
        h020 h020Var = (h020) obj;
        if (!l220.b(this.a, h020Var.a) || !j220.b(this.b, h020Var.b) || !h0t.a(this.c, h020Var.c) || !Intrinsics.f(this.d, h020Var.d) || !this.e.equals(h020Var.e) || this.f != h020Var.f || this.g != h020Var.g || !Intrinsics.f(this.h, h020Var.h) || this.i != h020Var.i || !Intrinsics.f(this.j, h020Var.j) || this.k != h020Var.k) {
            return false;
        }
        long j = h020Var.l;
        int i = xty.b;
        return wu9.d(this.l, j) && h0t.a(this.m, h020Var.m);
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
        int iB = jg3.b(yjx.a(jg3.b((this.h.hashCode() + d6e.a(this.g, (this.f.hashCode() + fbu.a(fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31)) * 31, 31, this.i), 31, this.j), 31, this.k);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.m) + u.b(iB, 31, this.l);
    }

    public final String toString() {
        String strD = l220.d(this.a);
        String strC = j220.c(this.b);
        String strValueOf = String.valueOf(this.c);
        String strB = xty.b(this.l);
        String strValueOf2 = String.valueOf(this.m);
        StringBuilder sbW = rr4.w("WithContainsListItem(remoteId=", strD, ", localId=", strC, ", userRemoteId=");
        rr4.B(sbW, strValueOf, ", name=", this.d, ", description=");
        sbW.append(this.e);
        sbW.append(", type=");
        sbW.append(this.f);
        sbW.append(", order=");
        sbW.append(this.g);
        sbW.append(", privacyLevel=");
        sbW.append(this.h);
        sbW.append(", isCollaborative=");
        sbW.append(this.i);
        sbW.append(", itemCountBreakdown=");
        sbW.append(this.j);
        sbW.append(", containsListItem=");
        jg3.n(", updatedAt=", strB, ", ownerRemoteId=", sbW, this.k);
        return u.p(sbW, strValueOf2, ")");
    }
}
