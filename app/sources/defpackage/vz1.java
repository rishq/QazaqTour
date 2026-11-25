package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vz1 {
    public final uz1 a;
    public final List b;
    public final List c;
    public final List d;

    public vz1(uz1 uz1Var, List list, List list2, List list3) {
        uz1Var.getClass();
        list2.getClass();
        this.a = uz1Var;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz1)) {
            return false;
        }
        vz1 vz1Var = (vz1) obj;
        if (this.a != vz1Var.a) {
            return false;
        }
        List list = vz1Var.b;
        h010 h010Var = i010.Companion;
        return Intrinsics.f(this.b, list) && Intrinsics.f(this.c, vz1Var.c) && Intrinsics.f(this.d, vz1Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        h010 h010Var = i010.Companion;
        List list = this.b;
        int iB = fbu.b(((list == null ? 0 : list.hashCode()) + iHashCode) * 31, 31, this.c);
        List list2 = this.d;
        return iB + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "AreaDownloadBoundary(type=" + this.a + ", boundary=" + i010.b(this.b) + ", trailIdsToDownload=" + this.c + ", excludedTrailIds=" + this.d + ")";
    }
}
