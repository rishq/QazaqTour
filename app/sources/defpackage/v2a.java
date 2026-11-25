package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v2a {
    public final vwh a;
    public final w2a b;
    public final ConcurrentHashMap c;

    public v2a(vwh vwhVar, w2a w2aVar) {
        w2aVar.getClass();
        this.a = vwhVar;
        this.b = w2aVar;
        this.c = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(b40 b40Var, yk6 yk6Var) {
        u2a u2aVar;
        Long l;
        ConcurrentHashMap concurrentHashMap;
        if (yk6Var instanceof u2a) {
            u2aVar = (u2a) yk6Var;
            int i = u2aVar.l;
            if ((i & Level.ALL_INT) != 0) {
                u2aVar.l = i - Level.ALL_INT;
            } else {
                u2aVar = new u2a(this, yk6Var);
            }
        } else {
            u2aVar = new u2a(this, yk6Var);
        }
        Object obj = u2aVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u2aVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            Long l2 = new Long(b40Var.getRemoteId());
            ConcurrentHashMap concurrentHashMap2 = this.c;
            Object obj2 = concurrentHashMap2.get(l2);
            if (obj2 != null) {
                return obj2;
            }
            u2aVar.h = concurrentHashMap2;
            u2aVar.i = l2;
            u2aVar.l = 1;
            Object objC = this.a.C(b40Var, u2aVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
            obj = objC;
            l = l2;
            concurrentHashMap = concurrentHashMap2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l = u2aVar.i;
            concurrentHashMap = u2aVar.h;
            hzg.W(obj);
        }
        b1l b1lVar = (b1l) obj;
        vok vokVar = vok.Metric;
        this.b.getClass();
        b1lVar.getClass();
        vokVar.getClass();
        tfg tfgVarC0 = isg.c0(jz4.r(w2a.a(b1lVar, vokVar)));
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVarC0));
        for (t2a t2aVar : tfgVarC0.b) {
            arrayList.add(new hp5(t2aVar.a, t2aVar.b));
        }
        tfg tfgVarC1 = isg.c0(arrayList);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(l, tfgVarC1);
        return objPutIfAbsent == null ? tfgVarC1 : objPutIfAbsent;
    }
}
