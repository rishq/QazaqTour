package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r4n implements s4n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.s4n
    public final boolean b(n7l n7lVar) {
        ?? cilVar = 0;
        while (true) {
            int i = 0;
            if (n7lVar == 0) {
                return false;
            }
            if (n7lVar instanceof vsq) {
                ((vsq) n7lVar).B();
            } else if ((n7lVar.d & 16) != 0 && (n7lVar instanceof du8)) {
                n7l n7lVar2 = ((du8) n7lVar).q;
                cilVar = cilVar;
                n7lVar = n7lVar;
                while (n7lVar2 != null) {
                    if ((n7lVar2.d & 16) != 0) {
                        i++;
                        cilVar = cilVar;
                        if (i == 1) {
                            n7lVar = n7lVar2;
                        } else {
                            if (cilVar == 0) {
                                cilVar = new cil(new n7l[16]);
                            }
                            if (n7lVar != 0) {
                                cilVar.c(n7lVar);
                                n7lVar = 0;
                            }
                            cilVar.c(n7lVar2);
                        }
                    }
                    n7lVar2 = n7lVar2.g;
                    cilVar = cilVar;
                    n7lVar = n7lVar;
                }
                if (i == 1) {
                }
            }
            n7lVar = ln1.t0(cilVar);
        }
    }

    @Override // defpackage.s4n
    public final int d() {
        return 16;
    }

    @Override // defpackage.s4n
    public final void r(bvh bvhVar, long j, bvf bvfVar, int i, boolean z) {
        bvhVar.B(j, bvfVar, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [n7l] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // defpackage.s4n
    public final boolean w(bvf bvfVar, bvh bvhVar) {
        w4n w4nVar = (w4n) bvhVar.G.e;
        w4nVar.getClass();
        n7l n7lVarK1 = w4nVar.k1(y4n.g(16));
        if (n7lVarK1 != null && n7lVarK1.o) {
            if (!n7lVarK1.b.o) {
                gmg.b("visitLocalDescendants called on an unattached node");
            }
            n7l n7lVar = n7lVarK1.b;
            if ((n7lVar.e & 16) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 16) != 0) {
                        ?? T0 = n7lVar;
                        ?? cilVar = 0;
                        while (T0 != 0) {
                            if (T0 instanceof vsq) {
                                if (((vsq) T0).K0()) {
                                    bvfVar.d = bvfVar.b.h() - 1;
                                    return true;
                                }
                            } else if ((T0.d & 16) != 0 && (T0 instanceof du8)) {
                                n7l n7lVar2 = ((du8) T0).q;
                                int i = 0;
                                T0 = T0;
                                cilVar = cilVar;
                                while (n7lVar2 != null) {
                                    if ((n7lVar2.d & 16) != 0) {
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
                    n7lVar = n7lVar.g;
                }
            }
        }
        return false;
    }

    @Override // defpackage.s4n
    public final boolean x(bvh bvhVar) {
        return true;
    }
}
