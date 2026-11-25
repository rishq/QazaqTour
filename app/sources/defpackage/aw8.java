package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aw8 {
    public final nhy a;
    public final nhy b;
    public final rie c;

    public aw8(nhy nhyVar, nhy nhyVar2) {
        nhyVar.getClass();
        nhyVar2.getClass();
        this.a = nhyVar;
        this.b = nhyVar2;
        rie rieVar = nhyVar.d;
        rie rieVar2 = nhyVar2.d;
        vie vieVar = rieVar.a;
        double d = vieVar.b;
        double d2 = vieVar.c;
        vie vieVar2 = new vie(d, d2, (n3l) null);
        vie vieVar3 = rieVar2.d;
        double d3 = vieVar3.c;
        vie vieVar4 = new vie(d, d3, (n3l) null);
        double d4 = vieVar3.b;
        this.c = new rie(vieVar2, vieVar4, new vie(d4, d2, (n3l) null), new vie(d4, d3, (n3l) null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw8)) {
            return false;
        }
        aw8 aw8Var = (aw8) obj;
        return Intrinsics.f(this.a, aw8Var.a) && Intrinsics.f(this.b, aw8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DemCoordinates(topLeft=" + this.a + ", bottomRight=" + this.b + ")";
    }
}
