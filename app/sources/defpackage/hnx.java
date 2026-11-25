package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.infra.plus.upsell.domain.e0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hnx implements ymx {
    public final xmx a;
    public final dte b;
    public final bte c;
    public final tfj d;
    public final j9t e;
    public final hys f;

    public hnx(xmx xmxVar, dte dteVar, bte bteVar, tfj tfjVar, j9t j9tVar, hys hysVar) {
        xmxVar.getClass();
        dteVar.getClass();
        bteVar.getClass();
        tfjVar.getClass();
        this.a = xmxVar;
        this.b = dteVar;
        this.c = bteVar;
        this.d = tfjVar;
        this.e = j9tVar;
        this.f = hysVar;
    }

    public static y20 f(List list, nnx nnxVar) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            y20.Companion.getClass();
        } while (!Intrinsics.f(b20.a((y20) next), nnxVar));
        y20 y20Var = (y20) next;
        return y20Var == null ? (y20) CollectionsKt.firstOrNull(list) : y20Var;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(UpsellTrigger upsellTrigger, List list, yk6 yk6Var) {
        zmx zmxVar;
        Comparable comparableA;
        y20 y20VarF;
        if (yk6Var instanceof zmx) {
            zmxVar = (zmx) yk6Var;
            int i = zmxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                zmxVar.l = i - Level.ALL_INT;
            } else {
                zmxVar = new zmx(this, yk6Var);
            }
        } else {
            zmxVar = new zmx(this, yk6Var);
        }
        Object obj = zmxVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zmxVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            if (list.isEmpty()) {
                return null;
            }
            nnx nnxVarA = e0.a(upsellTrigger);
            if (nnxVarA != null && (y20VarF = f(list, nnxVarA)) != null) {
                return y20VarF;
            }
            Iterator it = list.iterator();
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                y20 y20Var = (y20) next;
                y20.Companion.getClass();
                y20Var.getClass();
                if (y20Var instanceof e20) {
                    if (!z) {
                        z = true;
                        obj2 = next;
                    }
                }
                obj2 = null;
                break;
            }
            y20 y20Var2 = (y20) obj2;
            if (y20Var2 != null) {
                return y20Var2;
            }
            zmxVar.h = this;
            zmxVar.i = list;
            zmxVar.l = 1;
            if (upsellTrigger instanceof UpsellTrigger.Feature) {
                comparableA = this.c.a(((UpsellTrigger.Feature) upsellTrigger).getB(), zmxVar);
                if (comparableA != vo6.COROUTINE_SUSPENDED) {
                    comparableA = (nnx) comparableA;
                }
            } else if (upsellTrigger instanceof UpsellTrigger.Behavioral) {
                UpsellTrigger.Behavioral behavioral = (UpsellTrigger.Behavioral) upsellTrigger;
                comparableA = (behavioral == UpsellTrigger.Behavioral.BackpackingTrailSaved || behavioral == UpsellTrigger.Behavioral.BackpackingTrailDownloaded) ? lnx.INSTANCE : mnx.INSTANCE;
            } else if ((upsellTrigger instanceof UpsellTrigger.Generic) || (upsellTrigger instanceof UpsellTrigger.GenericWithParams)) {
                f3r f3rVarC = this.b.c();
                if (f3rVarC instanceof b3r) {
                    comparableA = mnx.INSTANCE;
                } else {
                    if (f3rVarC instanceof e3r) {
                        comparableA = lnx.INSTANCE;
                    } else {
                        tfj.k(this.d, "SubscriptionSourceDelegate", "Ineligible user attempted to resolve implied tier", null, null, null, 28);
                        obj = null;
                    }
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (!(upsellTrigger instanceof UpsellTrigger.Unknown) && !(upsellTrigger instanceof UpsellTrigger.BehavioralWithParams)) {
                    k530.a();
                    return null;
                }
                comparableA = mnx.INSTANCE;
            }
            obj = comparableA;
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = zmxVar.i;
            this = zmxVar.h;
            hzg.W(obj);
        }
        this.getClass();
        return f(list, (nnx) obj);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:64:0x019a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(UpsellTrigger upsellTrigger, yk6 yk6Var) {
        anx anxVar;
        els elsVar;
        nnx nnxVarA;
        y2r y2rVar;
        nnx nnxVarA2;
        nnx nnxVarA3;
        Object objE;
        els elsVar2;
        UpsellTrigger upsellTrigger2;
        int i;
        els elsVar3;
        els elsVar4;
        els elsVar5;
        els elsVar6;
        vei veiVarB;
        y2r y2rVar2;
        y2r y2rVar3;
        if (yk6Var instanceof anx) {
            anxVar = (anx) yk6Var;
            int i2 = anxVar.o;
            if ((i2 & Level.ALL_INT) != 0) {
                anxVar.o = i2 - Level.ALL_INT;
            } else {
                anxVar = new anx(this, yk6Var);
            }
        } else {
            anxVar = new anx(this, yk6Var);
        }
        Object objD = anxVar.m;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = anxVar.o;
        tfj tfjVar = this.d;
        if (i3 != 0) {
            if (i3 == 1) {
                i = anxVar.l;
                elsVar3 = anxVar.k;
                elsVar2 = anxVar.j;
                elsVar = anxVar.i;
                upsellTrigger2 = anxVar.h;
                hzg.W(objD);
            } else {
                if (i3 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                elsVar4 = anxVar.k;
                elsVar5 = anxVar.j;
                elsVar6 = anxVar.i;
                hzg.W(objD);
            }
            elsVar4.b = objD;
            tfj.i(tfjVar, "SubscriptionSourceDelegate", "resolved offers - Plus: " + elsVar6.b + ", Peak: " + elsVar5.b, null, 12);
            veiVarB = a.b();
            y2rVar2 = (y2r) elsVar6.b;
            if (y2rVar2 != null) {
                veiVarB.add(y2rVar2);
            }
            y2rVar3 = (y2r) elsVar5.b;
            if (y2rVar3 != null) {
                veiVarB.add(y2rVar3);
            }
            return a.a(veiVarB);
        }
        hzg.W(objD);
        boolean z = upsellTrigger instanceof UpsellTrigger.GenericWithParams.SubscriptionManagement;
        f3r f3rVarC = this.b.c();
        tfj.i(tfjVar, "SubscriptionSourceDelegate", "User upsell state: " + f3rVarC, null, 12);
        elsVar = new els();
        els elsVar7 = new els();
        if (upsellTrigger instanceof UpsellTrigger.GenericWithParams.WithCustomOffers) {
            return ((UpsellTrigger.GenericWithParams.ReiDiscountClaim) ((UpsellTrigger.GenericWithParams.WithCustomOffers) upsellTrigger)).b;
        }
        if (!f3rVarC.equals(c3r.a)) {
            if (f3rVarC instanceof b3r) {
                b3r b3rVar = (b3r) f3rVarC;
                elsVar.b = b3rVar.a;
                y2rVar = b3rVar.b;
                elsVar7.b = y2rVar;
            } else if (f3rVarC instanceof e3r) {
                if (z && (nnxVarA3 = e0.a(upsellTrigger)) != null) {
                    onx.Companion.getClass();
                    if (Intrinsics.f(nnxVarA3, mnx.INSTANCE)) {
                        elsVar.b = ((e3r) f3rVarC).b;
                        elsVar7.b = null;
                    }
                }
                elsVar.b = null;
                y2rVar = ((e3r) f3rVarC).a;
                elsVar7.b = y2rVar;
            } else {
                if (!(f3rVarC instanceof d3r)) {
                    k530.a();
                    return null;
                }
                if (!z || (nnxVarA2 = e0.a(upsellTrigger)) == null) {
                    if (z && (nnxVarA = e0.a(upsellTrigger)) != null) {
                        onx.Companion.getClass();
                        if (Intrinsics.f(nnxVarA, lnx.INSTANCE)) {
                            elsVar.b = null;
                            y2rVar = ((d3r) f3rVarC).b;
                            elsVar7.b = y2rVar;
                        }
                    }
                    elsVar.b = null;
                    elsVar7.b = null;
                } else {
                    onx.Companion.getClass();
                    if (Intrinsics.f(nnxVarA2, mnx.INSTANCE)) {
                        elsVar.b = ((d3r) f3rVarC).a;
                        elsVar7.b = null;
                    } else {
                        if (z) {
                            onx.Companion.getClass();
                            if (Intrinsics.f(nnxVarA, lnx.INSTANCE)) {
                                elsVar.b = null;
                                y2rVar = ((d3r) f3rVarC).b;
                                elsVar7.b = y2rVar;
                            }
                        }
                        elsVar.b = null;
                        elsVar7.b = null;
                    }
                }
            }
            tfj.i(tfjVar, "SubscriptionSourceDelegate", "User eligible for offers -  Plus: " + elsVar.b + ", Peak: " + y2rVar, null, 12);
            y2r y2rVar4 = (y2r) elsVar.b;
            anxVar.h = upsellTrigger;
            anxVar.i = elsVar;
            anxVar.j = elsVar7;
            anxVar.k = elsVar;
            anxVar.l = z ? 1 : 0;
            anxVar.o = 1;
            objE = e(upsellTrigger, y2rVar4, anxVar);
            if (objE != obj) {
                elsVar2 = elsVar7;
                upsellTrigger2 = upsellTrigger;
                i = z ? 1 : 0;
                objD = objE;
                elsVar3 = elsVar;
            }
            return obj;
        }
        elsVar.b = null;
        elsVar7.b = null;
        y2rVar = null;
        tfj.i(tfjVar, "SubscriptionSourceDelegate", "User eligible for offers -  Plus: " + elsVar.b + ", Peak: " + y2rVar, null, 12);
        y2r y2rVar5 = (y2r) elsVar.b;
        anxVar.h = upsellTrigger;
        anxVar.i = elsVar;
        anxVar.j = elsVar7;
        anxVar.k = elsVar;
        anxVar.l = z ? 1 : 0;
        anxVar.o = 1;
        objE = e(upsellTrigger, y2rVar5, anxVar);
        if (objE != obj) {
            elsVar2 = elsVar7;
            upsellTrigger2 = upsellTrigger;
            i = z ? 1 : 0;
            objD = objE;
            elsVar3 = elsVar;
        }
        return obj;
        elsVar3.b = objD;
        y2r y2rVar6 = (y2r) elsVar2.b;
        anxVar.h = null;
        anxVar.i = elsVar;
        anxVar.j = elsVar2;
        anxVar.k = elsVar2;
        anxVar.l = i;
        anxVar.o = 2;
        objD = d(upsellTrigger2, y2rVar6, anxVar);
        if (objD != obj) {
            elsVar4 = elsVar2;
            elsVar5 = elsVar4;
            elsVar6 = elsVar;
            elsVar4.b = objD;
            tfj.i(tfjVar, "SubscriptionSourceDelegate", "resolved offers - Plus: " + elsVar6.b + ", Peak: " + elsVar5.b, null, 12);
            veiVarB = a.b();
            y2rVar2 = (y2r) elsVar6.b;
            if (y2rVar2 != null) {
                veiVarB.add(y2rVar2);
            }
            y2rVar3 = (y2r) elsVar5.b;
            if (y2rVar3 != null) {
                veiVarB.add(y2rVar3);
            }
            return a.a(veiVarB);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(y2r y2rVar, yk6 yk6Var) {
        bnx bnxVar;
        if (yk6Var instanceof bnx) {
            bnxVar = (bnx) yk6Var;
            int i = bnxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bnxVar.j = i - Level.ALL_INT;
            } else {
                bnxVar = new bnx(this, yk6Var);
            }
        } else {
            bnxVar = new bnx(this, yk6Var);
        }
        Object obj = bnxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bnxVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            bnxVar.j = 1;
            Object objB = this.a.b(y2rVar, bnxVar);
            return objB == vo6Var ? vo6Var : objB;
        }
        if (i2 == 1) {
            hzg.W(obj);
            return ((gct) obj).b;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        if (r11 == r1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ce, code lost:
    
        if (r11 == r1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger r9, defpackage.y2r r10, defpackage.yk6 r11) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hnx.d(com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger, y2r, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(UpsellTrigger upsellTrigger, y2r y2rVar, yk6 yk6Var) {
        dnx dnxVar;
        inx inxVar;
        if (yk6Var instanceof dnx) {
            dnxVar = (dnx) yk6Var;
            int i = dnxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                dnxVar.l = i - Level.ALL_INT;
            } else {
                dnxVar = new dnx(this, yk6Var);
            }
        } else {
            dnxVar = new dnx(this, yk6Var);
        }
        Object obj = dnxVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dnxVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            if (upsellTrigger instanceof UpsellTrigger.Feature) {
                inx inxVar2 = onx.Companion;
                bge b = ((UpsellTrigger.Feature) upsellTrigger).getB();
                dnxVar.h = y2rVar;
                dnxVar.i = inxVar2;
                dnxVar.l = 1;
                Comparable comparableA = this.c.a(b, dnxVar);
                if (comparableA == vo6Var) {
                    return vo6Var;
                }
                obj = comparableA;
                inxVar = inxVar2;
            }
            return y2rVar;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        inxVar = dnxVar.i;
        y2rVar = dnxVar.h;
        hzg.W(obj);
        inxVar.getClass();
        if (inx.e((onx) obj)) {
            return null;
        }
        return y2rVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        if (r13.invoke(r14, r0) == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.util.List r12, kotlin.jvm.functions.Function2 r13, defpackage.yk6 r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.enx
            if (r0 == 0) goto L13
            r0 = r14
            enx r0 = (defpackage.enx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            enx r0 = new enx
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r9 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r14)
            goto L7b
        L2b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L32:
            lwx r11 = r0.h
            r13 = r11
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            defpackage.hzg.W(r14)
            goto L70
        L3b:
            defpackage.hzg.W(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "Performing initial fetch for offers: "
            r14.<init>(r2)
            r14.append(r12)
            java.lang.String r14 = r14.toString()
            r2 = 12
            tfj r5 = r11.d
            java.lang.String r6 = "SubscriptionSourceDelegate"
            defpackage.tfj.i(r5, r6, r14, r9, r2)
            r14 = r13
            lwx r14 = (defpackage.lwx) r14
            r0.h = r14
            r0.k = r4
            xmx r7 = r11.a
            io6 r11 = r7.d
            a47 r5 = new a47
            r10 = 10
            r6 = 0
            r8 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r14 = defpackage.ln1.K0(r11, r5, r0)
            if (r14 != r1) goto L70
            goto L7a
        L70:
            r0.h = r9
            r0.k = r3
            java.lang.Object r11 = r13.invoke(r14, r0)
            if (r11 != r1) goto L7b
        L7a:
            return r1
        L7b:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hnx.g(java.util.List, kotlin.jvm.functions.Function2, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r12.invoke(r13, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.util.List r11, defpackage.l9l r12, defpackage.yk6 r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.fnx
            if (r0 == 0) goto L13
            r0 = r13
            fnx r0 = (defpackage.fnx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            fnx r0 = new fnx
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r5 = 1
            r8 = 0
            if (r2 == 0) goto L38
            if (r2 == r5) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r13)
            goto L60
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L32:
            l9l r12 = r0.h
            defpackage.hzg.W(r13)
            goto L55
        L38:
            defpackage.hzg.W(r13)
            xmx r6 = r10.a
            r6.e()
            r0.h = r12
            r0.k = r5
            io6 r10 = r6.d
            a47 r4 = new a47
            r9 = 10
            r7 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = defpackage.ln1.K0(r10, r4, r0)
            if (r13 != r1) goto L55
            goto L5f
        L55:
            r0.h = r8
            r0.k = r3
            java.lang.Object r10 = r12.invoke(r13, r0)
            if (r10 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hnx.h(java.util.List, l9l, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(UpsellTrigger upsellTrigger, yk6 yk6Var) {
        gnx gnxVar;
        List list;
        zm10 zm10Var;
        if (yk6Var instanceof gnx) {
            gnxVar = (gnx) yk6Var;
            int i = gnxVar.l;
            if ((i & Level.ALL_INT) != 0) {
                gnxVar.l = i - Level.ALL_INT;
            } else {
                gnxVar = new gnx(this, yk6Var);
            }
        } else {
            gnxVar = new gnx(this, yk6Var);
        }
        Object objB = gnxVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = gnxVar.l;
        if (i2 == 0) {
            hzg.W(objB);
            if (upsellTrigger instanceof UpsellTrigger.GenericWithParams.ReiDiscountClaim) {
                gnxVar.h = null;
                gnxVar.l = 1;
                Object objA = this.e.a((UpsellTrigger.GenericWithParams.ReiDiscountClaim) upsellTrigger, gnxVar);
                if (objA != obj) {
                    return objA;
                }
            } else {
                gnxVar.h = upsellTrigger;
                gnxVar.l = 2;
                objB = b(upsellTrigger, gnxVar);
                if (objB != obj) {
                }
            }
            return obj;
        }
        if (i2 == 1) {
            hzg.W(objB);
            return objB;
        }
        if (i2 == 2) {
            upsellTrigger = gnxVar.h;
            hzg.W(objB);
        } else {
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = gnxVar.i;
            hzg.W(objB);
        }
        zm10Var = (zm10) objB;
        if (zm10Var != null) {
            return zm10Var;
        }
        return new bn10(list);
        List list2 = (List) objB;
        gnxVar.h = null;
        gnxVar.i = list2;
        gnxVar.l = 3;
        Object objQ = this.f.q(upsellTrigger, list2, gnxVar);
        if (objQ != obj) {
            objB = objQ;
            list = list2;
            zm10Var = (zm10) objB;
            if (zm10Var != null) {
                return zm10Var;
            }
            return new bn10(list);
        }
        return obj;
    }
}
