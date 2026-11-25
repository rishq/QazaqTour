package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ste {
    public static final rte Companion = new rte();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new bwc(26))};
    public final long a;
    public final List b;

    public /* synthetic */ ste(int i, wu9 wu9Var, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, qte.a.getDescriptor());
            throw null;
        }
        this.a = wu9Var.b;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ste)) {
            return false;
        }
        ste steVar = (ste) obj;
        return wu9.d(this.a, steVar.a) && Intrinsics.f(this.b, steVar.b);
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return coi.h("CachedRenewalOffer(sinceEpoch=", wu9.r(this.a), ", renewalOffers=", this.b, ")");
    }

    public ste(long j, ArrayList arrayList) {
        this.a = j;
        this.b = arrayList;
    }
}
