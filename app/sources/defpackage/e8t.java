package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8t {
    public final h2r a;
    public final xla b;
    public final tf10 c;

    public e8t(h2r h2rVar, xla xlaVar, tf10 tf10Var) {
        h2rVar.getClass();
        tf10Var.getClass();
        this.a = h2rVar;
        this.b = xlaVar;
        this.c = tf10Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        b8t b8tVar;
        Iterator it;
        if (yk6Var instanceof b8t) {
            b8tVar = (b8t) yk6Var;
            int i = b8tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                b8tVar.k = i - Level.ALL_INT;
            } else {
                b8tVar = new b8t(this, yk6Var);
            }
        } else {
            b8tVar = new b8t(this, yk6Var);
        }
        Object obj = b8tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b8tVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            wra entries = c2r.getEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : entries) {
                if (!((c2r) obj2).isOneTime()) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = b8tVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            c2r c2rVar = (c2r) it.next();
            b8tVar.h = it;
            b8tVar.k = 1;
            if (this.a.c(c2rVar, false, b8tVar) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:29:0x0088->B:47:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        c8t c8tVar;
        Iterator it;
        Iterator it2;
        Object objL;
        Object obj;
        if (yk6Var instanceof c8t) {
            c8tVar = (c8t) yk6Var;
            int i = c8tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                c8tVar.k = i - Level.ALL_INT;
            } else {
                c8tVar = new c8t(this, yk6Var);
            }
        } else {
            c8tVar = new c8t(this, yk6Var);
        }
        Object obj2 = c8tVar.i;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = c8tVar.k;
        h2r h2rVar = this.a;
        byte b = 2;
        if (i2 != 0) {
            if (i2 == 1) {
                it = c8tVar.h;
                hzg.W(obj2);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = c8tVar.h;
                hzg.W(obj2);
            }
            while (it2.hasNext()) {
                a2r a2rVar = (a2r) it2.next();
                c8tVar.h = it2;
                c8tVar.k = 2;
                k98 k98Var = h2rVar.a;
                a2rVar.getClass();
                objL = p9q.L(k98Var, new d0r(rr4.l("PreviewStartedAtKey", a2rVar.name())), new Long(0L), new yyq(h2rVar, a2rVar, b), c8tVar);
                obj = vo6.COROUTINE_SUSPENDED;
                if (objL != obj) {
                    objL = Unit.a;
                }
                if (objL == obj) {
                    objL = Unit.a;
                }
                if (objL == obj3) {
                    return obj3;
                }
            }
            return Unit.a;
        }
        hzg.W(obj2);
        wra entries = c2r.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : entries) {
            if (((c2r) obj4).isOneTime()) {
                arrayList.add(obj4);
            }
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            c2r c2rVar = (c2r) it.next();
            c8tVar.h = it;
            c8tVar.k = 1;
            if (h2rVar.c(c2rVar, false, c8tVar) == obj3) {
                return obj3;
            }
        }
        it2 = a2r.getEntries().iterator();
        while (it2.hasNext()) {
            a2r a2rVar2 = (a2r) it2.next();
            c8tVar.h = it2;
            c8tVar.k = 2;
            k98 k98Var2 = h2rVar.a;
            a2rVar2.getClass();
            objL = p9q.L(k98Var2, new d0r(rr4.l("PreviewStartedAtKey", a2rVar2.name())), new Long(0L), new yyq(h2rVar, a2rVar2, b), c8tVar);
            obj = vo6.COROUTINE_SUSPENDED;
            if (objL != obj) {
                objL = Unit.a;
            }
            if (objL == obj) {
                objL = Unit.a;
            }
            if (objL == obj3) {
                return obj3;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e5, code lost:
    
        if (r12 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e8t.c(yk6):java.lang.Object");
    }
}
