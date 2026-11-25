package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xli {
    public final mli a;
    public final nli b;
    public final kli c;
    public final List d;
    public final wz9 e;

    public xli(mli mliVar, nli nliVar, kli kliVar, List list, wz9 wz9Var) {
        mliVar.getClass();
        kliVar.getClass();
        wz9Var.getClass();
        this.a = mliVar;
        this.b = nliVar;
        this.c = kliVar;
        this.d = list;
        this.e = wz9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xli)) {
            return false;
        }
        xli xliVar = (xli) obj;
        return Intrinsics.f(this.a, xliVar.a) && Intrinsics.f(this.b, xliVar.b) && Intrinsics.f(this.c, xliVar.c) && this.d.equals(xliVar.d) && Intrinsics.f(this.e, xliVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        nli nliVar = this.b;
        return this.e.hashCode() + fbu.b((this.c.hashCode() + ((iHashCode + (nliVar == null ? 0 : nliVar.hashCode())) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "UnsortedListData(favoritesTile=" + this.a + ", recentlyViewedTile=" + this.b + ", customRoutesTile=" + this.c + ", customListTiles=" + this.d + ", editorialListsViewState=" + this.e + ")";
    }
}
