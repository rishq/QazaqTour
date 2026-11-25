package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z120 implements c220 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final dsj f;
    public final zrj g;
    public final MapIdentifier h;

    public z120(long j, long j2, long j3, long j4, boolean z, dsj dsjVar, zrj zrjVar, MapIdentifier mapIdentifier) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = dsjVar;
        this.g = zrjVar;
        this.h = mapIdentifier;
    }

    @Override // defpackage.c220
    public final MapIdentifier b() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z120)) {
            return false;
        }
        z120 z120Var = (z120) obj;
        if (!b120.a(this.a, z120Var.a)) {
            return false;
        }
        long j = z120Var.b;
        int i = xty.b;
        return wu9.d(this.b, j) && j120.a(this.c, z120Var.c) && f40.a(this.d, z120Var.d) && this.e == z120Var.e && this.f.equals(z120Var.f) && this.g.equals(z120Var.g) && this.h.equals(z120Var.h);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + jg3.b(u.b(u.b(u.b(iHashCode, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31)) * 31);
    }

    public final String toString() {
        String strB = b120.b(this.a);
        String strB2 = xty.b(this.b);
        String strB3 = j120.b(this.c);
        String strB4 = f40.b(this.d);
        StringBuilder sbW = rr4.w("Map(remoteId=", strB, ", createdAt=", strB2, ", listItemLocalId=");
        rr4.B(sbW, strB3, ", localId=", strB4, ", isCustomRoute=");
        sbW.append(this.e);
        sbW.append(", cardViewState=");
        sbW.append(this.f);
        sbW.append(", imageViewState=");
        sbW.append(this.g);
        sbW.append(", mapIdentifier=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
