package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pj00 {
    public final ArrayList a;
    public final double b;

    public pj00(yel yelVar) {
        ArrayList arrayList = new ArrayList(jz4.q(10, yelVar));
        Iterator it = yelVar.b.iterator();
        while (it.hasNext()) {
            List<Pair> listV0 = CollectionsKt.V0((wtq) it.next());
            ArrayList arrayList2 = new ArrayList(jz4.q(10, listV0));
            for (Pair pair : listV0) {
                arrayList2.add(new qbv((oig) pair.b, (oig) pair.c));
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayListR = jz4.r(arrayList);
        this.a = arrayListR;
        arrayListR.size();
        Iterator it2 = arrayListR.iterator();
        double d = 0.0d;
        while (it2.hasNext()) {
            d += ((qbv) it2.next()).c;
        }
        this.b = d;
        for (qbv qbvVar : this.a) {
            double d2 = this.b;
            qbvVar.d = d2 == 0.0d ? 0.0d : qbvVar.c / d2;
        }
    }

    public final double a(qbv qbvVar, double d) {
        ArrayList arrayList = this.a;
        int iIndexOf = arrayList.indexOf(qbvVar);
        double d2 = d * qbvVar.d;
        for (int i = 0; i < iIndexOf; i++) {
            d2 += ((qbv) arrayList.get(i)).d;
        }
        return d2;
    }

    public final long b(nj njVar) {
        njVar.getClass();
        Iterator it = this.a.iterator();
        double dA = 0.0d;
        while (it.hasNext()) {
            dA += ((qbv) it.next()).a(njVar, vg9.Forward);
        }
        vu9 vu9Var = wu9.c;
        return bb20.F0(dA, cv9.HOURS);
    }

    public final List c(int i, f8j f8jVar) {
        kd20 kd20VarC;
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            qbv qbvVar = (qbv) obj;
            qbvVar.getClass();
            v2y v2yVar = qbvVar.k;
            v2y v2yVar2 = qbvVar.j;
            id20 id20VarC = new j8j(f8jVar.a(), f8jVar.d(), 0.0d).c();
            id20VarC.getClass();
            double dM = ((kd20) v2yVar2.getValue()).m();
            double dMin = 0.0d;
            oig oigVar = qbvVar.h;
            if (dM == 0.0d || id20VarC.equals(oigVar)) {
                kd20VarC = oigVar.b.c();
            } else {
                f8j f8jVar2 = oigVar.b;
                double dK = ((kd20) v2yVar.getValue()).k(id20VarC.n(f8jVar2.c()));
                kd20VarC = dK <= 0.0d ? f8jVar2.c() : dK >= dM ? qbvVar.i.b.c() : f8jVar2.c().p(((kd20) v2yVar.getValue()).r(Double.valueOf(dK)));
            }
            double dM2 = ((kd20) v2yVar2.getValue()).m();
            if (dM2 > 0.0d) {
                dMin = Math.min(1.0d, Math.max(0.0d, kd20VarC.n(oigVar.b.c()).m() / dM2));
            }
            arrayList2.add(new avm(qbvVar, qbvVar.a.b.c().p(((kd20) qbvVar.f.getValue()).r(Double.valueOf(dMin))), id20VarC.n(kd20VarC).m(), dMin, i2));
            i2 = i3;
        }
        return CollectionsKt.F0(i, CollectionsKt.B0(arrayList2, new lsw((byte) 11)));
    }
}
