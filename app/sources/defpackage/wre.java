package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wre {
    public final tab a;
    public final mme b;
    public final ure c;

    public wre(tab tabVar, mme mmeVar, ure ureVar) {
        mmeVar.getClass();
        ureVar.getClass();
        this.a = tabVar;
        this.b = mmeVar;
        this.c = ureVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0 A[LOOP:0: B:42:0x00ba->B:44:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, yk6 yk6Var) {
        vre vreVar;
        ej3 bounds;
        ej3 ej3Var;
        kme kmeVar;
        ArrayList arrayList;
        Iterator it;
        if (yk6Var instanceof vre) {
            vreVar = (vre) yk6Var;
            int i = vreVar.l;
            if ((i & Level.ALL_INT) != 0) {
                vreVar.l = i - Level.ALL_INT;
            } else {
                vreVar = new vre(this, yk6Var);
            }
        } else {
            vreVar = new vre(this, yk6Var);
        }
        vre vreVar2 = vreVar;
        Object objO = vreVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vreVar2.l;
        if (i2 == 0) {
            hzg.W(objO);
            tab tabVar = this.a;
            nw3 nw3VarI = cn1.i(((sfk) tabVar.b).c0(j).E((q0b) tabVar.c));
            vreVar2.h = j;
            vreVar2.l = 1;
            objO = cn3.O(nw3VarI, vreVar2);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j = vreVar2.h;
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ej3Var = vreVar2.i;
            hzg.W(objO);
        }
        kmeVar = (kme) objO;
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
        b40 b40Var = (b40) objO;
        if (b40Var == null || (bounds = b40Var.getBounds()) == null) {
            return k0o.a;
        }
        this.c.getClass();
        kqb kqbVarA = ure.a(bounds);
        vreVar2.i = bounds;
        vreVar2.h = j;
        vreVar2.l = 2;
        Object objB = mme.b(this.b, kqbVarA, null, null, vreVar2, 6);
        if (objB != vo6Var) {
            objO = objB;
            ej3Var = bounds;
            kmeVar = (kme) objO;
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
