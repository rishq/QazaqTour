package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class civ {
    public final n7l a;
    public final boolean b;
    public final bvh c;
    public final whv d;
    public civ e;
    public final int f;

    public civ(n7l n7lVar, boolean z, bvh bvhVar, whv whvVar) {
        this.a = n7lVar;
        this.b = z;
        this.c = bvhVar;
        this.d = whvVar;
        this.f = bvhVar.c;
    }

    public static /* synthetic */ List j(int i, civ civVar) {
        return civVar.i((i & 1) != 0 ? !civVar.b : false, (i & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final zis a(w4n w4nVar) {
        ?? T0;
        civ civVarL = l();
        if (civVarL == null) {
            return zis.e;
        }
        n7l n7lVar = (n7l) civVarL.c.G.g;
        if ((n7lVar.e & 8) == 0) {
            T0 = 0;
            break;
        }
        loop0: while (true) {
            if (n7lVar != null) {
                if ((n7lVar.d & 8) != 0) {
                    T0 = n7lVar;
                    ?? cilVar = 0;
                    while (T0 != 0) {
                        if (T0 instanceof zhv) {
                            if (((zhv) T0).h()) {
                                break loop0;
                            }
                        } else if ((T0.d & 8) != 0 && (T0 instanceof du8)) {
                            n7l n7lVar2 = ((du8) T0).q;
                            int i = 0;
                            T0 = T0;
                            cilVar = cilVar;
                            while (n7lVar2 != null) {
                                if ((n7lVar2.d & 8) != 0) {
                                    i++;
                                    cilVar = cilVar;
                                    if (i == 1) {
                                        T0 = n7lVar2;
                                    } else {
                                        if (cilVar == 0) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (T0 != 0) {
                                            cilVar.c(T0);
                                            T0 = 0;
                                        }
                                        cilVar.c(n7lVar2);
                                    }
                                }
                                n7lVar2 = n7lVar2.g;
                                T0 = T0;
                                cilVar = cilVar;
                            }
                            if (i == 1) {
                            }
                        }
                        T0 = ln1.t0(cilVar);
                    }
                }
                if ((n7lVar.e & 8) != 0) {
                    n7lVar = n7lVar.g;
                }
            }
            T0 = 0;
            break;
        }
        zhv zhvVar = (zhv) T0;
        w4n w4nVarW0 = zhvVar != null ? ln1.w0(zhvVar, 8) : null;
        return w4nVarW0 == null ? civVarL.a(w4nVar) : w4nVarW0.A(w4nVar, true);
    }

    public final civ b(put putVar, Function1 function1) {
        whv whvVar = new whv();
        whvVar.d = false;
        whvVar.e = false;
        function1.invoke(whvVar);
        civ civVar = new civ(new biv(function1), false, new bvh(true, this.f + (putVar != null ? 1000000000 : 2000000000)), whvVar);
        civVar.e = this;
        return civVar;
    }

    public final void c(bvh bvhVar, ArrayList arrayList) {
        cil cilVarZ = bvhVar.z();
        Object[] objArr = cilVarZ.b;
        int i = cilVarZ.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (bvhVar2.I() && !bvhVar2.R) {
                if (bvhVar2.G.e(8)) {
                    arrayList.add(oo3.m(bvhVar2, this.b));
                } else {
                    c(bvhVar2, arrayList);
                }
            }
        }
    }

    public final w4n d() {
        if (!n()) {
            zhv zhvVarF = f();
            return zhvVarF != null ? ln1.w0(zhvVarF, 8) : (smg) this.c.G.d;
        }
        civ civVarL = l();
        if (civVarL != null) {
            return civVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            civ civVar = (civ) arrayList.get(size2);
            if (civVar.o()) {
                arrayList2.add(civVar);
            } else if (!civVar.d.e) {
                civVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [n7l] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final zhv f() {
        ?? T0;
        boolean z;
        boolean z2 = this.d.d;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        bvh bvhVar = this.c;
        if (!z2) {
            n7l n7lVar = (n7l) bvhVar.G.g;
            if ((n7lVar.e & 8) != 0) {
                loop3: while (n7lVar != null) {
                    if ((n7lVar.d & 8) != 0) {
                        T0 = n7lVar;
                        ?? cilVar = 0;
                        while (true) {
                            if (T0 != 0) {
                                if (T0 instanceof zhv) {
                                    if (((zhv) T0).h()) {
                                        r4 = T0;
                                    }
                                } else if ((T0.d & 8) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar2 = ((du8) T0).q;
                                    int i = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar2 != null) {
                                        if ((n7lVar2.d & 8) != 0) {
                                            i++;
                                            cilVar = cilVar;
                                            if (i == 1) {
                                                T0 = n7lVar2;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar2);
                                            }
                                        }
                                        n7lVar2 = n7lVar2.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                    }
                    if ((n7lVar.e & 8) == 0) {
                        break;
                    }
                    n7lVar = n7lVar.g;
                }
            }
        } else {
            n7l n7lVar3 = (n7l) bvhVar.G.g;
            if ((n7lVar3.e & 8) != 0) {
                T0 = 0;
                while (n7lVar3 != null) {
                    if ((n7lVar3.d & 8) != 0) {
                        n7l n7lVarT0 = n7lVar3;
                        cil cilVar2 = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof zhv) {
                                zhv zhvVar = (zhv) n7lVarT0;
                                ?? r0 = T0;
                                if (zhvVar.h()) {
                                    r0 = T0;
                                    if (zhvVar.N0()) {
                                        return zhvVar;
                                    }
                                    if (T0 == 0) {
                                        r0 = zhvVar;
                                    }
                                }
                                z = false;
                                T0 = r0;
                            } else {
                                z = true;
                                T0 = T0;
                            }
                            if (z && (n7lVarT0.d & 8) != 0 && (n7lVarT0 instanceof du8)) {
                                int i2 = 0;
                                for (n7l n7lVar4 = ((du8) n7lVarT0).q; n7lVar4 != null; n7lVar4 = n7lVar4.g) {
                                    if ((n7lVar4.d & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            n7lVarT0 = n7lVar4;
                                        } else {
                                            if (cilVar2 == null) {
                                                cilVar2 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar2.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar2.c(n7lVar4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar2);
                        }
                    }
                    if ((n7lVar3.e & 8) == 0) {
                        break;
                    }
                    n7lVar3 = n7lVar3.g;
                    T0 = T0;
                }
                r4 = T0;
            }
        }
        return (zhv) r4;
    }

    public final zis g() {
        w4n w4nVarD = d();
        if (w4nVarD != null) {
            if (!w4nVarD.i1().o) {
                w4nVarD = null;
            }
            if (w4nVarD != null) {
                return szr.t(w4nVarD).A(w4nVarD, true);
            }
        }
        return zis.e;
    }

    public final zis h() {
        w4n w4nVarD = d();
        if (w4nVarD != null) {
            if (!w4nVarD.i1().o) {
                w4nVarD = null;
            }
            if (w4nVarD != null) {
                return szr.k(w4nVarD, true);
            }
        }
        return zis.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.e) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return r(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final whv k() {
        boolean zO = o();
        whv whvVar = this.d;
        if (!zO) {
            return whvVar;
        }
        whv whvVarF = whvVar.f();
        q(new ArrayList(), whvVarF);
        return whvVarF;
    }

    public final civ l() {
        bvh bvhVarW;
        civ civVar = this.e;
        if (civVar != null) {
            return civVar;
        }
        bvh bvhVar = this.c;
        boolean z = this.b;
        if (!z) {
            bvhVarW = null;
            break;
        }
        bvhVarW = bvhVar.w();
        while (true) {
            if (bvhVarW == null) {
                bvhVarW = null;
                break;
            }
            whv whvVarY = bvhVarW.y();
            if (whvVarY != null && whvVarY.d) {
                break;
            }
            bvhVarW = bvhVarW.w();
        }
        if (bvhVarW == null) {
            for (bvh bvhVarW2 = bvhVar.w(); bvhVarW2 != null; bvhVarW2 = bvhVarW2.w()) {
                if (bvhVarW2.G.e(8)) {
                    bvhVarW = bvhVarW2;
                }
            }
            bvhVarW = null;
        }
        if (bvhVarW == null) {
            return null;
        }
        return oo3.m(bvhVarW, z);
    }

    public final zis m() {
        Object objF = f();
        if (objF == null) {
            return ((smg) this.c.G.d).E1();
        }
        n7l n7lVar = ((n7l) objF).b;
        Object objG = this.d.b.g(vhv.b);
        if (objG == null) {
            objG = null;
        }
        return cn3.I(n7lVar, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.d;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean p() {
        if (n() || !j(4, this).isEmpty()) {
            return false;
        }
        bvh bvhVarW = this.c.w();
        while (bvhVarW != null) {
            whv whvVarY = bvhVarW.y();
            if (whvVarY != null && whvVarY.d) {
                if (bvhVarW == null) {
                    return true;
                }
                return false;
            }
            bvhVarW = bvhVarW.w();
        }
        bvhVarW = null;
        if (bvhVarW == null) {
            return true;
        }
        return false;
    }

    public final void q(ArrayList arrayList, whv whvVar) {
        if (this.d.e) {
            return;
        }
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            civ civVar = (civ) arrayList.get(size2);
            if (!civVar.o()) {
                whvVar.l(civVar.d);
                civVar.q(arrayList, whvVar);
            }
        }
    }

    public final List r(ArrayList arrayList, boolean z) {
        if (n()) {
            return y9a.b;
        }
        c(this.c, arrayList);
        if (z) {
            whv whvVar = this.d;
            nhl nhlVar = whvVar.b;
            Object objG = nhlVar.g(hiv.z);
            if (objG == null) {
                objG = null;
            }
            put putVar = (put) objG;
            if (putVar != null && whvVar.d && !arrayList.isEmpty()) {
                arrayList.add(b(putVar, new y31(putVar, (byte) 17)));
            }
            liv livVar = hiv.a;
            if (nhlVar.c(livVar) && !arrayList.isEmpty() && whvVar.d) {
                Object objG2 = nhlVar.g(livVar);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new aiv(str, (byte) 0)));
                }
            }
        }
        return arrayList;
    }
}
