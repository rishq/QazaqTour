package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gvi {
    public final jti a;
    public final aa b;
    public final ywe c;
    public final pri d;
    public final yza e;
    public final ofy f;
    public final io6 g;

    public gvi(jti jtiVar, aa aaVar, ywe yweVar, pri priVar, yza yzaVar, ofy ofyVar, io6 io6Var) {
        jtiVar.getClass();
        yweVar.getClass();
        priVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = jtiVar;
        this.b = aaVar;
        this.c = yweVar;
        this.d = priVar;
        this.e = yzaVar;
        this.f = ofyVar;
        this.g = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(jri jriVar, yk6 yk6Var) {
        qui quiVar;
        if (yk6Var instanceof qui) {
            quiVar = (qui) yk6Var;
            int i = quiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                quiVar.j = i - Level.ALL_INT;
            } else {
                quiVar = new qui(this, yk6Var);
            }
        } else {
            quiVar = new qui(this, yk6Var);
        }
        Object obj = quiVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = quiVar.j;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj3 = ((gct) obj).b;
            return null;
        }
        hzg.W(obj);
        if (this.b.a()) {
            return jriVar;
        }
        uri uriVarW = mri.W(jriVar);
        quiVar.j = 1;
        if (e(uriVarW, quiVar) == obj2) {
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.nri r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.rui
            if (r0 == 0) goto L13
            r0 = r8
            rui r0 = (defpackage.rui) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            rui r0 = new rui
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L77
            goto L68
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            defpackage.hzg.W(r8)
            gct r8 = (defpackage.gct) r8
            java.lang.Object r7 = r8.b
            goto L4e
        L39:
            defpackage.hzg.W(r8)
            g60 r8 = new g60
            r2 = 28
            r8.<init>(r6, r7, r5, r2)
            r0.j = r4
            yza r7 = r6.e
            java.lang.Object r7 = r7.b(r8, r0)
            if (r7 != r1) goto L4e
            goto L67
        L4e:
            java.lang.Throwable r8 = defpackage.gct.b(r7)
            if (r8 != 0) goto L80
            nvi r7 = (defpackage.nvi) r7
            r0.j = r3     // Catch: java.lang.Throwable -> L77
            io6 r8 = r6.g     // Catch: java.lang.Throwable -> L77
            tzf r2 = new tzf     // Catch: java.lang.Throwable -> L77
            r3 = 17
            r2.<init>(r7, r6, r5, r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = defpackage.ln1.K0(r8, r2, r0)     // Catch: java.lang.Throwable -> L77
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            jri r8 = (defpackage.jri) r8     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L6f
            ect r6 = defpackage.gct.c     // Catch: java.lang.Throwable -> L77
            return r8
        L6f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L77
            java.lang.String r7 = "No live share found"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L77
            throw r6     // Catch: java.lang.Throwable -> L77
        L77:
            r6 = move-exception
            ect r7 = defpackage.gct.c
            fct r7 = new fct
            r7.<init>(r6)
            return r7
        L80:
            fct r6 = new fct
            r6.<init>(r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gvi.b(nri, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(jri jriVar, mvi mviVar, yk6 yk6Var) {
        sui suiVar;
        Object fctVar;
        if (yk6Var instanceof sui) {
            suiVar = (sui) yk6Var;
            int i = suiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                suiVar.j = i - Level.ALL_INT;
            } else {
                suiVar = new sui(this, yk6Var);
            }
        } else {
            suiVar = new sui(this, yk6Var);
        }
        Object objH = suiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = suiVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objH);
                Long lG = jriVar.g();
                if (lG == null) {
                    ect ectVar = gct.c;
                    return new fct(new IllegalStateException("Missing RemoteId"));
                }
                long jLongValue = lG.longValue();
                ect ectVar2 = gct.c;
                jti jtiVar = this.a;
                suiVar.j = 1;
                objH = jtiVar.h(jLongValue, mviVar, suiVar);
                if (objH == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objH);
            }
            fctVar = (lbt) objH;
            ect ectVar3 = gct.c;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            return new fct(thB);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(jri jriVar, yk6 yk6Var) {
        tui tuiVar;
        if (yk6Var instanceof tui) {
            tuiVar = (tui) yk6Var;
            int i = tuiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tuiVar.j = i - Level.ALL_INT;
            } else {
                tuiVar = new tui(this, yk6Var);
            }
        } else {
            tuiVar = new tui(this, yk6Var);
        }
        Object objK0 = tuiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tuiVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            so8 so8Var = new so8((Object) jriVar, (Object) this, continuation, (byte) 3);
            tuiVar.j = 1;
            objK0 = ln1.K0(this.g, so8Var, tuiVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(uri uriVar, yk6 yk6Var) {
        vui vuiVar;
        if (yk6Var instanceof vui) {
            vuiVar = (vui) yk6Var;
            int i = vuiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vuiVar.j = i - Level.ALL_INT;
            } else {
                vuiVar = new vui(this, yk6Var);
            }
        } else {
            vuiVar = new vui(this, yk6Var);
        }
        Object objK0 = vuiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vuiVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            snc sncVar = new snc((Object) this, (Object) uriVar, continuation, (byte) 18);
            vuiVar.j = 1;
            objK0 = ln1.K0(this.g, sncVar, vuiVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r14 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof defpackage.wui
            if (r0 == 0) goto L13
            r0 = r14
            wui r0 = (defpackage.wui) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            wui r0 = new wui
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r14)     // Catch: java.lang.Throwable -> L2b
            goto L63
        L2b:
            r0 = move-exception
            r14 = r0
            goto L6a
        L2e:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L34:
            gvi r2 = r0.h
            defpackage.hzg.W(r14)     // Catch: java.lang.Throwable -> L2b
            goto L54
        L3a:
            defpackage.hzg.W(r14)
            ect r14 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2b
            io6 r14 = r13.g     // Catch: java.lang.Throwable -> L2b
            h2f r2 = new h2f     // Catch: java.lang.Throwable -> L2b
            r6 = 23
            r2.<init>(r13, r5, r6)     // Catch: java.lang.Throwable -> L2b
            r0.h = r13     // Catch: java.lang.Throwable -> L2b
            r0.k = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r14 = defpackage.ln1.K0(r14, r2, r0)     // Catch: java.lang.Throwable -> L2b
            if (r14 != r1) goto L53
            goto L62
        L53:
            r2 = r13
        L54:
            jri r14 = (defpackage.jri) r14     // Catch: java.lang.Throwable -> L2b
            if (r14 == 0) goto L66
            r0.h = r5     // Catch: java.lang.Throwable -> L2b
            r0.k = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r14 = r2.a(r14, r0)     // Catch: java.lang.Throwable -> L2b
            if (r14 != r1) goto L63
        L62:
            return r1
        L63:
            jri r14 = (defpackage.jri) r14     // Catch: java.lang.Throwable -> L2b
            goto L67
        L66:
            r14 = r5
        L67:
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2b
            goto L72
        L6a:
            ect r0 = defpackage.gct.c
            fct r0 = new fct
            r0.<init>(r14)
            r14 = r0
        L72:
            java.lang.Throwable r9 = defpackage.gct.b(r14)
            if (r9 != 0) goto L7c
            r5 = r14
            jri r5 = (defpackage.jri) r5
            goto L8d
        L7c:
            ofy r13 = r13.f
            tfj r6 = r13.a()
            r11 = 0
            r12 = 24
            java.lang.String r7 = "LiveShareRepository"
            java.lang.String r8 = "Error getting live share"
            r10 = 0
            defpackage.tfj.k(r6, r7, r8, r9, r10, r11, r12)
        L8d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gvi.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ycd g() {
        return p45.G(new xdd(new t23(this.d.f(), this, (byte) 8), new zui(this, null), (byte) 1), this.g);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var) {
        avi aviVar;
        if (yk6Var instanceof avi) {
            aviVar = (avi) yk6Var;
            int i = aviVar.j;
            if ((i & Level.ALL_INT) != 0) {
                aviVar.j = i - Level.ALL_INT;
            } else {
                aviVar = new avi(this, yk6Var);
            }
        } else {
            aviVar = new avi(this, yk6Var);
        }
        Object objK0 = aviVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aviVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            ea eaVar = new ea(this, continuation, (byte) 10);
            aviVar.j = 1;
            objK0 = ln1.K0(this.g, eaVar, aviVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r0 == r7) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gvi.i(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(yk6 yk6Var) {
        cvi cviVar;
        Object objA;
        if (yk6Var instanceof cvi) {
            cviVar = (cvi) yk6Var;
            int i = cviVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cviVar.j = i - Level.ALL_INT;
            } else {
                cviVar = new cvi(this, yk6Var);
            }
        } else {
            cviVar = new cvi(this, yk6Var);
        }
        Object obj = cviVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cviVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            dvi dviVar = new dvi(this, null);
            ya0 ya0Var = new ya0((Object) this, continuation, (byte) 8);
            cviVar.j = 1;
            objA = this.e.a(dviVar, ya0Var, cviVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        if (gct.b(objA) == null) {
            return (jri) objA;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(jri jriVar, yk6 yk6Var) {
        evi eviVar;
        if (yk6Var instanceof evi) {
            eviVar = (evi) yk6Var;
            int i = eviVar.j;
            if ((i & Level.ALL_INT) != 0) {
                eviVar.j = i - Level.ALL_INT;
            } else {
                eviVar = new evi(this, yk6Var);
            }
        } else {
            eviVar = new evi(this, yk6Var);
        }
        Object objK0 = eviVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eviVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            q1 q1Var = new q1(jriVar, this, null);
            eviVar.j = 1;
            objK0 = ln1.K0(this.g, q1Var, eviVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(jri jriVar, lvi lviVar, yk6 yk6Var) {
        fvi fviVar;
        if (yk6Var instanceof fvi) {
            fviVar = (fvi) yk6Var;
            int i = fviVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fviVar.j = i - Level.ALL_INT;
            } else {
                fviVar = new fvi(this, yk6Var);
            }
        } else {
            fviVar = new fvi(this, yk6Var);
        }
        Object objK0 = fviVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fviVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            unf unfVar = new unf((Object) jriVar, (Object) this, (Object) lviVar, (Continuation) null, (byte) 3);
            fviVar.j = 1;
            objK0 = ln1.K0(this.g, unfVar, fviVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    public final int m(uri uriVar) {
        int iH = this.d.h(uriVar);
        tfj.b(this.f.a(), "LiveShareRepository", d6e.h(iH, "updateLifeline affected ", " rows"), null, 12);
        return iH;
    }

    public final jri n(jri jriVar) {
        Long lG;
        uri uriVarE;
        uri uriVarC;
        long jE = jriVar.e();
        pri priVar = this.d;
        if (jE == 0 && (uriVarC = priVar.c(jriVar.c())) != null) {
            jE = uriVarC.getId();
        }
        long jG = jE;
        if (jG > 0 && m(mri.W(jri.a(jriVar, jG, null, null, null, null, 510))) == 0) {
            jG = 0;
        }
        if (jG == 0 && (lG = jriVar.g()) != null && (uriVarE = priVar.e(lG.longValue())) != null && m(mri.W(jri.a(jriVar, uriVarE.getId(), null, null, null, null, 510))) == 1) {
            jG = uriVarE.getId();
        }
        if (jG == 0) {
            jG = priVar.g(mri.W(jriVar));
        }
        uri uriVarD = priVar.d(jG);
        if (uriVarD != null) {
            return mri.X(uriVarD);
        }
        return null;
    }
}
