package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class at7 {
    public final ov9 a;
    public final ofy b;
    public final xi50 c;
    public final ijc d;
    public final pxm e;
    public final dbu f;
    public final m4w g;
    public final e1s h;
    public final e6x i;
    public final g1s j;
    public final e6x k;
    public final LinkedHashMap l;
    public final caz m;
    public final e6x n;
    public final e6x o;
    public final e6x p;
    public final g1s q;

    public at7(ov9 ov9Var, ofy ofyVar, xi50 xi50Var, ijc ijcVar, pxm pxmVar, pv5 pv5Var, dbu dbuVar) {
        ofyVar.getClass();
        this.a = ov9Var;
        this.b = ofyVar;
        this.c = xi50Var;
        this.d = ijcVar;
        this.e = pxmVar;
        this.f = dbuVar;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.g = m4wVarC;
        this.h = oo3.r(m4wVarC);
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(y9aVar);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        this.k = al6.O(y9aVar);
        this.l = new LinkedHashMap();
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.m = new caz("CustomRouteStateDelegate", nfyVarArr);
        e6x e6xVarO2 = al6.O(bfl.h);
        this.n = e6xVarO2;
        this.o = e6xVarO2;
        e6x e6xVarO3 = al6.O(0L);
        this.p = e6xVarO3;
        this.q = oo3.s(e6xVarO3);
    }

    public static /* synthetic */ ht7 b(at7 at7Var, wt7 wt7Var, br7 br7Var, jg7 jg7Var, int i) {
        if ((i & 8) != 0) {
            jg7Var = null;
        }
        return at7Var.a(wt7Var, br7Var, null, jg7Var);
    }

    public final ht7 a(wt7 wt7Var, br7 br7Var, List list, jg7 jg7Var) throws Exception {
        Object obj;
        bfl bflVar;
        ArrayList arrayList;
        ArrayList arrayListZ = z((List) this.k.getValue(), wt7Var.a);
        if (arrayListZ == null) {
            return new ct7(jg7Var, br7Var);
        }
        aei aeiVar = wt7Var.g;
        int i = 10;
        if (aeiVar != null) {
            zdi zdiVar = aeiVar.b;
            ArrayList arrayListZ2 = z(zdiVar.c, aeiVar.a);
            if (arrayListZ2 == null) {
                return new ct7(jg7Var, br7Var);
            }
            int i2 = zdiVar.a;
            ArrayList arrayListL = pv5.l(arrayListZ2);
            while (true) {
                e6x e6xVar = this.n;
                Object value = e6xVar.getValue();
                bfl bflVar2 = (bfl) value;
                tfg tfgVar = bflVar2.a;
                ArrayList arrayList2 = new ArrayList(jz4.q(i, tfgVar));
                int i3 = 0;
                for (Object obj2 : tfgVar.b) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    r0u r0uVarA = (r0u) obj2;
                    if (i3 == i2) {
                        arrayList = arrayList2;
                        obj = value;
                        bflVar = bflVar2;
                        r0uVarA = r0u.a(r0uVarA, null, null, arrayListL, null, false, false, null, 503);
                    } else {
                        obj = value;
                        bflVar = bflVar2;
                        arrayList = arrayList2;
                    }
                    arrayList.add(r0uVarA);
                    arrayList2 = arrayList;
                    value = obj;
                    bflVar2 = bflVar;
                    i3 = i4;
                    i2 = i2;
                }
                int i5 = i2;
                if (e6xVar.k(value, bfl.a(bflVar2, isg.c0(arrayList2), null, 2))) {
                    break;
                }
                i2 = i5;
                i = 10;
            }
        }
        List list2 = (List) this.j.b.getValue();
        y(arrayListZ);
        ArrayList arrayListL2 = pv5.l(arrayListZ);
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayListZ));
        Iterator it = arrayListZ.iterator();
        while (it.hasNext()) {
            arrayList3.add(((vr7) it.next()).b());
        }
        return new gt7(jg7Var, br7Var, list2, arrayListL2, arrayList3, wt7Var.b, wt7Var.c, wt7Var.d, wt7Var.e, wt7Var.f, list, true);
    }

    public final Object c(br7 br7Var, yk6 yk6Var) {
        Object objD = d(new ct7(null, br7Var), yk6Var);
        return objD == vo6.COROUTINE_SUSPENDED ? objD : Unit.a;
    }

    public final Object d(ht7 ht7Var, yk6 yk6Var) {
        e6x e6xVar;
        Object value;
        if (ht7Var instanceof gt7) {
            do {
                e6xVar = this.p;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, new Long(((Number) value).longValue() + 1)));
        }
        Object objK0 = ln1.K0(e5n.b, new ym7((Object) this, (Object) ht7Var, (Continuation) null, (byte) 12), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0213 A[LOOP:0: B:100:0x0213->B:103:0x022e, LOOP_START, PHI: r27
  0x0213: PHI (r27v3 e6x) = (r10v0 e6x), (r27v4 e6x) binds: [B:99:0x0211, B:103:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x022e A[LOOP:0: B:100:0x0213->B:103:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x024e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0252  */
    /* JADX WARN: Code duplicated, block: B:116:0x026c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0231 A[EDGE_INSN: B:118:0x0231->B:104:0x0231 BREAK  A[LOOP:0: B:100:0x0213->B:103:0x022e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0248, code lost:
    
        if (d(r2, r12) == r13) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0263, code lost:
    
        if (d(r2, r12) == r13) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014d, code lost:
    
        if (c(r2, r12) == r13) goto L112;
     */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [br7, fcv, java.lang.Object, java.util.List, jg7, q0u] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.fcv r23, int r24, defpackage.pau r25, defpackage.br7 r26, defpackage.yk6 r27) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.e(fcv, int, pau, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(fcv fcvVar, int i, br7 br7Var, yk6 yk6Var) {
        ns7 ns7Var;
        Object value;
        if (yk6Var instanceof ns7) {
            ns7Var = (ns7) yk6Var;
            int i2 = ns7Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                ns7Var.j = i2 - Level.ALL_INT;
            } else {
                ns7Var = new ns7(this, yk6Var);
            }
        } else {
            ns7Var = new ns7(this, yk6Var);
        }
        Object obj = ns7Var.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = ns7Var.j;
        if (i3 == 0) {
            hzg.W(obj);
            e6x e6xVar = this.n;
            List listF = this.f.f(((bfl) e6xVar.getValue()).a, fcvVar, i);
            if (listF != null) {
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, bfl.a((bfl) value, isg.c0(listF), null, 2)));
                return Boolean.TRUE;
            }
            ns7Var.j = 1;
            if (c(br7Var, ns7Var) == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Boolean.FALSE;
    }

    public final int g(List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (q0u.a(((r0u) it.next()).a, ((bfl) this.n.getValue()).b)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(fcv fcvVar, int i, br7 br7Var, yk6 yk6Var) {
        os7 os7Var;
        Object value;
        if (yk6Var instanceof os7) {
            os7Var = (os7) yk6Var;
            int i2 = os7Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                os7Var.j = i2 - Level.ALL_INT;
            } else {
                os7Var = new os7(this, yk6Var);
            }
        } else {
            os7Var = new os7(this, yk6Var);
        }
        Object obj = os7Var.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = os7Var.j;
        if (i3 == 0) {
            hzg.W(obj);
            e6x e6xVar = this.n;
            List listH = this.f.h(((bfl) e6xVar.getValue()).a, fcvVar, i);
            if (listH != null) {
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, bfl.a((bfl) value, isg.c0(listH), null, 2)));
                return Boolean.TRUE;
            }
            os7Var.j = 1;
            if (c(br7Var, os7Var) == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Boolean.FALSE;
    }

    public final void i(List list, List list2) {
        list.getClass();
        list2.getClass();
        y(pv5.m(list, list2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object j(yk6 yk6Var, pau pauVar, ArrayList arrayList) {
        ps7 ps7Var;
        e6x e6xVar;
        Object value;
        bfl bflVar;
        ArrayList arrayList2;
        if (yk6Var instanceof ps7) {
            ps7Var = (ps7) yk6Var;
            int i = ps7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ps7Var.j = i - Level.ALL_INT;
            } else {
                ps7Var = new ps7(this, yk6Var);
            }
        } else {
            ps7Var = new ps7(this, yk6Var);
        }
        Object objY = ps7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ps7Var.j;
        if (i2 == 0) {
            hzg.W(objY);
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bt7 bt7Var = (bt7) it.next();
                r0u r0uVar = bt7Var.a;
                arrayList3.add(new uve(r0uVar.a, pv5.m(bt7Var.b, r0uVar.d)));
            }
            ps7Var.j = 1;
            objY = this.e.y(ps7Var, pauVar, arrayList3);
            if (objY == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objY);
        }
        ydt ydtVar = (ydt) objY;
        if (!(ydtVar instanceof xdt)) {
            return ydtVar;
        }
        List list = ((xdt) ydtVar).a;
        int iA = rjk.a(jz4.q(10, list));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list) {
            linkedHashMap.put(new q0u(((wdt) obj).a), obj);
        }
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
            bflVar = (bfl) value;
            tfg tfgVar = bflVar.a;
            arrayList2 = new ArrayList(jz4.q(10, tfgVar));
            for (r0u r0uVarA : tfgVar.b) {
                wdt wdtVar = (wdt) linkedHashMap.get(new q0u(r0uVarA.a));
                if (wdtVar != null) {
                    r0uVarA = r0u.a(r0uVarA, null, null, pv5.l(wdtVar.b), null, false, false, null, 503);
                }
                arrayList2.add(r0uVarA);
            }
        } while (!e6xVar.k(value, bfl.a(bflVar, isg.c0(CollectionsKt.v0(arrayList2)), null, 2)));
        q0u q0uVar = ((bfl) e6xVar.getValue()).b;
        wdt wdtVar2 = q0uVar != null ? (wdt) linkedHashMap.get(q0uVar) : null;
        if (wdtVar2 != null) {
            y(wdtVar2.b);
        }
        return ydtVar;
    }

    public final Object k(List list, ArrayList arrayList, List list2, br7 br7Var, lwx lwxVar) {
        Object objD = d(b(this, new wt7(a.c(new l7u(pv5.m(list, arrayList))), list2, ixr.d(br7Var.b, 0, list.size() - 1), false, null, null, 88), br7Var, null, 12), lwxVar);
        return objD == vo6.COROUTINE_SUSPENDED ? objD : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x013e, code lost:
    
        if (d(r0, r4) == r5) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(int r19, defpackage.vie r20, defpackage.br7 r21, defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.l(int, vie, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (d(r7, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.pau r7, defpackage.br7 r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.rs7
            if (r0 == 0) goto L13
            r0 = r9
            rs7 r0 = (defpackage.rs7) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            rs7 r0 = new rs7
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L66
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            br7 r8 = r0.h
            defpackage.hzg.W(r9)
            goto L53
        L37:
            defpackage.hzg.W(r9)
            tfg r9 = r8.a
            g1s r2 = r6.j
            c6x r2 = r2.b
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            r0.h = r8
            r0.k = r4
            ov9 r4 = r6.a
            java.lang.Object r9 = r4.f(r0, r7, r9, r2)
            if (r9 != r1) goto L53
            goto L65
        L53:
            wt7 r9 = (defpackage.wt7) r9
            r7 = 12
            ht7 r7 = b(r6, r9, r8, r5, r7)
            r0.h = r5
            r0.k = r3
            java.lang.Object r6 = r6.d(r7, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.m(pau, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0142  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016e, code lost:
    
        if (d(r2, r3) == r4) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.pau r27, int r28, defpackage.br7 r29, defpackage.yk6 r30) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.n(pau, int, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014c, code lost:
    
        if (d(r1, r8) == r10) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.pau r17, int r18, defpackage.vie r19, defpackage.br7 r20, defpackage.yk6 r21) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.o(pau, int, vie, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        if (d(r0, r7) == r9) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.util.List r15, java.util.List r16, defpackage.br7 r17, defpackage.ur7 r18, defpackage.jg7 r19, defpackage.pau r20, defpackage.yk6 r21) {
        /*
            r14 = this;
            r3 = r17
            r8 = r19
            r0 = r21
            boolean r1 = r0 instanceof defpackage.us7
            if (r1 == 0) goto L1a
            r1 = r0
            us7 r1 = (defpackage.us7) r1
            int r2 = r1.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r4
            if (r5 == 0) goto L1a
            int r2 = r2 - r4
            r1.l = r2
        L18:
            r7 = r1
            goto L20
        L1a:
            us7 r1 = new us7
            r1.<init>(r14, r0)
            goto L18
        L20:
            java.lang.Object r0 = r7.j
            vo6 r9 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r7.l
            r10 = 2
            r2 = 1
            r11 = 0
            if (r1 == 0) goto L43
            if (r1 == r2) goto L3a
            if (r1 != r10) goto L34
            defpackage.hzg.W(r0)
            goto Lbf
        L34:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r11
        L3a:
            jg7 r1 = r7.i
            br7 r2 = r7.h
            defpackage.hzg.W(r0)
            r8 = r1
            goto Lab
        L43:
            defpackage.hzg.W(r0)
            tfg r0 = r3.a
            int r1 = r3.b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.W(r1, r0)
            b1u r0 = (defpackage.b1u) r0
            double r4 = defpackage.x2j.Z(r15)
            double r4 = defpackage.xih.g(r4)
            r12 = 4647503709213818880(0x407f400000000000, double:500.0)
            int r1 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r1 <= 0) goto L67
            dt7 r0 = new dt7
            r0.<init>(r8, r3)
            goto Lb2
        L67:
            if (r0 == 0) goto L8a
            boolean r1 = r15.isEmpty()
            if (r1 == 0) goto L70
            goto L8a
        L70:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.U(r15)
            vie r1 = (defpackage.vie) r1
            vie r0 = r0.c()
            double r0 = r1.b(r0)
            r4 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L8a
            et7 r0 = new et7
            r0.<init>(r8, r3)
            goto Lb2
        L8a:
            e6x r0 = r14.k
            java.lang.Object r0 = r0.getValue()
            r4 = r0
            java.util.List r4 = (java.util.List) r4
            r7.h = r3
            r7.i = r8
            r7.l = r2
            ov9 r0 = r14.a
            r1 = r15
            r2 = r16
            r5 = r18
            r6 = r20
            java.lang.Object r0 = r0.k(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r9) goto La9
            goto Lbe
        La9:
            r2 = r17
        Lab:
            wt7 r0 = (defpackage.wt7) r0
            r1 = 4
            ht7 r0 = b(r14, r0, r2, r8, r1)
        Lb2:
            r7.h = r11
            r7.i = r11
            r7.l = r10
            java.lang.Object r14 = r14.d(r0, r7)
            if (r14 != r9) goto Lbf
        Lbe:
            return r9
        Lbf:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.p(java.util.List, java.util.List, br7, ur7, jg7, pau, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0194  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0129, code lost:
    
        if (d(r3, r16) == r15) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ba, code lost:
    
        if (r14.d(r1, r6) == r15) goto L49;
     */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13, types: [br7, jg7, pau] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(defpackage.pau r21, defpackage.pau r22, defpackage.uz r23, defpackage.br7 r24, defpackage.yk6 r25) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.q(pau, pau, uz, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (d(r10, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (p(r2, r3, r4, r5, r6, r7, r8) == r0) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(java.util.List r10, defpackage.br7 r11, defpackage.jg7 r12, defpackage.pau r13, defpackage.yk6 r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof defpackage.ws7
            if (r0 == 0) goto L14
            r0 = r14
            ws7 r0 = (defpackage.ws7) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.m = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            ws7 r0 = new ws7
            r0.<init>(r9, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r8.k
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r8.m
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L48
            if (r1 == r4) goto L3b
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            defpackage.hzg.W(r14)
            goto L99
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r5
        L37:
            defpackage.hzg.W(r14)
            goto L78
        L3b:
            pau r13 = r8.j
            jg7 r12 = r8.i
            br7 r11 = r8.h
            defpackage.hzg.W(r14)
        L44:
            r4 = r11
            r6 = r12
            r7 = r13
            goto L5c
        L48:
            defpackage.hzg.W(r14)
            r8.h = r11
            r8.i = r12
            r8.j = r13
            r8.m = r4
            ijc r14 = r9.d
            java.lang.Object r14 = r14.r(r8, r13, r10)
            if (r14 != r0) goto L44
            goto L98
        L5c:
            q5k r14 = (defpackage.q5k) r14
            if (r14 == 0) goto L9c
            boolean r10 = r14 instanceof defpackage.o5k
            if (r10 == 0) goto L7b
            ct7 r10 = new ct7
            r10.<init>(r6, r4)
            r8.h = r5
            r8.i = r5
            r8.j = r5
            r8.m = r3
            java.lang.Object r9 = r9.d(r10, r8)
            if (r9 != r0) goto L78
            goto L98
        L78:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L7b:
            boolean r10 = r14 instanceof defpackage.p5k
            if (r10 == 0) goto L9c
            p5k r14 = (defpackage.p5k) r14
            r10 = r2
            java.util.ArrayList r2 = r14.a
            java.util.List r3 = r14.b
            r11 = r5
            ur7 r5 = defpackage.ur7.SmartTap
            r8.h = r11
            r8.i = r11
            r8.j = r11
            r8.m = r10
            r1 = r9
            java.lang.Object r9 = r1.p(r2, r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L99
        L98:
            return r0
        L99:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L9c:
            r11 = r5
            defpackage.k530.a()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.r(java.util.List, br7, jg7, pau, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        if (d(r14, r10) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00af, code lost:
    
        if (p(r4, r5, r6, r7, r8, null, r10) == r2) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.pau r14, defpackage.vie r15, defpackage.br7 r16, defpackage.dnw r17, defpackage.jg7 r18, defpackage.yk6 r19) {
        /*
            r13 = this;
            r0 = r16
            r1 = r19
            boolean r2 = r1 instanceof defpackage.xs7
            if (r2 == 0) goto L18
            r2 = r1
            xs7 r2 = (defpackage.xs7) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.l = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            xs7 r2 = new xs7
            r2.<init>(r13, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.j
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r10.l
            r9 = 3
            r11 = 2
            r4 = 1
            r12 = 0
            if (r3 == 0) goto L49
            if (r3 == r4) goto L3f
            if (r3 == r11) goto L3b
            if (r3 != r9) goto L35
            defpackage.hzg.W(r1)
            goto Lb2
        L35:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r12
        L3b:
            defpackage.hzg.W(r1)
            goto L92
        L3f:
            jg7 r14 = r10.i
            br7 r0 = r10.h
            defpackage.hzg.W(r1)
            r8 = r14
        L47:
            r6 = r0
            goto L78
        L49:
            defpackage.hzg.W(r1)
            tfg r1 = r0.a
            int r3 = r0.b
            java.lang.Object r1 = kotlin.collections.CollectionsKt.W(r3, r1)
            b1u r1 = (defpackage.b1u) r1
            if (r1 == 0) goto L5e
            vie r1 = r1.c()
            r6 = r1
            goto L5f
        L5e:
            r6 = r12
        L5f:
            r10.h = r0
            r1 = r18
            r10.i = r1
            r10.l = r4
            xi50 r3 = r13.c
            r4 = r14
            r5 = r15
            r7 = r17
            r8 = r10
            java.lang.Object r14 = r3.A(r4, r5, r6, r7, r8)
            if (r14 != r2) goto L75
            goto Lb1
        L75:
            r8 = r1
            r1 = r14
            goto L47
        L78:
            gnw r1 = (defpackage.gnw) r1
            if (r1 == 0) goto Lb5
            boolean r14 = r1 instanceof defpackage.enw
            if (r14 == 0) goto L95
            ct7 r14 = new ct7
            r14.<init>(r8, r6)
            r10.h = r12
            r10.i = r12
            r10.l = r11
            java.lang.Object r13 = r13.d(r14, r10)
            if (r13 != r2) goto L92
            goto Lb1
        L92:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L95:
            boolean r14 = r1 instanceof defpackage.fnw
            if (r14 == 0) goto Lb5
            fnw r1 = (defpackage.fnw) r1
            hnw r14 = r1.a
            java.util.List r4 = r14.a
            java.util.List r5 = r14.b
            ur7 r7 = defpackage.ur7.SmartTap
            r10.h = r12
            r10.i = r12
            r10.l = r9
            r9 = 0
            r3 = r13
            java.lang.Object r13 = r3.p(r4, r5, r6, r7, r8, r9, r10)
            if (r13 != r2) goto Lb2
        Lb1:
            return r2
        Lb2:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        Lb5:
            defpackage.k530.a()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.s(pau, vie, br7, dnw, jg7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (d(r7, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.pau r7, defpackage.br7 r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ys7
            if (r0 == 0) goto L13
            r0 = r9
            ys7 r0 = (defpackage.ys7) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ys7 r0 = new ys7
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r9)
            goto L62
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            br7 r8 = r0.h
            defpackage.hzg.W(r9)
            goto L4f
        L37:
            defpackage.hzg.W(r9)
            e6x r9 = r6.k
            java.lang.Object r9 = r9.getValue()
            java.util.List r9 = (java.util.List) r9
            r0.h = r8
            r0.k = r4
            ov9 r2 = r6.a
            java.lang.Object r9 = r2.i(r0, r7, r9)
            if (r9 != r1) goto L4f
            goto L61
        L4f:
            wt7 r9 = (defpackage.wt7) r9
            r7 = 12
            ht7 r7 = b(r6, r9, r8, r5, r7)
            r0.h = r5
            r0.k = r3
            java.lang.Object r6 = r6.d(r7, r0)
            if (r6 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.t(pau, br7, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e0, code lost:
    
        if (d(r13, r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(defpackage.pau r12, defpackage.br7 r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at7.u(pau, br7, yk6):java.lang.Object");
    }

    public final void v(List list) {
        e6x e6xVar;
        Object value;
        list.getClass();
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, bfl.a((bfl) value, isg.c0(list), null, 2)));
    }

    public final void w(q0u q0uVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, bfl.a((bfl) value, null, q0uVar, 1)));
    }

    public final void x(List list) {
        e6x e6xVar;
        Object value;
        bfl bflVar;
        ArrayList arrayListO0;
        list.getClass();
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
            bflVar = (bfl) value;
            Iterator it = bflVar.a.b.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (q0u.a(((r0u) it.next()).a, bflVar.b)) {
                    break;
                } else {
                    i++;
                }
            }
            arrayListO0 = CollectionsKt.O0(bflVar.a);
            r0u r0uVar = (r0u) CollectionsKt.W(i, arrayListO0);
            if (r0uVar != null) {
                arrayListO0.set(i, r0u.a(r0uVar, null, null, list, null, false, false, null, 503));
            }
        } while (!e6xVar.k(value, bfl.a(bflVar, isg.c0(arrayListO0), null, 2)));
    }

    public final void y(List list) {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, list));
        do {
            e6xVar2 = this.i;
            value2 = e6xVar2.getValue();
        } while (!e6xVar2.k(value2, pv5.l(list)));
    }

    public final ArrayList z(List list, List list2) throws Exception {
        boolean zAddAll;
        if (!list2.isEmpty()) {
            ArrayList arrayListO0 = CollectionsKt.O0(list);
            List<m7u> list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (m7u m7uVar : list3) {
                    if (m7uVar != null) {
                        if (m7uVar instanceof z6u) {
                            zAddAll = arrayListO0.add(((z6u) m7uVar).a);
                        } else {
                            boolean z = false;
                            if (m7uVar instanceof k7u) {
                                arrayListO0.add(0, ((k7u) m7uVar).a);
                            } else if (m7uVar instanceof l7u) {
                                arrayListO0.clear();
                                zAddAll = arrayListO0.addAll(((l7u) m7uVar).a);
                            } else if (m7uVar instanceof j7u) {
                                j7u j7uVar = (j7u) m7uVar;
                                boolean z2 = j7uVar instanceof e7u;
                                caz cazVar = this.m;
                                ofy ofyVar = this.b;
                                if (z2) {
                                    e7u e7uVar = (e7u) j7uVar;
                                    int size = arrayListO0.size();
                                    int index = e7uVar.getIndex();
                                    if (index < 0 || index >= size) {
                                        ofyVar.f(cazVar);
                                        try {
                                            tfj.k(new laz(ofyVar, cazVar).d, "CustomRouteStateDelegate", "route update aborted: index " + e7uVar.getIndex() + " was not found in current collection of custom route paths (size = " + arrayListO0.size() + ")", null, null, null, 28);
                                            ofyVar.c(cazVar);
                                        } catch (Exception e) {
                                            ofyVar.e(cazVar);
                                            throw e;
                                        }
                                    } else {
                                        if (e7uVar instanceof a7u) {
                                            a7u a7uVar = (a7u) e7uVar;
                                            arrayListO0.addAll(a7uVar.a, a7uVar.b);
                                        } else if (e7uVar instanceof b7u) {
                                            arrayListO0.remove(((b7u) e7uVar).a);
                                        } else if (e7uVar instanceof c7u) {
                                            c7u c7uVar = (c7u) e7uVar;
                                            int i = c7uVar.a;
                                            vr7 vr7Var = (vr7) arrayListO0.get(i);
                                            b1u b1uVar = c7uVar.b;
                                            vr7Var.getClass();
                                            b1uVar.getClass();
                                            tr7 tr7Var = vr7.a;
                                            ArrayList arrayListD = vr7Var.d();
                                            ur7 type = vr7Var.getType();
                                            tr7Var.getClass();
                                            arrayListO0.set(i, tr7.a(b1uVar, arrayListD, type));
                                        } else {
                                            if (!(e7uVar instanceof d7u)) {
                                                k530.a();
                                                return null;
                                            }
                                            d7u d7uVar = (d7u) e7uVar;
                                            arrayListO0.set(d7uVar.a, d7uVar.b);
                                        }
                                        z = true;
                                    }
                                } else if (j7uVar instanceof f7u) {
                                    f7u f7uVar = (f7u) j7uVar;
                                    if (arrayListO0.isEmpty()) {
                                        ofyVar.f(cazVar);
                                        try {
                                            tfj.k(new laz(ofyVar, cazVar).d, "CustomRouteStateDelegate", "route update aborted: current collection of custom route paths is empty", null, null, null, 28);
                                            ofyVar.c(cazVar);
                                        } catch (Exception e2) {
                                            ofyVar.e(cazVar);
                                            throw e2;
                                        }
                                    } else {
                                        if (!(f7uVar instanceof f7u)) {
                                            k530.a();
                                            return null;
                                        }
                                        vr7 vr7Var2 = (vr7) CollectionsKt.U(arrayListO0);
                                        b1u b1uVar2 = f7uVar.a;
                                        vr7Var2.getClass();
                                        b1uVar2.getClass();
                                        tr7 tr7Var2 = vr7.a;
                                        ArrayList arrayListD2 = vr7Var2.d();
                                        ur7 type2 = vr7Var2.getType();
                                        tr7Var2.getClass();
                                        arrayListO0.set(0, tr7.a(b1uVar2, arrayListD2, type2));
                                    }
                                } else {
                                    if (!(j7uVar instanceof i7u)) {
                                        k530.a();
                                        return null;
                                    }
                                    i7u i7uVar = (i7u) j7uVar;
                                    if (arrayListO0.size() <= 1) {
                                        ofyVar.f(cazVar);
                                        try {
                                            tfj.k(new laz(ofyVar, cazVar).d, "CustomRouteStateDelegate", "route update aborted: no last index to reference in current collection of custom route paths (size = " + arrayListO0.size() + ")", null, null, null, 28);
                                            ofyVar.c(cazVar);
                                        } catch (Exception e3) {
                                            ofyVar.e(cazVar);
                                            throw e3;
                                        }
                                    } else if (i7uVar instanceof g7u) {
                                        int size2 = arrayListO0.size() - 1;
                                        vr7 vr7Var3 = (vr7) CollectionsKt.d0(arrayListO0);
                                        b1u b1uVar3 = ((g7u) i7uVar).a;
                                        vr7Var3.getClass();
                                        tr7 tr7Var3 = vr7.a;
                                        ArrayList arrayListD3 = vr7Var3.d();
                                        ur7 type3 = vr7Var3.getType();
                                        tr7Var3.getClass();
                                        arrayListO0.set(size2, tr7.a(b1uVar3, arrayListD3, type3));
                                    } else {
                                        if (!(i7uVar instanceof h7u)) {
                                            k530.a();
                                            return null;
                                        }
                                        arrayListO0.set(arrayListO0.size() - 1, ((h7u) i7uVar).a);
                                    }
                                }
                                zAddAll = z;
                            }
                            zAddAll = true;
                        }
                        if (!zAddAll) {
                        }
                    }
                    k530.a();
                    return null;
                }
            }
            return arrayListO0;
        }
        return null;
    }
}
