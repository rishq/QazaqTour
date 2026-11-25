package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class dt {
    public static final ws Companion = new ws();
    public static final xvh[] c;
    public final List a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new u6((byte) 9)), myh.a(f2iVar, new u6((byte) 10))};
    }

    public dt(List list, List list2, int i) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, vs.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) != 0) {
            this.b = list2;
            return;
        }
        zs zsVar = (zs) CollectionsKt.firstOrNull(list);
        List list3 = zsVar != null ? zsVar.a : null;
        List list4 = list3 == null ? y9a.b : list3;
        ArrayList arrayList = new ArrayList(jz4.q(10, list4));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ct) it.next()).a));
        }
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dt) && Intrinsics.f(this.a, ((dt) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("AddMapRouteResponseApiModel(maps=", ")", this.a);
    }
}
