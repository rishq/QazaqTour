package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rj00 {
    public final yel a;
    public final pj00 b;
    public final zez c;
    public boolean d;
    public y620 e;
    public cn f;

    public rj00(ArrayList arrayList) {
        s920 s920Var = new s920();
        int i = 10;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sj00 sj00Var = (sj00) it.next();
            sj00Var.getClass();
            if (!(sj00Var instanceof sj00)) {
                k530.a();
                throw null;
            }
            List list = sj00Var.a;
            ArrayList arrayList3 = new ArrayList(jz4.q(i, list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(d3j.B((String) it2.next(), new huq(new gg9[]{gg9.LATITUDE, gg9.LONGITUDE})));
            }
            List list2 = sj00Var.b;
            ArrayList arrayList4 = new ArrayList(jz4.q(i, list2));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(d3j.B((String) it3.next(), new huq(new gg9[]{gg9.REFERENCE_INDEX, gg9.ELEVATION})));
            }
            wtq.Companion.getClass();
            ArrayList<Pair> arrayListU0 = CollectionsKt.U0(arrayList3, arrayList4);
            ArrayList arrayList5 = new ArrayList();
            int i2 = 0;
            for (Pair pair : arrayListU0) {
                duq duqVar = (duq) pair.b;
                duq duqVar2 = (duq) pair.c;
                wtq.Companion.getClass();
                duqVar.getClass();
                double[][] dArr = duqVar.a;
                duqVar2.getClass();
                double[][] dArr2 = duqVar2.a;
                huq huqVar = duqVar.c;
                if (dArr.length != dArr2.length) {
                    k530.l("Polyline.fromDecodedData: coordinateData and elevationData must have the same size");
                    throw null;
                }
                int iA = huqVar.a(gg9.LATITUDE);
                int iA2 = huqVar.a(gg9.LONGITUDE);
                int iA3 = duqVar2.c.a(gg9.ELEVATION);
                if (iA < 0) {
                    k530.l("Polyline.fromDecodedData: input PolylineData does not contain latitude dimension");
                    throw null;
                }
                if (iA2 < 0) {
                    k530.l("Polyline.fromDecodedData: input PolylineData does not contain longitude dimension");
                    throw null;
                }
                if (iA3 < 0) {
                    k530.l("Polyline.fromDecodedData: input PolylineData does not contain elevation dimension");
                    throw null;
                }
                ArrayList arrayListE0 = w52.e0(dArr, dArr2);
                ArrayList arrayList6 = new ArrayList(jz4.q(i, arrayListE0));
                int i3 = 0;
                for (Object obj : arrayListE0) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    Pair pair2 = (Pair) obj;
                    double[] dArr3 = (double[]) pair2.b;
                    arrayList6.add(new oig(dArr3[iA], dArr3[iA2], ((double[]) pair2.c)[iA3], i3 + i2));
                    i3 = i4;
                }
                ArrayList arrayList7 = new ArrayList(arrayList6);
                oig oigVar = (oig) CollectionsKt.f0(arrayList7);
                if (oigVar != null) {
                    i2 = oigVar.a + 1;
                }
                oz4.w(arrayList5, arrayList7);
                i = 10;
            }
            arrayList2.add(new wtq(new ArrayList(arrayList5)));
            i = 10;
        }
        yel yelVar = new yel(new ArrayList(arrayList2));
        this.a = yelVar;
        this.b = new pj00(yelVar);
        this.c = new zez(s920Var);
        vcj vcjVar = vcj.TrailSession;
        vcjVar.getClass();
        xgj xgjVar = scj.b;
        (xgjVar == null ? xgj.c : xgjVar).c(vcjVar.getTag());
    }

    public final void a(double d, double d2, double d3) {
        j8j j8jVar = new j8j(d, d2, d3);
        zez zezVar = this.c;
        int i = zezVar.c;
        zezVar.c = i + 1;
        oig oigVar = new oig(i, j8jVar);
        x42 x42Var = ((aj3) zezVar.g).b;
        if (x42Var.d == 5) {
            x42Var.removeFirst();
        }
        x42Var.addLast(oigVar);
    }

    public final double b() {
        double d;
        y620 y620Var = this.e;
        pj00 pj00Var = this.b;
        if (y620Var == null) {
            return pj00Var.b;
        }
        ArrayList arrayList = pj00Var.a;
        int iIndexOf = arrayList.indexOf(y620Var.b);
        vg9 vg9Var = y620Var.d;
        a intRange = vg9Var == vg9.Forward ? new IntRange(iIndexOf, iz4.i(arrayList), 1) : ixr.j(iIndexOf, 0);
        int i = intRange.b;
        int i2 = intRange.c;
        int i3 = intRange.d;
        double d2 = 0.0d;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (true) {
                if (i == iIndexOf) {
                    qbv qbvVar = (qbv) arrayList.get(i);
                    double d3 = y620Var.c;
                    qbvVar.getClass();
                    double d4 = qbvVar.c;
                    if (vg9Var == vg9.Forward) {
                        d3 = 1.0d - d3;
                    }
                    d = d4 * d3;
                } else {
                    d = ((qbv) arrayList.get(i)).c;
                }
                d2 += d;
                if (i == i2) {
                    break;
                }
                i += i3;
            }
        }
        return d2;
    }

    public final long c() {
        double dA;
        e();
        y620 y620Var = this.e;
        if (y620Var != null && y620Var.e <= 50.0d) {
            this.d = true;
        }
        cn cnVar = this.f;
        nj njVarA = cnVar != null ? ii.a(cnVar) : ii.a(cn.Hiking);
        y620 y620Var2 = this.e;
        pj00 pj00Var = this.b;
        if (y620Var2 == null || !this.d) {
            return pj00Var.b(njVarA);
        }
        njVarA.getClass();
        ArrayList arrayList = pj00Var.a;
        int iIndexOf = arrayList.indexOf(y620Var2.b);
        vg9 vg9Var = y620Var2.d;
        a intRange = vg9Var == vg9.Forward ? new IntRange(iIndexOf, iz4.i(arrayList), 1) : ixr.j(iIndexOf, 0);
        int i = intRange.b;
        int i2 = intRange.c;
        int i3 = intRange.d;
        double d = 0.0d;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (true) {
                if (i == iIndexOf) {
                    qbv qbvVar = (qbv) arrayList.get(i);
                    double d2 = y620Var2.c;
                    qbvVar.getClass();
                    if (vg9Var == vg9.Forward) {
                        d2 = 1.0d - d2;
                    }
                    dA = qbvVar.a(njVarA, vg9Var) * d2;
                } else {
                    dA = ((qbv) arrayList.get(i)).a(njVarA, vg9Var);
                }
                d += dA;
                if (i == i2) {
                    break;
                }
                i += i3;
            }
        }
        vu9 vu9Var = wu9.c;
        return bb20.F0(d, cv9.HOURS);
    }

    public final long d() {
        cn cnVar = this.f;
        return this.b.b(cnVar != null ? ii.a(cnVar) : ii.a(cn.Hiking));
    }

    public final void e() {
        y620 y620Var = this.e;
        pj00 pj00Var = this.b;
        zez zezVar = this.c;
        if (y620Var == null) {
            this.e = zezVar.i(pj00Var);
        } else {
            if (y620Var.f.equals((oig) CollectionsKt.f0((aj3) zezVar.g))) {
                return;
            }
            this.e = zezVar.i(pj00Var);
        }
    }

    public final Pair f() {
        y620 y620Var = this.e;
        if (y620Var == null) {
            return new Pair(0, 0);
        }
        qbv qbvVar = y620Var.b;
        return new Pair(Integer.valueOf(qbvVar.a.a), Integer.valueOf(qbvVar.b.a));
    }

    public final double g(j8j j8jVar, boolean z) {
        ak9 ak9Var = ak9.c;
        if (z) {
            e();
            y620 y620Var = this.e;
            ak9 ak9Var2 = y620Var != null ? new ak9(y620Var.a * this.b.b, y620Var.e) : null;
            if (ak9Var2 != null) {
                ak9Var = ak9Var2;
            }
        }
        ak9 ak9VarI = i(j8jVar, l());
        return Math.abs(ak9Var.a - ak9VarI.a) + ak9VarI.b + ak9Var.b;
    }

    public final Double h(j8j j8jVar) {
        Iterable iterable;
        pj00 pj00Var = this.b;
        List listC = pj00Var.c(2, j8jVar);
        if (listC.isEmpty()) {
            iterable = y9a.b;
        } else {
            List<avm> list = listC;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (avm avmVar : list) {
                arrayList.add(new ksq(pj00Var.a(avmVar.a, avmVar.d), avmVar.a, avmVar.d, avmVar.c, j8jVar));
            }
            iterable = arrayList;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dMin = ((ksq) it.next()).d;
        while (it.hasNext()) {
            dMin = Math.min(dMin, ((ksq) it.next()).d);
        }
        return Double.valueOf(dMin);
    }

    public final ak9 i(j8j j8jVar, vg9 vg9Var) {
        List<ksq> list;
        pj00 pj00Var = this.b;
        List listC = pj00Var.c(2, j8jVar);
        if (listC.isEmpty()) {
            list = y9a.b;
        } else {
            List<avm> list2 = listC;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (avm avmVar : list2) {
                arrayList.add(new ksq(pj00Var.a(avmVar.a, avmVar.d), avmVar.a, avmVar.d, avmVar.c, j8jVar));
            }
            list = arrayList;
        }
        int i = qj00.a[vg9Var.ordinal()];
        double d = Double.POSITIVE_INFINITY;
        double d2 = 0.0d;
        if (i == 1) {
            for (ksq ksqVar : list) {
                double d3 = ksqVar.a;
                if (d3 < d) {
                    d2 = ksqVar.d;
                    d = d3;
                }
            }
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            for (ksq ksqVar2 : list) {
                double dAbs = Math.abs(1.0d - ksqVar2.a);
                if (dAbs < d) {
                    d2 = ksqVar2.d;
                    d = dAbs;
                }
            }
        }
        return new ak9(d * pj00Var.b, d2);
    }

    public final double j(j8j j8jVar) {
        return Math.abs(0.0d - i(j8jVar, l()).a);
    }

    public final double k() {
        return this.b.b;
    }

    public final vg9 l() {
        y620 y620Var = this.e;
        return y620Var != null ? y620Var.d : vg9.Forward;
    }

    public final Double m() {
        e();
        y620 y620Var = this.e;
        if (y620Var != null) {
            return Double.valueOf(y620Var.e);
        }
        return null;
    }

    public final double n() {
        e();
        y620 y620Var = this.e;
        if (y620Var != null) {
            return y620Var.a;
        }
        return 0.0d;
    }

    public final boolean o() {
        e();
        Double dM = m();
        return dM != null && dM.doubleValue() < 50.0d;
    }

    public final void p(cn cnVar) {
        this.f = cnVar;
    }

    public final boolean q() {
        return this.d && !o();
    }

    public final float r() {
        e();
        y620 y620Var = this.e;
        vg9 vg9Var = y620Var != null ? y620Var.d : vg9.Forward;
        vg9Var.getClass();
        aj3 aj3Var = (aj3) this.c.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : aj3Var.b) {
            if (((q920) obj).b != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            arrayList2.add(Integer.valueOf(((q920) obj2).a == vg9Var ? i2 : 0));
            i = i2;
        }
        return CollectionsKt.D0(arrayList2) / 15.0f;
    }
}
