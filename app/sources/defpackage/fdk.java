package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fdk implements ku6 {
    public final b40 a;
    public final long b;
    public final ej3 c;
    public final String d;
    public final long e;

    public fdk(b40 b40Var) {
        b40Var.getClass();
        this.a = b40Var;
        this.b = b40Var.getLocalId();
        ej3 bounds = b40Var.getBounds();
        this.c = bounds == null ? !b40Var.getAreas().isEmpty() ? b40Var.getAreas().get(0).getBounds() : null : bounds;
        this.d = b40Var.getName();
        this.e = b40Var.getRemoteId();
    }

    @Override // defpackage.ku6
    public final rie a() {
        ej3 ej3Var = this.c;
        if (ej3Var == null) {
            return null;
        }
        double topLeftLatitude = ej3Var.getTopLeftLatitude();
        double topLeftLongitude = ej3Var.getTopLeftLongitude();
        vie vieVar = new vie(topLeftLatitude, topLeftLongitude, (n3l) null);
        double bottomRightLatitude = ej3Var.getBottomRightLatitude();
        double bottomRightLongitude = ej3Var.getBottomRightLongitude();
        return new rie(vieVar, new vie(topLeftLatitude, bottomRightLongitude, (n3l) null), new vie(bottomRightLatitude, topLeftLongitude, (n3l) null), new vie(bottomRightLatitude, bottomRightLongitude, (n3l) null));
    }

    @Override // defpackage.ku6
    public final long b() {
        return this.e;
    }

    @Override // defpackage.ku6
    public final long c() {
        return this.b;
    }

    public final b40 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fdk) && Intrinsics.f(this.a, ((fdk) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Impl(backingMap=" + this.a + ")";
    }
}
