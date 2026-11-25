package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ago {
    public static final zfo Companion = new zfo();
    public static final xvh[] e = {null, null, null, myh.a(f2i.PUBLICATION, new c3n(24))};
    public final xfo a;
    public final double b;
    public final g330 c;
    public final List d;

    public /* synthetic */ ago(int i, xfo xfoVar, double d, g330 g330Var, List list) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, yfo.a.getDescriptor());
            throw null;
        }
        this.a = xfoVar;
        this.b = d;
        this.c = g330Var;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ago)) {
            return false;
        }
        ago agoVar = (ago) obj;
        return Intrinsics.f(this.a, agoVar.a) && Double.compare(this.b, agoVar.b) == 0 && Intrinsics.f(this.c, agoVar.c) && Intrinsics.f(this.d, agoVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + jg3.a(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "Point(latLng=" + this.a + ", distanceTo=" + this.b + ", widgets=" + this.c + ", timeStepData=" + this.d + ")";
    }
}
