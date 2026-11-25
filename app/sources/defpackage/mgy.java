package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class mgy {
    public static final igy Companion = new igy();
    public static final xvh[] f = {null, null, null, myh.a(f2i.PUBLICATION, new ekx(21)), null};
    public final long a;
    public final long b;
    public final lgy c;
    public final List d;
    public final g330 e;

    public /* synthetic */ mgy(int i, long j, long j2, lgy lgyVar, List list, g330 g330Var) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, hgy.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = lgyVar;
        this.d = list;
        this.e = g330Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgy)) {
            return false;
        }
        mgy mgyVar = (mgy) obj;
        return this.a == mgyVar.a && this.b == mgyVar.b && Intrinsics.f(this.c, mgyVar.c) && Intrinsics.f(this.d, mgyVar.d) && Intrinsics.f(this.e, mgyVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "TerrainApiModel(trailId=", ", secondsFromUtc=");
        sbP.append(this.b);
        sbP.append(", terrainCondition=");
        sbP.append(this.c);
        sbP.append(", relatedReviews=");
        sbP.append(this.d);
        sbP.append(", widgets=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
