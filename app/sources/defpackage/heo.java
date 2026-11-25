package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class heo {
    public final pdo a;
    public final y0k b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public heo(pdo pdoVar, y0k y0kVar, boolean z, boolean z2, boolean z3) {
        pdoVar.getClass();
        this.a = pdoVar;
        this.b = y0kVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public static heo a(heo heoVar, pdo pdoVar, y0k y0kVar, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            pdoVar = heoVar.a;
        }
        pdo pdoVar2 = pdoVar;
        if ((i & 2) != 0) {
            y0kVar = heoVar.b;
        }
        y0k y0kVar2 = y0kVar;
        if ((i & 4) != 0) {
            z = heoVar.c;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            z2 = heoVar.d;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = heoVar.e;
        }
        heoVar.getClass();
        pdoVar2.getClass();
        return new heo(pdoVar2, y0kVar2, z4, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof heo)) {
            return false;
        }
        heo heoVar = (heo) obj;
        return Intrinsics.f(this.a, heoVar.a) && Intrinsics.f(this.b, heoVar.b) && this.c == heoVar.c && this.d == heoVar.d && this.e == heoVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        y0k y0kVar = this.b;
        return Boolean.hashCode(this.e) + jg3.b(jg3.b((iHashCode + (y0kVar == null ? 0 : y0kVar.hashCode())) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutdoorLensViewState(currentPage=");
        sb.append(this.a);
        sb.append(", mapDownloadDialogState=");
        sb.append(this.b);
        sb.append(", isBottomNavVisible=");
        cy3.r(", isInCameraContext=", ", isNavigating=", sb, this.c, this.d);
        return u.m(")", sb, this.e);
    }
}
