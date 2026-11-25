package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class fuc {
    public static final euc Companion = new euc();
    public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new jyb(28)), null};
    public final Long a;
    public final wtc b;
    public final List c;
    public final ttc d;

    public fuc(int i, Long l, wtc wtcVar, List list, ttc ttcVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wtcVar;
        }
        if ((i & 4) == 0) {
            this.c = y9a.b;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = ttcVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fuc)) {
            return false;
        }
        fuc fucVar = (fuc) obj;
        return Intrinsics.f(this.a, fucVar.a) && Intrinsics.f(this.b, fucVar.b) && Intrinsics.f(this.c, fucVar.c) && Intrinsics.f(this.d, fucVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        wtc wtcVar = this.b;
        int iB = fbu.b((iHashCode + (wtcVar == null ? 0 : wtcVar.hashCode())) * 31, 31, this.c);
        ttc ttcVar = this.d;
        return iB + (ttcVar != null ? ttcVar.hashCode() : 0);
    }

    public final String toString() {
        return "TaggedPetResponse(id=" + this.a + ", pet=" + this.b + ", links=" + this.c + ", metadata=" + this.d + ")";
    }
}
