package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class bc7 extends cc7 {
    public static final ac7 Companion = new ac7();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new b97(9)), null};
    public final List b;
    public final gf30 c;

    public /* synthetic */ bc7(int i, List list, gf30 gf30Var) {
        if ((i & 1) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i & 2) == 0) {
            this.c = null;
        } else {
            this.c = gf30Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc7)) {
            return false;
        }
        bc7 bc7Var = (bc7) obj;
        return Intrinsics.f(this.b, bc7Var.b) && Intrinsics.f(this.c, bc7Var.c);
    }

    public final int hashCode() {
        List list = this.b;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        gf30 gf30Var = this.c;
        return iHashCode + (gf30Var != null ? Double.hashCode(gf30Var.a) : 0);
    }

    public final String toString() {
        return "MapStartingState(centerPoint=" + this.b + ", zoomLevel=" + this.c + ")";
    }

    public bc7(List list, gf30 gf30Var) {
        this.b = list;
        this.c = gf30Var;
    }
}
