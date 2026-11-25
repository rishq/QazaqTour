package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z5p implements d6p {
    public final List a;
    public final List b;
    public final njk c;
    public final y50 d;

    public z5p(List list, List list2) {
        njk njkVar = njk.Zoom0to16;
        y50 y50Var = y50.AllTrails;
        list.getClass();
        njkVar.getClass();
        y50Var.getClass();
        this.a = list;
        this.b = list2;
        this.c = njkVar;
        this.d = y50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5p)) {
            return false;
        }
        z5p z5pVar = (z5p) obj;
        if (!Intrinsics.f(this.a, z5pVar.a)) {
            return false;
        }
        List list = z5pVar.b;
        h010 h010Var = i010.Companion;
        return Intrinsics.f(this.b, list) && this.c == z5pVar.c && this.d == z5pVar.d;
    }

    public final int hashCode() {
        int iB = fbu.b(((Long.hashCode(10106838L) * 31) - 37957150) * 31, 31, this.a);
        h010 h010Var = i010.Companion;
        List list = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + (((list == null ? 0 : list.hashCode()) + iB) * 31)) * 31);
    }

    public final String toString() {
        return "StartAreaDownload(areaId=10106838, name=Provincetown, trailIds=" + this.a + ", areaBoundary=" + i010.b(this.b) + ", mapResolution=" + this.c + ", layer=" + this.d + ")";
    }
}
