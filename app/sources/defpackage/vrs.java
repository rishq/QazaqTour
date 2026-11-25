package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vrs implements wrs {
    public static final urs Companion = new urs();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new kzr(10))};
    public final r2r a;
    public final nnx b;

    public vrs(int i, r2r r2rVar, nnx nnxVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, trs.a.getDescriptor());
            throw null;
        }
        this.a = r2rVar;
        if ((i & 2) != 0) {
            this.b = nnxVar;
        } else {
            y2r.Companion.getClass();
            this.b = o2r.f(r2rVar);
        }
    }

    @Override // defpackage.wrs
    public final nnx a() {
        return this.b;
    }

    @Override // defpackage.wrs
    public final r2r b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vrs) && Intrinsics.f(this.a, ((vrs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Web(offer=" + this.a + ")";
    }

    public vrs(r2r r2rVar) {
        r2rVar.getClass();
        this.a = r2rVar;
        y2r.Companion.getClass();
        this.b = o2r.f(r2rVar);
    }
}
