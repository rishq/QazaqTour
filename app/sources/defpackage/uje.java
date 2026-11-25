package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class uje {
    public static final tje Companion = new tje();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new bwc(19))};
    public final String a;
    public final List b;

    public /* synthetic */ uje(int i, String str, List list) {
        if (2 != (i & 2)) {
            waj.j0(i, 2, sje.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = "Polygon";
        } else {
            this.a = str;
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uje)) {
            return false;
        }
        uje ujeVar = (uje) obj;
        return Intrinsics.f(this.a, ujeVar.a) && Intrinsics.f(this.b, ujeVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.h("GeoJsonPolygon(type=", this.a, ", coordinates=", this.b, ")");
    }

    public uje(List list) {
        list.getClass();
        this.a = "Polygon";
        this.b = list;
    }
}
