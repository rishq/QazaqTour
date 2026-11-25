package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rvk {
    public final j6b a;

    public rvk(j6b j6bVar, byte b) {
        j6bVar.getClass();
        switch (b) {
            case 1:
                this.a = j6bVar;
                break;
            default:
                this.a = j6bVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(yk6 yk6Var) {
        dfy dfyVar;
        if (yk6Var instanceof dfy) {
            dfyVar = (dfy) yk6Var;
            int i = dfyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dfyVar.j = i - Level.ALL_INT;
            } else {
                dfyVar = new dfy(this, yk6Var);
            }
        } else {
            dfyVar = new dfy(this, yk6Var);
        }
        Object objF = dfyVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dfyVar.j;
        if (i2 == 0) {
            hzg.W(objF);
            cfy cfyVar = cfy.h;
            dfyVar.j = 1;
            objF = this.a.f(cfyVar, dfyVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        return Boolean.valueOf(objF == efy.DEFAULT_TOUR);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(List list, yk6 yk6Var) {
        qvk qvkVar;
        Iterator it;
        if (yk6Var instanceof qvk) {
            qvkVar = (qvk) yk6Var;
            int i = qvkVar.k;
            if ((i & Level.ALL_INT) != 0) {
                qvkVar.k = i - Level.ALL_INT;
            } else {
                qvkVar = new qvk(this, yk6Var);
            }
        } else {
            qvkVar = new qvk(this, yk6Var);
        }
        Object obj = qvkVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qvkVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = qvkVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            tso tsoVar = (tso) it.next();
            fnv fnvVar = new fnv(tsoVar.a, tsoVar.b);
            qvkVar.h = it;
            qvkVar.k = 1;
            if (this.a.j(fnvVar, qvkVar) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }
}
