package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class roe {
    public final xst a;
    public final nf9 b;
    public final gc2 c;

    public roe(xst xstVar, nf9 nf9Var) {
        xstVar.getClass();
        this.a = xstVar;
        this.b = nf9Var;
        this.c = new gc2();
    }

    public static ArrayList d(List list) {
        List<ef9> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (ef9 ef9Var : list2) {
            arrayList.add(new vf9(ef9Var.b, ef9Var.a));
        }
        return arrayList;
    }

    public static wf9 e(if9 if9Var) {
        List list = if9Var.a;
        Pair pair = new Pair(1, list != null ? d(list) : null);
        List list2 = if9Var.b;
        Pair pair2 = new Pair(3, list2 != null ? d(list2) : null);
        List list3 = if9Var.c;
        Pair pair3 = new Pair(5, list3 != null ? d(list3) : null);
        List list4 = if9Var.d;
        Map mapE = sjk.e(pair, pair2, pair3, new Pair(7, list4 != null ? d(list4) : null));
        return new wf9(mapE, jz4.r(CollectionsKt.S(mapE.values())));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        ooe ooeVar;
        if (yk6Var instanceof ooe) {
            ooeVar = (ooe) yk6Var;
            int i = ooeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ooeVar.j = i - Level.ALL_INT;
            } else {
                ooeVar = new ooe(this, yk6Var);
            }
        } else {
            ooeVar = new ooe(this, yk6Var);
        }
        Object objA = ooeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ooeVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            ooeVar.j = 1;
            objA = this.b.a(ooeVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        if9 if9Var = (if9) objA;
        wf9 wf9VarE = if9Var != null ? e(if9Var) : wf9.c;
        wf9VarE.getClass();
        return new xf9(wf9VarE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        poe poeVar;
        if (yk6Var instanceof poe) {
            poeVar = (poe) yk6Var;
            int i = poeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                poeVar.j = i - Level.ALL_INT;
            } else {
                poeVar = new poe(this, yk6Var);
            }
        } else {
            poeVar = new poe(this, yk6Var);
        }
        Object objInvoke = poeVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = poeVar.j;
        if (i2 == 0) {
            hzg.W(objInvoke);
            u25 u25Var = new u25(this, null);
            poeVar.j = 1;
            gc2 gc2Var = this.c;
            if (gc2Var.a) {
                objInvoke = null;
            } else {
                gc2Var.a = true;
                objInvoke = u25Var.invoke(poeVar);
            }
            if (objInvoke != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objInvoke);
                return objInvoke;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objInvoke);
        zf9 zf9Var = (zf9) objInvoke;
        if (zf9Var != null) {
            return zf9Var;
        }
        poeVar.j = 2;
        Object objA = a(poeVar);
        return objA == obj ? obj : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        qoe qoeVar;
        if (yk6Var instanceof qoe) {
            qoeVar = (qoe) yk6Var;
            int i = qoeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qoeVar.j = i - Level.ALL_INT;
            } else {
                qoeVar = new qoe(this, yk6Var);
            }
        } else {
            qoeVar = new qoe(this, yk6Var);
        }
        Object objB = qoeVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = qoeVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            qoeVar.j = 1;
            objB = b(qoeVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return ((zf9) objB).getValue();
    }
}
