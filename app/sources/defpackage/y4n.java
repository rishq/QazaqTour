package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y4n {
    public static final ugl a;

    static {
        ugl uglVar = ign.a;
        a = new ugl();
    }

    public static final void a(n7l n7lVar, int i, int i2) {
        if (!(n7lVar instanceof du8)) {
            b(n7lVar, i & n7lVar.d, i2);
            return;
        }
        du8 du8Var = (du8) n7lVar;
        int i3 = du8Var.p;
        b(n7lVar, i3 & i, i2);
        int i4 = (~i3) & i;
        for (n7l n7lVar2 = du8Var.q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
            a(n7lVar2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(n7l n7lVar, int i, int i2) {
        if (i2 != 0 || n7lVar.R0()) {
            if ((i & 2) != 0 && (n7lVar instanceof suh)) {
                a930.H((suh) n7lVar);
                if (i2 == 2) {
                    ln1.w0(n7lVar, 2).u1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                ln1.y0(n7lVar).F();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                ln1.y0(n7lVar).W(false);
            }
            if ((i & 256) != 0 && (n7lVar instanceof w0f)) {
                if (i2 == 1) {
                    bvh bvhVarY0 = ln1.y0(n7lVar);
                    bvhVarY0.d0(bvhVarY0.Q + 1);
                } else if (i2 == 2) {
                    bvh bvhVarY1 = ln1.y0(n7lVar);
                    bvhVarY1.d0(bvhVarY1.Q - 1);
                }
                if (i2 != 2) {
                    bvh bvhVarY2 = ln1.y0(n7lVar);
                    if (bvhVarY2.Q != 0 && !bvhVarY2.q() && !bvhVarY2.r() && !bvhVarY2.P) {
                        a41 a41Var = (a41) evh.a(bvhVarY2);
                        fzq fzqVar = (fzq) a41Var.i1.f;
                        if (bvhVarY2.Q > 0) {
                            ((cil) fzqVar.c).c(bvhVarY2);
                            bvhVarY2.P = true;
                        }
                        a41Var.E(null);
                    }
                }
            }
            if ((i & 4) != 0 && (n7lVar instanceof xr9)) {
                hzg.y((xr9) n7lVar);
            }
            if ((i & 8) != 0 && (n7lVar instanceof zhv)) {
                ln1.y0(n7lVar).s = true;
            }
            if ((i & 64) != 0 && (n7lVar instanceof v3p)) {
                fvh fvhVar = ln1.y0((v3p) n7lVar).H;
                fvhVar.p.R0();
                jkj jkjVar = fvhVar.q;
                if (jkjVar != null) {
                    jkjVar.M0();
                }
            }
            if ((i & 2048) != 0 && (n7lVar instanceof tmd)) {
                tmd tmdVar = (tmd) n7lVar;
                v54.b = null;
                tmdVar.w(v54.a);
                if (v54.b != null) {
                    n7l n7lVar2 = (n7l) tmdVar;
                    if (!n7lVar2.b.o) {
                        gmg.b("visitChildren called on an unattached node");
                    }
                    cil cilVar = new cil(new n7l[16]);
                    n7l n7lVar3 = n7lVar2.b;
                    n7l n7lVar4 = n7lVar3.g;
                    if (n7lVar4 == null) {
                        ln1.g(cilVar, n7lVar3);
                    } else {
                        cilVar.c(n7lVar4);
                    }
                    while (true) {
                        int i3 = cilVar.d;
                        if (i3 == 0) {
                            break;
                        }
                        n7l n7lVarT0 = (n7l) cilVar.n(i3 - 1);
                        if ((n7lVarT0.e & 1024) == 0) {
                            ln1.g(cilVar, n7lVarT0);
                        } else {
                            while (n7lVarT0 != null) {
                                if ((n7lVarT0.d & 1024) != 0) {
                                    cil cilVar2 = null;
                                    while (n7lVarT0 != null) {
                                        if (n7lVarT0 instanceof gnd) {
                                            gnd gndVar = (gnd) n7lVarT0;
                                            cmd cmdVar = ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).d;
                                            if (cmdVar.c.a(gndVar)) {
                                                cmdVar.a();
                                            }
                                        } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                            int i4 = 0;
                                            for (n7l n7lVar5 = ((du8) n7lVarT0).q; n7lVar5 != null; n7lVar5 = n7lVar5.g) {
                                                if ((n7lVar5.d & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        n7lVarT0 = n7lVar5;
                                                    } else {
                                                        if (cilVar2 == null) {
                                                            cilVar2 = new cil(new n7l[16]);
                                                        }
                                                        if (n7lVarT0 != null) {
                                                            cilVar2.c(n7lVarT0);
                                                            n7lVarT0 = null;
                                                        }
                                                        cilVar2.c(n7lVar5);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        n7lVarT0 = ln1.t0(cilVar2);
                                    }
                                    break;
                                }
                                n7lVarT0 = n7lVarT0.g;
                            }
                        }
                    }
                }
            }
            if ((i & 4096) != 0 && (n7lVar instanceof tld)) {
                tld tldVar = (tld) n7lVar;
                cmd cmdVar2 = ((omd) ((a41) ln1.z0(tldVar)).getFocusOwner()).d;
                if (cmdVar2.d.a(tldVar)) {
                    cmdVar2.a();
                }
            }
            if ((i & 2097152) != 0 && (n7lVar instanceof jjg) && i2 == 2) {
                ((jjg) n7lVar).y0();
            }
        }
    }

    public static final void c(n7l n7lVar) {
        if (!n7lVar.o) {
            gmg.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(n7lVar, -1, 0);
    }

    public static final int d(m7l m7lVar) {
        int i = m7lVar instanceof quh ? 3 : 1;
        if (m7lVar instanceof wr9) {
            i |= 4;
        }
        if (m7lVar instanceof xhv) {
            i |= 8;
        }
        if (m7lVar instanceof atq) {
            i |= 16;
        }
        if (m7lVar instanceof f5o) {
            i |= 256;
        }
        if (m7lVar instanceof u3p) {
            i |= 64;
        }
        return m7lVar instanceof gl3 ? 524288 | i : i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0055  */
    /* JADX WARN: Code duplicated, block: B:43:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x006d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0073  */
    /* JADX WARN: Code duplicated, block: B:58:0x0079  */
    /* JADX WARN: Code duplicated, block: B:61:0x0081  */
    /* JADX WARN: Code duplicated, block: B:64:0x0088  */
    /* JADX WARN: Code duplicated, block: B:67:0x008f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0096  */
    public static final int e(n7l n7lVar) {
        int i;
        int i2 = n7lVar.d;
        if (i2 != 0) {
            return i2;
        }
        Class clsS = nie.s(n7lVar);
        ugl uglVar = a;
        int iD = uglVar.d(clsS);
        if (iD >= 0) {
            return uglVar.c[iD];
        }
        int i3 = n7lVar instanceof suh ? 3 : 1;
        if (n7lVar instanceof xr9) {
            i3 |= 4;
        }
        if (n7lVar instanceof zhv) {
            i3 |= 8;
        }
        if (n7lVar instanceof vsq) {
            i3 |= 16;
        }
        if (n7lVar instanceof v7l) {
            i3 |= 32;
        }
        if (n7lVar instanceof v3p) {
            i3 |= 64;
        }
        if (!(n7lVar instanceof e6o)) {
            if (n7lVar instanceof euh) {
                i = 4194432;
            } else if (n7lVar instanceof sok) {
                i3 |= 128;
            }
            if (n7lVar instanceof w0f) {
                i3 |= 256;
            }
            if (n7lVar instanceof gnd) {
                i3 |= 1024;
            }
            if (n7lVar instanceof tmd) {
                i3 |= 2048;
            }
            if (n7lVar instanceof tld) {
                i3 |= 4096;
            }
            if (n7lVar instanceof ohh) {
                i3 |= 8192;
            }
            if (n7lVar instanceof ewt) {
                i3 |= 16384;
            }
            if (n7lVar instanceof fm5) {
                i3 |= 32768;
            }
            if (n7lVar instanceof fr00) {
                i3 |= 262144;
            }
            if (n7lVar instanceof gl3) {
                i3 |= 524288;
            }
            if (n7lVar instanceof jjg) {
                i3 |= 2097152;
            }
            if (n7lVar instanceof uyh) {
                i3 |= 8388608;
            }
            uglVar.g(i3, clsS);
            return i3;
        }
        i = 4194304;
        i3 |= i;
        if (n7lVar instanceof w0f) {
            i3 |= 256;
        }
        if (n7lVar instanceof gnd) {
            i3 |= 1024;
        }
        if (n7lVar instanceof tmd) {
            i3 |= 2048;
        }
        if (n7lVar instanceof tld) {
            i3 |= 4096;
        }
        if (n7lVar instanceof ohh) {
            i3 |= 8192;
        }
        if (n7lVar instanceof ewt) {
            i3 |= 16384;
        }
        if (n7lVar instanceof fm5) {
            i3 |= 32768;
        }
        if (n7lVar instanceof fr00) {
            i3 |= 262144;
        }
        if (n7lVar instanceof gl3) {
            i3 |= 524288;
        }
        if (n7lVar instanceof jjg) {
            i3 |= 2097152;
        }
        if (n7lVar instanceof uyh) {
            i3 |= 8388608;
        }
        uglVar.g(i3, clsS);
        return i3;
    }

    public static final int f(n7l n7lVar) {
        if (!(n7lVar instanceof du8)) {
            return e(n7lVar);
        }
        du8 du8Var = (du8) n7lVar;
        int iF = du8Var.p;
        for (n7l n7lVar2 = du8Var.q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
            iF |= f(n7lVar2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
