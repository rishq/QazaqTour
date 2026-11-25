package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class o4s {
    public static final k4s Companion = new k4s();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new kzr(1))};
    public final n4s a;
    public final List b;

    public /* synthetic */ o4s(int i, n4s n4sVar, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = n4sVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4s)) {
            return false;
        }
        o4s o4sVar = (o4s) obj;
        return Intrinsics.f(this.a, o4sVar.a) && Intrinsics.f(this.b, o4sVar.b);
    }

    public final int hashCode() {
        n4s n4sVar = this.a;
        int iHashCode = (n4sVar == null ? 0 : n4sVar.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "RecentTrailsResponseApiModel(meta=" + this.a + ", recentViews=" + this.b + ")";
    }
}
