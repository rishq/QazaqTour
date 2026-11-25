package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a220 implements c220 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final eg e;
    public final zrj f;
    public final MapIdentifier g;

    public a220(long j, long j2, long j3, long j4, eg egVar, zrj zrjVar, MapIdentifier mapIdentifier) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = egVar;
        this.f = zrjVar;
        this.g = mapIdentifier;
    }

    @Override // defpackage.c220
    public final MapIdentifier b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a220)) {
            return false;
        }
        a220 a220Var = (a220) obj;
        if (!b120.a(this.a, a220Var.a)) {
            return false;
        }
        long j = a220Var.b;
        int i = xty.b;
        return wu9.d(this.b, j) && j120.a(this.c, a220Var.c) && f40.a(this.d, a220Var.d) && this.e.equals(a220Var.e) && this.f.equals(a220Var.f) && this.g.equals(a220Var.g);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + u.b(u.b(u.b(iHashCode, 31, this.b), 31, this.c), 31, this.d)) * 31)) * 31);
    }

    public final String toString() {
        String strB = b120.b(this.a);
        String strB2 = xty.b(this.b);
        String strB3 = j120.b(this.c);
        String strB4 = f40.b(this.d);
        StringBuilder sbW = rr4.w("Recording(remoteId=", strB, ", createdAt=", strB2, ", listItemLocalId=");
        rr4.B(sbW, strB3, ", localId=", strB4, ", cardViewState=");
        sbW.append(this.e);
        sbW.append(", imageViewState=");
        sbW.append(this.f);
        sbW.append(", mapIdentifier=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
