package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ilu implements klu {
    public final t60 a;
    public final long b;
    public final long c;
    public final Long d;
    public final vie e;

    public ilu(t60 t60Var, long j, long j2, Long l, vie vieVar) {
        t60Var.getClass();
        this.a = t60Var;
        this.b = j;
        this.c = j2;
        this.d = l;
        this.e = vieVar;
    }

    @Override // defpackage.klu
    public final Long a() {
        return this.d;
    }

    @Override // defpackage.klu
    public final vie c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ilu)) {
            return false;
        }
        ilu iluVar = (ilu) obj;
        return Intrinsics.f(this.a, iluVar.a) && b40.c.m32equalsimpl0(this.b, iluVar.b) && b40.a.m25equalsimpl0(this.c, iluVar.c) && Intrinsics.f(this.d, iluVar.d) && Intrinsics.f(this.e, iluVar.e);
    }

    @Override // defpackage.klu
    public final rlu getId() {
        return new qlu(this.a.f.b);
    }

    public final int hashCode() {
        int iM26hashCodeimpl = (b40.a.m26hashCodeimpl(this.c) + ((b40.c.m33hashCodeimpl(this.b) + (this.a.hashCode() * 31)) * 31)) * 31;
        Long l = this.d;
        int iHashCode = (iM26hashCodeimpl + (l == null ? 0 : l.hashCode())) * 31;
        vie vieVar = this.e;
        return iHashCode + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        return "Trail(trail=" + this.a + ", mapLocalId=" + b40.c.m34toStringimpl(this.b) + ", mapRemoteId=" + b40.a.m27toStringimpl(this.c) + ", downloadedAtSeconds=" + this.d + ", boundingBoxCenter=" + this.e + ")";
    }
}
