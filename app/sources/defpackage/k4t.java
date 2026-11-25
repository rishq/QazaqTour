package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k4t implements z3t {
    public static final List n = iz4.j(to5.Obstructions, to5.Wildlife, to5.Overgrown, to5.PoisonousPlants, to5.Flooded, to5.Eroded, to5.Muddy, to5.Wildflowers, to5.Buggy, to5.FallFoliage, to5.Snow, to5.Icy);
    public final nxe a;
    public final anc b;
    public final ofy c;
    public final io6 d;
    public final rd8 e;
    public final l3t f;
    public final g4y g;
    public final kgz h;
    public final ki8 i;
    public final sga j;
    public final yza k;
    public final iib l;
    public final s9 m;

    public k4t(nxe nxeVar, anc ancVar, ofy ofyVar, io6 io6Var, rd8 rd8Var, l3t l3tVar, g4y g4yVar, kgz kgzVar, ki8 ki8Var, sga sgaVar, yza yzaVar, iib iibVar, s9 s9Var) {
        nxeVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        rd8Var.getClass();
        g4yVar.getClass();
        kgzVar.getClass();
        sgaVar.getClass();
        yzaVar.getClass();
        s9Var.getClass();
        this.a = nxeVar;
        this.b = ancVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = rd8Var;
        this.f = l3tVar;
        this.g = g4yVar;
        this.h = kgzVar;
        this.i = ki8Var;
        this.j = sgaVar;
        this.k = yzaVar;
        this.l = iibVar;
        this.m = s9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(List list, yk6 yk6Var) {
        a4t a4tVar;
        k4t k4tVar;
        Object fctVar;
        if (yk6Var instanceof a4t) {
            a4tVar = (a4t) yk6Var;
            int i = a4tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                a4tVar.j = i - Level.ALL_INT;
            } else {
                a4tVar = new a4t(this, yk6Var);
            }
        } else {
            a4tVar = new a4t(this, yk6Var);
        }
        Object objA0 = a4tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a4tVar.j;
        Throwable thB = null;
        if (i2 == 0) {
            hzg.W(objA0);
            ws10 ws10Var = this.m.a.k;
            ws10Var.getClass();
            k4tVar = this;
            b85 b85Var = new b85((Object) list, (Object) k4tVar, ws10Var.p(), (Continuation) null, (byte) 5);
            a4tVar.j = 1;
            objA0 = al6.a0(b85Var, a4tVar);
            if (objA0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA0);
            k4tVar = this;
        }
        List list2 = (List) objA0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Object obj = ((gct) it.next()).b;
            if (obj instanceof fct) {
                obj = null;
            }
            tpa tpaVar = (tpa) obj;
            if (tpaVar != null) {
                arrayList.add(tpaVar);
            }
        }
        try {
            ect ectVar = gct.c;
            if (!arrayList.isEmpty()) {
                k4tVar.e.e(arrayList);
            }
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB2 = gct.b(fctVar);
        if (thB2 != null && (thB2 instanceof CancellationException)) {
            throw thB2;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Throwable thB3 = gct.b(((gct) it2.next()).b);
            if (thB3 != null) {
                thB = thB3;
                break;
            }
        }
        if (thB == null) {
            thB = gct.b(fctVar);
        }
        Throwable th2 = thB;
        if (th2 != null) {
            tfj.k(k4tVar.c.a(), "ReportConditionsRepository", "Failed to create condition reports", th2, null, null, 24);
            ect ectVar3 = gct.c;
            return new fct(th2);
        }
        ect ectVar4 = gct.c;
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            no5 no5VarA = l3t.a((tpa) it3.next());
            if (no5VarA != null) {
                arrayList2.add(no5VarA);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        b4t b4tVar;
        if (yk6Var instanceof b4t) {
            b4tVar = (b4t) yk6Var;
            int i = b4tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b4tVar.j = i - Level.ALL_INT;
            } else {
                b4tVar = new b4t(this, yk6Var);
            }
        } else {
            b4tVar = new b4t(this, yk6Var);
        }
        Object objK0 = b4tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b4tVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            c4t c4tVar = new c4t(this, j, (Continuation) null);
            b4tVar.j = 1;
            objK0 = ln1.K0(this.d, c4tVar, b4tVar);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object c(double d, double d2, double d3, double d4, int i, yk6 yk6Var) {
        d4t d4tVar;
        if (yk6Var instanceof d4t) {
            d4tVar = (d4t) yk6Var;
            int i2 = d4tVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                d4tVar.j = i2 - Level.ALL_INT;
            } else {
                d4tVar = new d4t(this, yk6Var);
            }
        } else {
            d4tVar = new d4t(this, yk6Var);
        }
        d4t d4tVar2 = d4tVar;
        Object objK0 = d4tVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = d4tVar2.j;
        if (i3 == 0) {
            hzg.W(objK0);
            f4t f4tVar = new f4t(this, d, d2, d3, d4, null);
            d4tVar2.j = 1;
            objK0 = ln1.K0(this.d, f4tVar, d4tVar2);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0124  */
    /* JADX WARN: Code duplicated, block: B:54:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e2, code lost:
    
        if (r2 == r4) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f6, code lost:
    
        if (r2 == r4) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.v30 r19, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4t.d(v30, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Long l, List list, vie vieVar, yk6 yk6Var) {
        j4t j4tVar;
        if (yk6Var instanceof j4t) {
            j4tVar = (j4t) yk6Var;
            int i = j4tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                j4tVar.j = i - Level.ALL_INT;
            } else {
                j4tVar = new j4t(this, yk6Var);
            }
        } else {
            j4tVar = new j4t(this, yk6Var);
        }
        Object objK0 = j4tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j4tVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            xb1 xb1Var = new xb1(this, vieVar, list, l, null);
            j4tVar.j = 1;
            objK0 = ln1.K0(this.d, xb1Var, j4tVar);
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
}
