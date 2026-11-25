package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class fvx {
    public static final evx Companion = new evx();
    public final bvx a;
    public final float b;
    public final float c;

    public /* synthetic */ fvx(int i, bvx bvxVar, float f, float f2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, dvx.a.getDescriptor());
            throw null;
        }
        this.a = bvxVar;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvx)) {
            return false;
        }
        fvx fvxVar = (fvx) obj;
        return Intrinsics.f(this.a, fvxVar.a) && Float.compare(this.b, fvxVar.b) == 0 && Float.compare(this.c, fvxVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + h18.b(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AggregationApiModel(surfaceType=");
        sb.append(this.a);
        sb.append(", percentOfSurface=");
        sb.append(this.b);
        sb.append(", totalLength=");
        return cy3.g(this.c, ")", sb);
    }
}
