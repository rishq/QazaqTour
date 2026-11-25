package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tnp {
    public final gng a;
    public final apy b;
    public final cpy c;

    public tnp(gng gngVar, apy apyVar, bpy bpyVar) {
        gngVar.getClass();
        this.a = gngVar;
        this.b = apyVar;
        this.c = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tnp)) {
            return false;
        }
        tnp tnpVar = (tnp) obj;
        return Intrinsics.f(this.a, tnpVar.a) && this.b.equals(tnpVar.b) && Intrinsics.f(this.c, tnpVar.c);
    }

    public final int hashCode() {
        int iB = cy3.b(this.a.hashCode() * 31, 31, this.b.a);
        cpy cpyVar = this.c;
        return iB + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "ParkingLotData(parkingLotSize=" + this.a + ", title=" + this.b + ", subTitle=" + this.c + ")";
    }
}
