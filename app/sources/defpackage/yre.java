package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yre {
    public final skd a;
    public final mme b;
    public final ure c;

    public yre(skd skdVar, mme mmeVar, ure ureVar) {
        mmeVar.getClass();
        ureVar.getClass();
        this.a = skdVar;
        this.b = mmeVar;
        this.c = ureVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[LOOP:0: B:41:0x00a8->B:43:0x00ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, yk6 yk6Var) {
        xre xreVar;
        ej3 bounds;
        ej3 ej3Var;
        kme kmeVar;
        ArrayList arrayList;
        Iterator it;
        if (yk6Var instanceof xre) {
            xreVar = (xre) yk6Var;
            int i = xreVar.l;
            if ((i & Level.ALL_INT) != 0) {
                xreVar.l = i - Level.ALL_INT;
            } else {
                xreVar = new xre(this, yk6Var);
            }
        } else {
            xreVar = new xre(this, yk6Var);
        }
        xre xreVar2 = xreVar;
        Object objQ = xreVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xreVar2.l;
        if (i2 == 0) {
            hzg.W(objQ);
            xreVar2.h = j;
            xreVar2.l = 1;
            objQ = this.a.q(j, xreVar2);
            if (objQ != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j = xreVar2.h;
            hzg.W(objQ);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ej3Var = xreVar2.i;
            hzg.W(objQ);
        }
        kmeVar = (kme) objQ;
        if (kmeVar != null) {
            if (kmeVar instanceof hme) {
                return new j0o(((hme) kmeVar).a);
            }
            if (kmeVar instanceof ime) {
                return l0o.a;
            }
            if (kmeVar instanceof jme) {
                ArrayList arrayList2 = ((jme) kmeVar).a;
                arrayList = new ArrayList(jz4.q(10, arrayList2));
                it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(wv7.T((wrb) it.next()));
                }
                return new m0o(arrayList, wv7.O(ej3Var));
            }
        }
        k530.a();
        return null;
        b40 b40Var = (b40) objQ;
        if (b40Var == null || (bounds = b40Var.getBounds()) == null) {
            return k0o.a;
        }
        this.c.getClass();
        kqb kqbVarA = ure.a(bounds);
        Long l = new Long(j);
        xreVar2.i = bounds;
        xreVar2.h = j;
        xreVar2.l = 2;
        Object objB = mme.b(this.b, kqbVarA, l, null, xreVar2, 4);
        if (objB != vo6Var) {
            objQ = objB;
            ej3Var = bounds;
            kmeVar = (kme) objQ;
            if (kmeVar != null) {
                if (kmeVar instanceof hme) {
                    return new j0o(((hme) kmeVar).a);
                }
                if (kmeVar instanceof ime) {
                    return l0o.a;
                }
                if (kmeVar instanceof jme) {
                    ArrayList arrayList3 = ((jme) kmeVar).a;
                    arrayList = new ArrayList(jz4.q(10, arrayList3));
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(wv7.T((wrb) it.next()));
                    }
                    return new m0o(arrayList, wv7.O(ej3Var));
                }
            }
            k530.a();
            return null;
        }
        return vo6Var;
    }
}
