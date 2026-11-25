package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ta2 extends szr implements nxe {
    public final v78 n;

    public ta2(v78 v78Var) {
        this.n = v78Var;
    }

    public final rew W() {
        return new rew(new pe(this, (byte) 8), (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object X(yk6 yk6Var) {
        sa2 sa2Var;
        if (yk6Var instanceof sa2) {
            sa2Var = (sa2) yk6Var;
            int i = sa2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                sa2Var.j = i - Level.ALL_INT;
            } else {
                sa2Var = new sa2(this, yk6Var);
            }
        } else {
            sa2Var = new sa2(this, yk6Var);
        }
        Object objN = sa2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sa2Var.j;
        if (i2 == 0) {
            hzg.W(objN);
            rew rewVarW = W();
            sa2Var.j = 1;
            objN = p45.n(rewVarW, sa2Var);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objN);
        }
        objN.getClass();
        return objN;
    }

    public final ArrayList Y() {
        HashMap mapW = this.n.w(ggz.TRAIL_INFO);
        ArrayList arrayList = new ArrayList(mapW.size());
        Iterator it = mapW.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((ggz) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final Map Z() {
        HashMap mapW = this.n.w(ggz.RATING_REASON);
        Map mapE = sjk.e(new Pair(1, iz4.j("closed", "private-property", "poor-conditions", "wrong-directions", "no-bathrooms")), new Pair(2, iz4.j("closed", "private-property", "poor-conditions", "wrong-directions", "no-bathrooms")), new Pair(3, iz4.j("crowded", "hard-parking", "fair-conditions", "no-bathrooms")), new Pair(4, iz4.j("good-conditions", "good-views", "easy-parking", "not-crowded", "bathrooms-available", "dog-friendly")), new Pair(5, iz4.j("great-conditions", "great-views", "easy-parking", "not-crowded", "bathrooms-available", "dog-friendly")));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapE.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ggz ggzVar = (ggz) mapW.get((String) it.next());
                if (ggzVar != null) {
                    arrayList2.add(ggzVar);
                }
            }
            arrayList.add(new Pair(Integer.valueOf(iIntValue), arrayList2));
        }
        return sjk.l(arrayList);
    }

    public final ArrayList a0(ggz.b bVar) {
        HashMap mapW = this.n.w(jgz.e(bVar));
        ArrayList arrayList = new ArrayList(mapW.size());
        Iterator it = mapW.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((ggz) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final bfw b0() {
        String dbValue = ggz.b.Obstacle.getDbValue();
        dbValue.getClass();
        byte b = 1;
        return new bfw(new bfw(new rew(new e30(this, dbValue, b), (byte) 0), new pe(new y92((byte) 4), (byte) 9), b), new pe(new y92((byte) 5), (byte) 10), b);
    }
}
