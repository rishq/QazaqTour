package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wnt {
    public final tfg a;
    public final bgg b;
    public final tfg c;
    public final bgg d;
    public final tfg e;
    public final tnp f;

    public wnt(tfg tfgVar, bgg bggVar, tfg tfgVar2, bgg bggVar2, tfg tfgVar3, tnp tnpVar) {
        this.a = tfgVar;
        this.b = bggVar;
        this.c = tfgVar2;
        this.d = bggVar2;
        this.e = tfgVar3;
        this.f = tnpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wnt)) {
            return false;
        }
        wnt wntVar = (wnt) obj;
        return this.a.equals(wntVar.a) && this.b.equals(wntVar.b) && this.c.equals(wntVar.c) && this.d.equals(wntVar.d) && this.e.equals(wntVar.e) && Intrinsics.f(this.f, wntVar.f);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.c(this.d.b, fbu.b(fbu.c(this.b.b, this.a.b.hashCode() * 31, 31), 31, this.c.b), 31), 31, this.e.b);
        tnp tnpVar = this.f;
        return iB + (tnpVar == null ? 0 : tnpVar.hashCode());
    }

    public final String toString() {
        return "ReviewParkingViewState(parkingAccess=" + this.a + ", selectedParkingAccess=" + this.b + ", parkingCost=" + this.c + ", selectedParkingCost=" + this.d + ", parkingLotDataList=" + this.e + ", selectedParkingLot=" + this.f + ")";
    }
}
