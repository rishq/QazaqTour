package defpackage;

import android.os.Trace;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gnd extends n7l implements fm5, euh, ozn, v7l, wt8 {
    public final boolean p;
    public final Function2 q;
    public boolean r;
    public boolean s;
    public final int t;

    public gnd(int i, Function2 function2, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        function2 = (i2 & 4) != 0 ? null : function2;
        this.p = z;
        this.q = function2;
        this.t = i;
    }

    public static boolean k1(gnd gndVar) {
        return gndVar.j1(7);
    }

    @Override // defpackage.ozn
    public final void M() {
        i1();
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.n7l
    public final void V0() {
        int i = fnd.b[h1().ordinal()];
        if (i == 1 || i == 2) {
            omd omdVar = (omd) ((a41) ln1.z0(this)).getFocusOwner();
            omdVar.c(8, true, false);
            if (this.p) {
                omdVar.a.D();
            }
            omdVar.d.a();
            return;
        }
        if (i != 3) {
            if (i == 4) {
                return;
            }
            k530.a();
            return;
        }
        kmd focusOwner = ((a41) ln1.z0(this)).getFocusOwner();
        gnd gndVarA = yg8.A(this);
        if (gndVarA == null || !gndVarA.p) {
            return;
        }
        omd omdVar2 = (omd) focusOwner;
        omdVar2.a.D();
        omdVar2.d.a();
    }

    @Override // defpackage.n7l
    public final void W0() {
        if (h1().isFocused()) {
            ((omd) ((a41) ln1.z0(this)).getFocusOwner()).c(8, true, true);
        }
    }

    public final boolean c1(int i) {
        int i2 = fnd.a[e78.K(i, this).ordinal()];
        if (i2 == 1) {
            return e78.L(this);
        }
        if (i2 == 2) {
            return true;
        }
        if (i2 == 3 || i2 == 4) {
            return false;
        }
        k530.a();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [n7l] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d1(and andVar, and andVar2) {
        xs2 xs2Var;
        Function2 function2;
        omd omdVar = (omd) ((a41) ln1.z0(this)).getFocusOwner();
        gnd gndVarG = omdVar.g();
        if (!Intrinsics.f(andVar, andVar2) && (function2 = this.q) != null) {
            function2.invoke(andVar, andVar2);
        }
        n7l n7lVar = this.b;
        if (!n7lVar.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar2 = this.b;
        bvh bvhVarY0 = ln1.y0(this);
        while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 5120) != 0) {
                while (n7lVar2 != null) {
                    int i = n7lVar2.d;
                    if ((i & 5120) != 0) {
                        if (n7lVar2 != n7lVar && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? T0 = n7lVar2;
                            ?? cilVar = 0;
                            while (T0 != 0) {
                                if (T0 instanceof tld) {
                                    tld tldVar = (tld) T0;
                                    if (gndVarG == omdVar.g()) {
                                        tldVar.x(andVar2);
                                    }
                                } else if ((T0.d & 4096) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar3 = ((du8) T0).q;
                                    int i2 = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar3 != null) {
                                        if ((n7lVar3.d & 4096) != 0) {
                                            i2++;
                                            cilVar = cilVar;
                                            if (i2 == 1) {
                                                T0 = n7lVar3;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar3);
                                            }
                                        }
                                        n7lVar3 = n7lVar3.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                    }
                    n7lVar2 = n7lVar2.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar2 = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [n7l] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final rmd e1() {
        xs2 xs2Var;
        rmd rmdVar = new rmd();
        rmdVar.a = true;
        vmd vmdVar = vmd.b;
        rmdVar.b = vmdVar;
        rmdVar.c = vmdVar;
        rmdVar.d = vmdVar;
        rmdVar.e = vmdVar;
        rmdVar.f = vmdVar;
        rmdVar.g = vmdVar;
        rmdVar.h = vmdVar;
        rmdVar.i = vmdVar;
        rmdVar.j = zoa.q;
        rmdVar.k = zoa.r;
        rmdVar.l = e3o.g;
        rmdVar.a = cvt.q(this.t, this);
        n7l n7lVar = this.b;
        if (!n7lVar.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar2 = this.b;
        bvh bvhVarY0 = ln1.y0(this);
        loop0: while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 3072) != 0) {
                while (n7lVar2 != null) {
                    int i = n7lVar2.d;
                    if ((i & 3072) != 0) {
                        if (n7lVar2 != n7lVar && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            ?? T0 = n7lVar2;
                            ?? cilVar = 0;
                            while (T0 != 0) {
                                if (T0 instanceof tmd) {
                                    ((tmd) T0).w(rmdVar);
                                } else if ((T0.d & 2048) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar3 = ((du8) T0).q;
                                    int i2 = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar3 != null) {
                                        if ((n7lVar3.d & 2048) != 0) {
                                            i2++;
                                            cilVar = cilVar;
                                            if (i2 == 1) {
                                                T0 = n7lVar3;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar3);
                                            }
                                        }
                                        n7lVar3 = n7lVar3.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                    }
                    n7lVar2 = n7lVar2.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar2 = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        return rmdVar;
    }

    public final zis f1(guh guhVar) {
        zis zisVar = e1().l;
        if (zisVar != e3o.g) {
            return guhVar == null ? zisVar : zisVar.j(guhVar.y(ln1.x0(this), 0L));
        }
        return guhVar != null ? guhVar.A(ln1.x0(this), false) : cn1.e(0L, bb20.K0(ln1.x0(this).d));
    }

    public final ea3 g1() {
        xs2 xs2Var;
        Object obj;
        if (!this.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = this.b.f;
        bvh bvhVarY0 = ln1.y0(this);
        loop0: while (bvhVarY0 != null) {
            if ((((n7l) bvhVarY0.G.g).e & 8388640) != 0) {
                while (n7lVar != null) {
                    int i = n7lVar.d;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(n7lVar instanceof uyh)) {
                                if (n7lVar instanceof du8) {
                                    n7lVar = null;
                                    for (n7l n7lVar2 = ((du8) n7lVar).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                        if (n7lVar2 instanceof uyh) {
                                            n7lVar = n7lVar2;
                                        }
                                    }
                                } else {
                                    n7lVar = null;
                                }
                            }
                            uyh uyhVar = (uyh) n7lVar;
                            if (uyhVar != null) {
                                return uyhVar;
                            }
                        } else if ((i & 32) != 0) {
                            if (n7lVar instanceof v7l) {
                                obj = n7lVar;
                            } else if (n7lVar instanceof du8) {
                                obj = null;
                                for (n7l n7lVar3 = ((du8) n7lVar).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                    if (n7lVar3 instanceof v7l) {
                                        obj = n7lVar3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            v7l v7lVar = (v7l) obj;
                            if (v7lVar != null) {
                                v7lVar.F();
                            }
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        return null;
    }

    public final and h1() {
        xs2 xs2Var;
        if (!this.o) {
            return and.Inactive;
        }
        gnd gndVarG = ((omd) ((a41) ln1.z0(this)).getFocusOwner()).g();
        if (gndVarG == null) {
            return and.Inactive;
        }
        if (this == gndVarG) {
            return and.Active;
        }
        if (gndVarG.o) {
            if (!gndVarG.b.o) {
                gmg.b("visitAncestors called on an unattached node");
            }
            n7l n7lVar = gndVarG.b.f;
            bvh bvhVarY0 = ln1.y0(gndVarG);
            while (bvhVarY0 != null) {
                if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                    while (n7lVar != null) {
                        if ((n7lVar.d & 1024) != 0) {
                            n7l n7lVarT0 = n7lVar;
                            cil cilVar = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof gnd) {
                                    if (this == ((gnd) n7lVarT0)) {
                                        return and.ActiveParent;
                                    }
                                } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                    int i = 0;
                                    for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                        if ((n7lVar2.d & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                n7lVarT0 = n7lVar2;
                                            } else {
                                                if (cilVar == null) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar.c(n7lVar2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar);
                            }
                        }
                        n7lVar = n7lVar.f;
                    }
                }
                bvhVarY0 = bvhVarY0.w();
                n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
            }
        }
        return and.Inactive;
    }

    public final void i1() {
        int i = fnd.b[h1().ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                return;
            }
            k530.a();
            return;
        }
        els elsVar = new els();
        isg.N(this, new ge(elsVar, this, (byte) 14));
        Object obj = elsVar.b;
        if (obj == null) {
            Intrinsics.l("focusProperties");
            throw null;
        }
        if (((pmd) obj).e()) {
            return;
        }
        ((omd) ((a41) ln1.z0(this)).getFocusOwner()).c(8, true, true);
    }

    public final boolean j1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return e1().a ? c1(i) : szi.H(this, i, new t31(i, (byte) 4));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.euh
    public final void a0(guh guhVar) {
    }
}
