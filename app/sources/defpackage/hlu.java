package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hlu implements klu {
    public final t60 a;
    public final Long b;
    public final vie c;

    public hlu(t60 t60Var, Long l, vie vieVar) {
        t60Var.getClass();
        this.a = t60Var;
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
        if (!(obj instanceof hlu)) {
            return false;
        }
        hlu hluVar = (hlu) obj;
        return Intrinsics.f(this.a, hluVar.a) && Intrinsics.f(this.b, hluVar.b) && Intrinsics.f(this.c, hluVar.c);
    }

    @Override // defpackage.klu
    public final rlu getId() {
        return new plu(this.a.f.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        vie vieVar = this.c;
        return iHashCode2 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        return "SmartDownload(trail=" + this.a + ", downloadedAtSeconds=" + this.b + ", boundingBoxCenter=" + this.c + ")";
    }
}
