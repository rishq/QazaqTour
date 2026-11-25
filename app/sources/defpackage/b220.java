package defpackage;

import com.qazaqtour.model.MapIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b220 implements c220 {
    public final long a;
    public final long b;
    public final long c;
    public final yhz d;
    public final MapIdentifier e;
    public final nf5 f;

    public b220(long j, long j2, long j3, yhz yhzVar, MapIdentifier mapIdentifier, nf5 nf5Var) {
        nf5Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = yhzVar;
        this.e = mapIdentifier;
        this.f = nf5Var;
    }

    @Override // defpackage.c220
    public final MapIdentifier b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b220)) {
            return false;
        }
        b220 b220Var = (b220) obj;
        if (!b120.a(this.a, b220Var.a)) {
            return false;
        }
        long j = b220Var.b;
        int i = xty.b;
        return wu9.d(this.b, j) && j120.a(this.c, b220Var.c) && this.d.equals(b220Var.d) && this.e.equals(b220Var.e) && Intrinsics.f(this.f, b220Var.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + u.b(u.b(iHashCode, 31, this.b), 31, this.c)) * 31)) * 31);
    }

    public final String toString() {
        String strB = b120.b(this.a);
        String strB2 = xty.b(this.b);
        String strB3 = j120.b(this.c);
        StringBuilder sbW = rr4.w("Trail(remoteId=", strB, ", createdAt=", strB2, ", listItemLocalId=");
        sbW.append(strB3);
        sbW.append(", cardViewState=");
        sbW.append(this.d);
        sbW.append(", mapIdentifier=");
        sbW.append(this.e);
        sbW.append(", completedStatus=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
