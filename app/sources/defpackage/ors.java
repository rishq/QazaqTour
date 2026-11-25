package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ors implements wrs {
    public static final nrs Companion = new nrs();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new kzr(8))};
    public final r2r a;
    public final nnx b;

    public ors(int i, r2r r2rVar, nnx nnxVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, mrs.a.getDescriptor());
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
        return (obj instanceof ors) && Intrinsics.f(this.a, ((ors) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Android(offer=" + this.a + ")";
    }

    public ors(r2r r2rVar) {
        r2rVar.getClass();
        this.a = r2rVar;
        y2r.Companion.getClass();
        this.b = o2r.f(r2rVar);
    }
}
