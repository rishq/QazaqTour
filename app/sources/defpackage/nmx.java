package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nmx extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final ov9 d;
    public final ssr e;
    public final ymx f;
    public final dte g;
    public final qmx h;
    public final s0o i;
    public final hz0 j;
    public final tfj k;
    public final tb60 l;
    public final yuf m;
    public final xmx n;
    public final sm3 o;
    public final eh4 p;
    public y1x q;
    public boolean r;

    public nmx(ov9 ov9Var, ssr ssrVar, ymx ymxVar, dte dteVar, qmx qmxVar, s0o s0oVar, hz0 hz0Var, tfj tfjVar, tb60 tb60Var, yuf yufVar, xmx xmxVar) {
        ssrVar.getClass();
        ymxVar.getClass();
        dteVar.getClass();
        s0oVar.getClass();
        hz0Var.getClass();
        tfjVar.getClass();
        xmxVar.getClass();
        this.c = new b6x(new omx(new aeq(null), null, null, 510));
        this.d = ov9Var;
        this.e = ssrVar;
        this.f = ymxVar;
        this.g = dteVar;
        this.h = qmxVar;
        this.i = s0oVar;
        this.j = hz0Var;
        this.k = tfjVar;
        this.l = tb60Var;
        this.m = yufVar;
        this.n = xmxVar;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.o = sm3VarI;
        this.p = j740.S(sm3VarI);
    }

    public static jk4 D6(nnx nnxVar, wdq wdqVar, String str, boolean z) {
        jeq jeqVar = wdqVar.b;
        nnx nnxVar2 = wdqVar.a;
        boolean z2 = jeqVar instanceof heq;
        gjx gjxVar = gjx.b;
        ljx ljxVar = ljx.b;
        if (z2 || (jeqVar instanceof ieq)) {
            if (nnxVar.Z(nnxVar2) > 0) {
                return ljxVar;
            }
            if (nnxVar.Z(nnxVar2) < 0) {
                return gjxVar;
            }
            if (nnxVar.equals(nnxVar2)) {
                return new ijx(false);
            }
        } else if (jeqVar instanceof eeq) {
            if (nnxVar.Z(nnxVar2) > 0) {
                return ljxVar;
            }
            if (nnxVar.Z(nnxVar2) < 0) {
                return gjxVar;
            }
            if (nnxVar.equals(nnxVar2)) {
                String str2 = wdqVar.h;
                return (str2 == null || str2.equals(str)) ? new ijx(z) : jjx.b;
            }
        } else {
            if (Intrinsics.f(jeqVar, feq.a)) {
                return kjx.b;
            }
            if (!Intrinsics.f(jeqVar, geq.a)) {
                k530.a();
                return null;
            }
        }
        return null;
    }

    public static void L6(nmx nmxVar, boolean z, boolean z2, int i) {
        Object value;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        y1x y1xVar = nmxVar.q;
        tfj tfjVar = nmxVar.k;
        Continuation continuation = null;
        if (y1xVar != null && y1xVar.isActive()) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "Refresh already in progress, ignoring request", null, 12);
            return;
        }
        if (nmxVar.U4().i) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "Returning from feature benefits screen, shouldn't refresh", null, 12);
            return;
        }
        b6x b6xVar = nmxVar.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((omx) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, qmx.g(nmxVar.U4(), z)));
        nmxVar.q = ln1.f0(a930.G(nmxVar), null, null, new f0(z2, nmxVar, continuation, (byte) 5), 3);
    }

    public final void B6() {
        Object value;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((omx) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, omx.c(U4(), null, null, false, null, false, false, null, false, null, 509)));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: C6, reason: merged with bridge method [inline-methods] */
    public final omx U4() {
        return (omx) this.c.U4();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object E6(d920 d920Var, boolean z, yk6 yk6Var) {
        imx imxVar;
        y2r y2rVarD;
        Object objC;
        d920 d920Var2;
        boolean z2;
        Object value;
        if (yk6Var instanceof imx) {
            imxVar = (imx) yk6Var;
            int i = imxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                imxVar.l = i - Level.ALL_INT;
            } else {
                imxVar = new imx(this, yk6Var);
            }
        } else {
            imxVar = new imx(this, yk6Var);
        }
        Object obj = imxVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = imxVar.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            dte dteVar = this.g;
            ws10 ws10Var = dteVar.b.a.k;
            ws10Var.getClass();
            gjr gjrVar = dteVar.c;
            mnx mnxVar = mnx.INSTANCE;
            bk8 bk8VarC = gjrVar.c(mnxVar);
            String strA = dteVar.e.a(mnxVar);
            if (bk8VarC != null) {
                y2rVarD = bk8VarC.a;
            } else if (ws10Var.i().b) {
                o2r o2rVar = y2r.Companion;
                String strA2 = dteVar.f.a(true);
                o2rVar.getClass();
                y2rVarD = o2r.c(strA2, strA);
            } else {
                o2r o2rVar2 = y2r.Companion;
                String strB = dteVar.b();
                o2rVar2.getClass();
                y2rVarD = o2r.d(strB);
            }
            imxVar.h = d920Var;
            imxVar.i = z;
            imxVar.l = 1;
            objC = ((hnx) this.f).c(y2rVarD, imxVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
            d920Var2 = d920Var;
            z2 = z;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = imxVar.i;
            d920Var2 = imxVar.h;
            hzg.W(obj);
            objC = ((gct) obj).b;
            z2 = z3;
        }
        Throwable thB = gct.b(objC);
        b6x b6xVar = this.c;
        if (thB == null) {
            b6xVar.I4(new u81((Object) this, (Object) d920Var2, objC, z2, (byte) 9));
        } else {
            tfj.k(this.k, "SubscriptionManagementViewModel", "Failed to fetch plus subscription", thB, null, null, 24);
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value, omx.c(U4(), null, null, false, null, false, false, null, false, null, 479)));
            ln1.f0(a930.G(this), null, null, new mtv((Object) this, (Object) fmx.a, continuation, (byte) 23), 3);
        }
        return Unit.a;
    }

    public final void F6(xbc xbcVar) {
        Long l;
        ceq ceqVar = U4().b;
        Long lValueOf = null;
        beq beqVar = ceqVar instanceof beq ? (beq) ceqVar : null;
        if (beqVar != null) {
            ybc ybcVar = U4().h;
            if (ybcVar != null && (l = ybcVar.d) != null) {
                lValueOf = Long.valueOf(gmk.c(l.longValue() / 24.0d));
            }
            this.j.b(xbcVar.a(beqVar.a.a, lValueOf));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [mlx] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v61 */
    public final void G6(hlx hlxVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        nnx nnxVarA;
        Object value8;
        nnx nnxVarA2;
        Object value9;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        byte b = 3;
        ?? r4 = 0;
        if (hlxVar instanceof skx) {
            ln1.f0(a930.G(this), null, null, new mtv((Object) this, (Object) amx.a, (Continuation) r4, (byte) 23), 3);
            return;
        }
        boolean z = hlxVar instanceof elx;
        hz0 hz0Var = this.j;
        if (z) {
            hz0Var.b(tgx.b.a);
            if (U4().h != null) {
                F6(wbc.a);
                return;
            }
            return;
        }
        boolean z2 = hlxVar instanceof zkx;
        tfj tfjVar = this.k;
        s0o s0oVar = this.i;
        if (z2) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "handlePrimaryCtaClick", null, 12);
            if (!s0oVar.isConnected()) {
                do {
                    value9 = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value9, omx.c(U4(), null, yd9.a, false, null, false, false, null, false, null, 509)));
                return;
            }
            ceq ceqVar = U4().b;
            beq beqVar = ceqVar instanceof beq ? (beq) ceqVar : null;
            if (beqVar != null) {
                wdq wdqVar = beqVar.b;
                wdq wdqVar2 = beqVar.a;
                jeq jeqVar = wdqVar2.b;
                nnx nnxVar = wdqVar2.a;
                if (jeqVar != null) {
                    if ((jeqVar instanceof ieq) || (jeqVar instanceof heq)) {
                        nnx nnxVarG = s7j.G(nnxVar);
                        nnxVarG.getClass();
                        hz0Var.b(new keq(uhj.I(nnxVarG)));
                    } else if (jeqVar instanceof eeq) {
                        if (wdqVar == null) {
                            nnxVar.getClass();
                            hz0Var.b(new dct(uhj.I(nnxVar)));
                        } else {
                            nnxVar.getClass();
                            hz0Var.b(new h9x(uhj.I(nnxVar)));
                        }
                    }
                }
                if (wdqVar == null || (nnxVarA2 = wdqVar.a()) == null) {
                    nnxVarA2 = wdqVar2.a();
                }
                H6(nnxVarA2, beqVar);
                return;
            }
            return;
        }
        if (hlxVar instanceof flx) {
            if (!s0oVar.isConnected()) {
                do {
                    value8 = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value8, omx.c(U4(), null, yd9.a, false, null, false, false, null, false, null, 509)));
                return;
            }
            ceq ceqVar2 = U4().b;
            beq beqVar2 = ceqVar2 instanceof beq ? (beq) ceqVar2 : null;
            if (beqVar2 != null) {
                wdq wdqVar3 = beqVar2.a;
                if (wdqVar3.b instanceof eeq) {
                    nnx nnxVarG2 = s7j.G(wdqVar3.a);
                    nnxVarG2.getClass();
                    hz0Var.b(new keq(uhj.I(nnxVarG2)));
                }
                wdq wdqVar4 = beqVar2.b;
                if (wdqVar4 == null || (nnxVarA = wdqVar4.a()) == null) {
                    nnxVarA = wdqVar3.a();
                }
                H6(s7j.G(nnxVarA), beqVar2);
                return;
            }
            return;
        }
        if (hlxVar instanceof tkx) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "handleCancelSubscription", null, 12);
            ceq ceqVar3 = U4().b;
            beq beqVar3 = ceqVar3 instanceof beq ? (beq) ceqVar3 : null;
            if (beqVar3 != null) {
                wdq wdqVar5 = beqVar3.a;
                nnx nnxVar2 = wdqVar5.a;
                oa3 oa3Var = wdqVar5.d;
                nnxVar2.getClass();
                hz0Var.b(new p64(uhj.I(nnxVar2)));
                if (!s0oVar.isConnected()) {
                    do {
                        value7 = e6xVar.getValue();
                        ((omx) b6xVar.U4()).getClass();
                    } while (!e6xVar.k(value7, omx.c(U4(), null, yd9.a, false, null, false, false, null, false, null, 509)));
                    return;
                }
                int i = hmx.a[beqVar3.e.ordinal()];
                if (i == 1) {
                    do {
                        value6 = e6xVar.getValue();
                        ((omx) b6xVar.U4()).getClass();
                    } while (!e6xVar.k(value6, omx.c(U4(), null, null, false, null, true, false, null, false, null, 495)));
                    ln1.f0(a930.G(this), null, null, new dpu((Object) beqVar3, false, (Object) this, (Continuation) r4, (byte) 6), 3);
                    return;
                }
                if (i != 2) {
                    if (i == 3) {
                        J6(new gec(nnxVar2, oa3Var.b, false));
                        return;
                    } else {
                        k530.a();
                        return;
                    }
                }
                String str = beqVar3.d;
                if (str != null) {
                    J6(new afc(nnxVar2, oa3Var.b, str));
                    return;
                }
                return;
            }
            return;
        }
        if (hlxVar instanceof xkx) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "handleInfoDialogCtaClick", null, 12);
            ln1.f0(a930.G(this), null, null, new moq(this, r4, (byte) 17), 3);
            return;
        }
        if (hlxVar instanceof ykx) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "handleInfoDialogDismiss", null, 12);
            B6();
            ceq ceqVar4 = U4().b;
            return;
        }
        if (hlxVar instanceof dlx) {
            do {
                value5 = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value5, omx.c(U4(), null, null, false, null, false, false, null, false, null, 255)));
            return;
        }
        if (hlxVar instanceof vkx) {
            F6(ubc.a);
            ?? mlxVar = new mlx(this, (byte) 4);
            ceq ceqVar5 = U4().b;
            r4 = ceqVar5 instanceof beq ? (beq) ceqVar5 : 0;
            if (r4 != 0) {
                mlxVar.invoke(r4);
                return;
            }
            return;
        }
        if (hlxVar instanceof wkx) {
            acc accVar = (acc) this.l.c;
            accVar.a.setValue(accVar, acc.b[0], Boolean.TRUE);
            F6(vbc.a);
            b6xVar.I4(new mlx(this, b));
            return;
        }
        if (!(hlxVar instanceof glx)) {
            if (hlxVar instanceof blx) {
                tfj.k(this.k, "SubscriptionManagementViewModel", "Purchase error: " + ((blx) hlxVar).a, null, null, null, 28);
                do {
                    value2 = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value2, qmx.f(U4())));
                return;
            }
            if (hlxVar instanceof clx) {
                L6(this, false, false, 2);
                return;
            }
            if (hlxVar instanceof ukx) {
                do {
                    value = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, qmx.i(U4(), false)));
                return;
            }
            if (hlxVar instanceof alx) {
                L6(this, true, false, 2);
                return;
            } else {
                k530.a();
                return;
            }
        }
        qn10 qn10Var = ((glx) hlxVar).a;
        tfj.i(tfjVar, "SubscriptionManagementViewModel", "handleUpsellResultReceived: " + qn10Var, null, 12);
        if (qn10Var instanceof ln10) {
            do {
                value4 = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value4, omx.c(U4(), null, null, false, null, false, false, null, false, null, 495)));
            return;
        }
        if (qn10Var.equals(mn10.INSTANCE)) {
            tfj.i(tfjVar, "SubscriptionManagementViewModel", "dismissed upsell after error " + qn10Var, null, 12);
            do {
                value3 = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value3, omx.c(U4(), null, null, false, null, false, false, null, false, null, 495)));
            return;
        }
        if (!(qn10Var instanceof pn10)) {
            k530.a();
            return;
        }
        L6(this, false, false, 3);
        if (U4().i) {
            K6();
        }
    }

    public final void H6(nnx nnxVar, beq beqVar) {
        Object value;
        omx omxVarU4;
        Object value2;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        smx smxVar = beqVar.e;
        Continuation continuation = null;
        if (smxVar == smx.Android) {
            do {
                value = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
                omxVarU4 = U4();
                omxVarU4.getClass();
                ceq ceqVar = omxVarU4.b;
                if (ceqVar != null && (ceqVar instanceof beq)) {
                    omxVarU4 = omx.c(omxVarU4, null, null, false, null, true, false, null, false, null, 495);
                }
            } while (!e6xVar.k(value, omxVarU4));
            ln1.f0(a930.G(this), null, null, new kmx(this, nnxVar, null), 3);
            return;
        }
        wdq wdqVar = beqVar.a;
        boolean z = beqVar.b != null;
        String str = wdqVar.h;
        if (str == null) {
            str = "";
        }
        jk4 jk4VarD6 = D6(nnxVar, wdqVar, str, z);
        if (jk4VarD6 != null) {
            if (iz4.j(ljx.b, gjx.b).contains(jk4VarD6)) {
                ln1.f0(a930.G(this), null, null, new mtv((Object) this, (Object) new gmx(nnxVar), continuation, (byte) 23), 3);
                return;
            }
            if ((jk4VarD6 instanceof ijx) && smxVar == smx.Web) {
                ln1.f0(a930.G(this), null, null, new k3v(this, beqVar, jk4VarD6, continuation, (byte) 18), 3);
                return;
            }
            ae9 ae9VarD = qmx.d(smxVar, jk4VarD6);
            if (ae9VarD != null) {
                do {
                    value2 = e6xVar.getValue();
                    ((omx) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value2, omx.c(U4(), null, ae9VarD, false, null, false, false, null, false, null, 493)));
            }
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (E6((defpackage.d920) r1, r4, r2) == r3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I6(defpackage.j920 r21, defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nmx.I6(j920, yk6):java.lang.Object");
    }

    public final void J6(ffc ffcVar) {
        Object value;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((omx) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, omx.c(U4(), null, null, false, null, false, false, null, true, null, 383)));
        ln1.f0(a930.G(this), null, null, new mtv((Object) this, (Object) new emx(new mgx(ffcVar)), (Continuation) null, (byte) 23), 3);
    }

    public final void K6() {
        Object value;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((omx) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, omx.c(U4(), null, null, false, null, false, false, null, false, null, 383)));
        ln1.f0(a930.G(this), null, null, new mtv((Object) this, (Object) new emx(new igx(null)), (Continuation) null, (byte) 23), 3);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object M6(y20 y20Var, nnx nnxVar, yk6 yk6Var) {
        mmx mmxVar;
        boolean z;
        y20 y20Var2;
        Object value;
        Object value2;
        omx omxVarU4;
        Object qrrVar;
        Object value3;
        omx omxVarU5;
        nnx nnxVar2 = nnxVar;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        if (yk6Var instanceof mmx) {
            mmxVar = (mmx) yk6Var;
            int i = mmxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mmxVar.l = i - Level.ALL_INT;
            } else {
                mmxVar = new mmx(this, yk6Var);
            }
        } else {
            mmxVar = new mmx(this, yk6Var);
        }
        mmx mmxVar2 = mmxVar;
        Object objA = mmxVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mmxVar2.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objA);
            ceq ceqVar = U4().b;
            beq beqVar = ceqVar instanceof beq ? (beq) ceqVar : null;
            if (beqVar != null) {
                z = (beqVar.a.b instanceof eeq) && beqVar.b != null;
            } else {
                z = false;
            }
            UpsellTrigger.GenericWithParams.SubscriptionManagement subscriptionManagement = new UpsellTrigger.GenericWithParams.SubscriptionManagement(nnxVar2);
            mmxVar2.h = y20Var;
            mmxVar2.i = nnxVar2;
            mmxVar2.l = 1;
            objA = this.e.a(y20Var, subscriptionManagement.c, true, z, mmxVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            y20Var2 = y20Var;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nnxVar2 = mmxVar2.i;
            y20Var2 = mmxVar2.h;
            hzg.W(objA);
        }
        nnx nnxVar3 = nnxVar2;
        hsr hsrVar = (hsr) objA;
        if (hsrVar instanceof csr) {
            Function0 function0 = ((csr) hsrVar).a;
            String strA = y20Var2.a();
            int i3 = 0;
            Class<nmx> cls = nmx.class;
            this.e.c(new jxw(0, this, cls, "showLoading", "showLoading()V", i3, (byte) 8), new ylx(1, this, cls, "onPurchaseOutcome", "onPurchaseOutcome(Lcom/alltrails/infra/purchases/domain/purchasemanager/PurchasingDelegate$PurchaseOutcome;)V", i3, (byte) 1));
            ceq ceqVar2 = U4().b;
            beq beqVar2 = ceqVar2 instanceof beq ? (beq) ceqVar2 : null;
            if (beqVar2 != null) {
                wdq wdqVar = beqVar2.a;
                jk4 jk4VarD6 = D6(nnxVar3, wdqVar, strA, beqVar2.b != null);
                if (jk4VarD6 != null) {
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value3 = e6xVar2.getValue();
                        ((omx) b6xVar.U4()).getClass();
                        omxVarU5 = U4();
                        omxVarU5.getClass();
                    } while (!e6xVar2.k(value3, omx.c(omxVarU5, null, null, false, new xqr(nnxVar3, jk4VarD6), false, false, null, false, null, 487)));
                    if (jk4VarD6.a) {
                        ((ba20) ((qvy) this.d.c).c).getClass();
                    }
                }
                if ((jk4VarD6 instanceof ijx) || Intrinsics.f(jk4VarD6, kjx.b)) {
                    qrrVar = new qrr(function0);
                } else if (Intrinsics.f(jk4VarD6, ljx.b) || Intrinsics.f(jk4VarD6, gjx.b)) {
                    qrrVar = new gmx(nnxVar3);
                } else if (Intrinsics.f(jk4VarD6, jjx.b)) {
                    String str = wdqVar.h;
                    if (str != null) {
                        qrrVar = new cmx(str);
                    } else {
                        qrrVar = null;
                    }
                } else if (Intrinsics.f(jk4VarD6, ejx.b)) {
                    String str2 = beqVar2.d;
                    if (str2 != null) {
                        qrrVar = new cmx(str2);
                    } else {
                        qrrVar = null;
                    }
                } else {
                    tfj.k(this.k, "SubscriptionManagementViewModel", "Invalid state for purchase flow: " + nnxVar3 + ", " + beqVar2, null, null, null, 28);
                    qrrVar = fmx.a;
                }
                if (qrrVar != null) {
                    ln1.f0(a930.G(this), null, null, new mtv((Object) this, qrrVar, continuation, (byte) 23), 3);
                }
            }
        } else if ((hsrVar instanceof fsr) || (hsrVar instanceof esr) || ((hsrVar instanceof gsr) && (((gsr) hsrVar).a instanceof gqr))) {
            do {
                value = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value, qmx.i(U4(), true)));
        } else {
            do {
                value2 = e6xVar.getValue();
                ((omx) b6xVar.U4()).getClass();
                omxVarU4 = U4();
                hsrVar.getClass();
                omxVarU4.getClass();
            } while (!e6xVar.k(value2, omx.c(omxVarU4, null, xd9.a, false, null, false, false, null, false, null, 493)));
        }
        return Unit.a;
    }
}
