package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vxj implements zxj {
    public final List a;
    public final cf20 b;

    public vxj(List list, cf20 cf20Var) {
        list.getClass();
        this.a = list;
        this.b = cf20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vxj) {
            vxj vxjVar = (vxj) obj;
            return Intrinsics.f(this.a, vxjVar.a) && this.b == vxjVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TerrainSegmentUpdate(segments=" + this.a + ", mapController=" + this.b + ")";
    }
}
