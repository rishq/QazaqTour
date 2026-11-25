package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c3h {
    public final jpi a;
    public final hm2 b;
    public final v2y c;

    public c3h(jpi jpiVar, hm2 hm2Var) {
        jpiVar.getClass();
        hm2Var.getClass();
        this.a = jpiVar;
        this.b = hm2Var;
        this.c = myh.b(new rog(this, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        b3h b3hVar;
        Object objQ0;
        if (yk6Var instanceof b3h) {
            b3hVar = (b3h) yk6Var;
            int i = b3hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b3hVar.j = i - Level.ALL_INT;
            } else {
                b3hVar = new b3h(this, yk6Var);
            }
        } else {
            b3hVar = new b3h(this, yk6Var);
        }
        Object objO = b3hVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b3hVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objO);
                b().c();
                v93 v93Var = b().h;
                v93Var.getClass();
                efb efbVar = new efb(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), (byte) 4);
                b3hVar.j = 1;
                objO = cn3.O(efbVar, b3hVar);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objO);
            }
            d4y d4yVar = (d4y) objO;
            if (d4yVar == null) {
                objQ0 = jaa.b;
            } else if (d4yVar instanceof b4y) {
                Set setKeySet = ((b4y) d4yVar).a.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    if (obj instanceof a510) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((a510) obj2).a == r020.b.Trail) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new Long(((a510) it.next()).b));
                }
                objQ0 = CollectionsKt.Q0(arrayList3);
            } else {
                if (!d4yVar.equals(c4y.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                objQ0 = jaa.b;
            }
        } catch (Exception unused) {
            objQ0 = jaa.b;
        } finally {
            b().b();
        }
        return objQ0;
    }

    public final a4y b() {
        return (a4y) this.c.getValue();
    }
}
