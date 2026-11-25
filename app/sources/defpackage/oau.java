package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class oau {
    public static final bau Companion = new bau();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new o4u(19)), null};
    public final List a;
    public final hau b;

    public /* synthetic */ oau(int i, List list, hau hauVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, aau.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = hauVar;
    }

    public final t1u a() {
        mau mauVar;
        List list = this.a;
        String str = ((nau) CollectionsKt.U(list)).a;
        List listC = a.c(fg9.ELEVATION);
        Double dValueOf = Double.valueOf(100000.0d);
        cuq cuqVarD = l3j.D(str, new guq(listC, a.c(dValueOf)));
        hau hauVar = this.b;
        double d = hauVar.a;
        double d2 = hauVar.b;
        double d3 = hauVar.c;
        double d4 = hauVar.d;
        double d5 = hauVar.e;
        fau fauVar = hauVar.f;
        q1u q1uVar = fauVar != null ? new q1u(fauVar.a, fauVar.b) : null;
        nau nauVar = (nau) CollectionsKt.firstOrNull(list);
        r1u r1uVar = (nauVar == null || (mauVar = nauVar.c) == null) ? null : new r1u(mauVar.b, mauVar.c);
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            nau nauVar2 = (nau) it.next();
            hau hauVar2 = nauVar2.b;
            double d6 = d4;
            Iterator it2 = it;
            double d7 = hauVar2.a;
            double d8 = hauVar2.b;
            double d9 = hauVar2.e;
            fau fauVar2 = hauVar2.f;
            arrayList.add(new s1u(d7, d8, d9, fauVar2 != null ? new q1u(fauVar2.a, fauVar2.b) : null, l3j.D(nauVar2.a, new guq(a.c(fg9.ELEVATION), a.c(dValueOf)))));
            it = it2;
            d4 = d6;
        }
        return new t1u(cuqVarD, d, d2, d3, d4, d5, q1uVar, r1uVar, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oau)) {
            return false;
        }
        oau oauVar = (oau) obj;
        return Intrinsics.f(this.a, oauVar.a) && Intrinsics.f(this.b, oauVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RoutingMetadataResponseApiModel(routes=" + this.a + ", metadata=" + this.b + ")";
    }
}
