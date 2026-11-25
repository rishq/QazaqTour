package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class erq extends bl20 {
    public final spu c;
    public final n030 d;
    public final yre e;
    public final wre f;
    public final wpq g;
    public final rom h;
    public final mlq i;
    public final rmq j;
    public final hpk k;
    public final euw l;
    public final e6x m;
    public final g1s n;
    public final m4w o;
    public final e1s p;

    public erq(spu spuVar, n030 n030Var, yre yreVar, wre wreVar, wpq wpqVar, rom romVar, mlq mlqVar, rmq rmqVar, hpk hpkVar, euw euwVar) {
        yreVar.getClass();
        wreVar.getClass();
        wpqVar.getClass();
        romVar.getClass();
        rmqVar.getClass();
        this.c = spuVar;
        this.d = n030Var;
        this.e = yreVar;
        this.f = wreVar;
        this.g = wpqVar;
        this.h = romVar;
        this.i = mlqVar;
        this.j = rmqVar;
        this.k = hpkVar;
        this.l = euwVar;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(new jtq(y9aVar, y9aVar, null, null, null, tg8.a, false, false, null, null));
        this.m = e6xVarO;
        this.n = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.o = m4wVarC;
        this.p = oo3.r(m4wVarC);
        ln1.f0(a930.G(this), null, null, new arq(this, null), 3);
        ln1.f0(a930.G(this), null, null, new bio((Object) this, (Continuation) null, (byte) 11), 3);
    }

    public static void F6(erq erqVar, long j, k9d k9dVar, al0 al0Var, ArrayList arrayList, op0 op0Var, int i) {
        al0 al0Var2 = (i & 4) != 0 ? null : al0Var;
        ArrayList arrayList2 = (i & 8) != 0 ? null : arrayList;
        op0 op0Var2 = (i & 16) != 0 ? op0.NavigatorMap : op0Var;
        erqVar.getClass();
        k9dVar.getClass();
        op0Var2.getClass();
        ln1.f0(a930.G(erqVar), null, null, new tv4(erqVar, j, k9dVar, al0Var2, arrayList2, op0Var2, null), 3);
    }

    public static g1s H6(e1s e1sVar, to6 to6Var, Object obj) {
        return oo3.U(e1sVar, to6Var, new t4x(5000L, Long.MAX_VALUE), obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable B6(long j, yk6 yk6Var) {
        vqq vqqVar;
        Pair pair;
        if (yk6Var instanceof vqq) {
            vqqVar = (vqq) yk6Var;
            int i = vqqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vqqVar.k = i - Level.ALL_INT;
            } else {
                vqqVar = new vqq(this, yk6Var);
            }
        } else {
            vqqVar = new vqq(this, yk6Var);
        }
        Object objA = vqqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vqqVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            vqqVar.h = j;
            vqqVar.k = 1;
            objA = this.e.a(j, vqqVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = vqqVar.h;
            hzg.W(objA);
        }
        n0o n0oVar = (n0o) objA;
        if (n0oVar != null) {
            if ((n0oVar instanceof j0o) || (n0oVar instanceof l0o) || (n0oVar instanceof k0o)) {
                pair = new Pair(y9a.b, null);
            } else if (n0oVar instanceof m0o) {
                m0o m0oVar = (m0o) n0oVar;
                pair = new Pair(m0oVar.a, m0oVar.b);
            }
            List list = (List) pair.b;
            rie rieVar = (rie) pair.c;
            StringBuilder sbN = yjx.n(j, "Off-trail POIs (", ") [", list.size());
            sbN.append("]: ");
            sbN.append(list);
            y.a("PoiViewModel", sbN.toString());
            return new Pair(list, rieVar);
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable C6(long j, yk6 yk6Var) {
        wqq wqqVar;
        Pair pair;
        if (yk6Var instanceof wqq) {
            wqqVar = (wqq) yk6Var;
            int i = wqqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wqqVar.k = i - Level.ALL_INT;
            } else {
                wqqVar = new wqq(this, yk6Var);
            }
        } else {
            wqqVar = new wqq(this, yk6Var);
        }
        Object objA = wqqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wqqVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            wqqVar.h = j;
            wqqVar.k = 1;
            objA = this.f.a(j, wqqVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = wqqVar.h;
            hzg.W(objA);
        }
        n0o n0oVar = (n0o) objA;
        if (n0oVar != null) {
            if ((n0oVar instanceof j0o) || (n0oVar instanceof l0o) || (n0oVar instanceof k0o)) {
                pair = new Pair(y9a.b, null);
            } else if (n0oVar instanceof m0o) {
                m0o m0oVar = (m0o) n0oVar;
                pair = new Pair(m0oVar.a, m0oVar.b);
            }
            List list = (List) pair.b;
            rie rieVar = (rie) pair.c;
            StringBuilder sbS = u.s(list.size(), "Off-trail POIs by localId (", b40.c.m34toStringimpl(j), ") [", "]: ");
            sbS.append(list);
            y.a("PoiViewModel", sbS.toString());
            return new Pair(list, rieVar);
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(long j, yk6 yk6Var) {
        xqq xqqVar;
        List list;
        if (yk6Var instanceof xqq) {
            xqqVar = (xqq) yk6Var;
            int i = xqqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xqqVar.k = i - Level.ALL_INT;
            } else {
                xqqVar = new xqq(this, yk6Var);
            }
        } else {
            xqqVar = new xqq(this, yk6Var);
        }
        Object objB = xqqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xqqVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            xqqVar.h = j;
            xqqVar.k = 1;
            objB = ((hmq) this.g).b(j, xqqVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = xqqVar.h;
            hzg.W(objB);
        }
        vpq vpqVar = (vpq) objB;
        if (vpqVar != null) {
            if (vpqVar instanceof upq) {
                list = ((upq) vpqVar).a;
            } else if (vpqVar instanceof rpq) {
                list = ((rpq) vpqVar).a;
            } else if ((vpqVar instanceof spq) || (vpqVar instanceof qpq)) {
                list = y9a.b;
            }
            StringBuilder sbS = u.s(list.size(), "On-trail Pois (", v30.d(j), ") [", "]: ");
            sbS.append(list);
            y.a("PoiViewModel", sbS.toString());
            return list;
        }
        k530.a();
        return null;
    }

    public final void E6() {
        this.c.c(null, "arg:poiId");
        e6x e6xVar = this.m;
        jtq jtqVarA = jtq.a((jtq) e6xVar.getValue(), null, null, null, null, null, null, false, false, null, null, 763);
        e6xVar.getClass();
        e6xVar.m(null, jtqVarA);
    }

    public final Integer G6() {
        g1s g1sVar = this.n;
        Integer num = ((jtq) g1sVar.b.getValue()).m;
        if (num != null) {
            return num;
        }
        y.h("PoiViewModel", "Selected POI " + ((jtq) g1sVar.b.getValue()).c + " is not an on-trail POI");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152 A[PHI: r1 r3 r9 r10 r11 r13
  0x0152: PHI (r1v6 int) = (r1v4 int), (r1v11 int), (r1v11 int) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r3v12 int) = (r3v10 int), (r3v15 int), (r3v15 int) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r9v4 java.util.List) = (r9v2 java.util.List), (r9v7 java.util.List), (r9v7 java.util.List) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r10v5 rie) = (r10v3 rie), (r10v7 rie), (r10v8 rie) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r11v10 java.util.Set) = (r11v6 java.util.Set), (r11v13 java.util.Set), (r11v13 java.util.Set) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r13v9 pqq) = (r13v7 pqq), (r13v11 pqq), (r13v11 pqq) binds: [B:43:0x011d, B:48:0x014f, B:49:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x01eb A[LOOP:0: B:72:0x01eb->B:75:0x0211, LOOP_START, PHI: r8
  0x01eb: PHI (r8v13 ulq) = (r8v12 ulq), (r8v14 ulq) binds: [B:68:0x01d8, B:75:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0211 A[LOOP:0: B:72:0x01eb->B:75:0x0211, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0214 A[EDGE_INSN: B:83:0x0214->B:76:0x0214 BREAK  A[LOOP:0: B:72:0x01eb->B:75:0x0211]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0214 A[EDGE_INSN: B:83:0x0214->B:76:0x0214 BREAK  A[LOOP:0: B:72:0x01eb->B:75:0x0211], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013c, code lost:
    
        if (r2 == r6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0216, code lost:
    
        if (r0 == r6) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I6(defpackage.pqq r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.erq.I6(pqq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014f, code lost:
    
        if (r23.o.emit(r2, r3) == r4) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J6(defpackage.pqq r24, java.util.List r25, java.util.List r26, defpackage.rie r27, defpackage.yk6 r28) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.erq.J6(pqq, java.util.List, java.util.List, rie, yk6):java.lang.Object");
    }
}
