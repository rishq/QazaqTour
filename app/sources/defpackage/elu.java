package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class elu implements klu {
    public final l22 a;
    public final Long b;
    public final vie c;

    public elu(l22 l22Var, Long l, vie vieVar) {
        l22Var.getClass();
        this.a = l22Var;
        this.b = l;
        this.c = vieVar;
    }

    @Override // defpackage.klu
    public final Long a() {
        return this.b;
    }

    @Override // defpackage.klu
    public final vie c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof elu)) {
            return false;
        }
        elu eluVar = (elu) obj;
        return Intrinsics.f(this.a, eluVar.a) && Intrinsics.f(this.b, eluVar.b) && Intrinsics.f(this.c, eluVar.c);
    }

    @Override // defpackage.klu
    public final rlu getId() {
        return new mlu(this.a.a.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        vie vieVar = this.c;
        return iHashCode2 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        return "Area(area=" + this.a + ", downloadedAtSeconds=" + this.b + ", boundingBoxCenter=" + this.c + ")";
    }
}
