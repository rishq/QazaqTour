package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m020 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;
    public final String g;
    public final s320 h;
    public final boolean i;
    public final Integer j;
    public final a k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final long o;

    public m020(long j, long j2, String str, String str2, long j3, String str3, String str4, s320 s320Var, boolean z, Integer num, a aVar, boolean z2, boolean z3, boolean z4, long j4) {
        str3.getClass();
        s320Var.getClass();
        aVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = j3;
        this.f = str3;
        this.g = str4;
        this.h = s320Var;
        this.i = z;
        this.j = num;
        this.k = aVar;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = j4;
    }

    public final g020 a() {
        String str = this.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        Integer num = this.j;
        return new g020(this.b, this.a, this.e, this.f, str2, this.h, num != null ? num.intValue() : 0, this.k, this.l, this.o, uhj.z(this.d), 0);
    }

    public final i020 b(List list) {
        list.getClass();
        String str = this.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        Integer num = this.j;
        return new i020(this.b, this.a, this.e, this.f, str2, this.h, num != null ? num.intValue() : 0, this.k, this.l, this.o, list, uhj.z(this.d));
    }

    public final fy10 c() {
        fy10.b bVar;
        fy10 fy10Var = new fy10();
        fy10Var.setLocalId(this.a);
        fy10Var.setRemoteId(this.b);
        fy10Var.setMetadata(new i2l(this.c, this.d, null, null, null, 28, null));
        fy10Var.setUserId(this.e);
        fy10Var.setName(this.f);
        fy10Var.setDescription(this.g);
        s320 s320Var = this.h;
        s320Var.getClass();
        int i = k020.b[s320Var.ordinal()];
        if (i == 1) {
            bVar = fy10.b.USER_BUILT_IN;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            bVar = fy10.b.USER_CUSTOM;
        }
        fy10Var.setType(bVar);
        fy10Var.setNeedsReorder(this.i);
        fy10Var.setOrder(this.j);
        fy10Var.setPrivacyLevel(this.k);
        fy10Var.setCollaborative(this.l);
        fy10Var.setMarkedForSync(this.m);
        fy10Var.setMarkedForDeletion(this.n);
        fy10Var.setOwnerId(this.o);
        return fy10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m020)) {
            return false;
        }
        m020 m020Var = (m020) obj;
        return this.a == m020Var.a && this.b == m020Var.b && Intrinsics.f(this.c, m020Var.c) && Intrinsics.f(this.d, m020Var.d) && this.e == m020Var.e && Intrinsics.f(this.f, m020Var.f) && Intrinsics.f(this.g, m020Var.g) && this.h == m020Var.h && this.i == m020Var.i && Intrinsics.f(this.j, m020Var.j) && Intrinsics.f(this.k, m020Var.k) && this.l == m020Var.l && this.m == m020Var.m && this.n == m020Var.n && this.o == m020Var.o;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iA = fbu.a(u.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e), 31, this.f);
        String str3 = this.g;
        int iB2 = jg3.b((this.h.hashCode() + ((iA + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31, this.i);
        Integer num = this.j;
        return Long.hashCode(this.o) + jg3.b(jg3.b(jg3.b((this.k.hashCode() + ((iB2 + (num != null ? num.hashCode() : 0)) * 31)) * 31, 31, this.l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "UserListEntity(id=", ", remoteId=");
        jg3.j(this.b, ", createdAt=", this.c, sbP);
        cy3.s(sbP, ", updatedAt=", this.d, ", userRemoteId=");
        jg3.j(this.e, ", name=", this.f, sbP);
        sbP.append(", description=");
        sbP.append(this.g);
        sbP.append(", type=");
        sbP.append(this.h);
        sbP.append(", needsReorder=");
        sbP.append(this.i);
        sbP.append(", sortOrder=");
        sbP.append(this.j);
        sbP.append(", privacyLevel=");
        sbP.append(this.k);
        sbP.append(", isCollaborative=");
        sbP.append(this.l);
        hza.k(", markedForSync=", ", markedForDeletion=", sbP, this.m, this.n);
        return hza.c(this.o, ", ownerId=", ")", sbP);
    }
}
