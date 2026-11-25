package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ise {
    public final m7k a;

    static {
        d0r d0rVar = m7k.c;
    }

    public ise(m7k m7kVar) {
        this.a = m7kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, yk6 yk6Var) throws Throwable {
        hse hseVar;
        Double d;
        if (yk6Var instanceof hse) {
            hseVar = (hse) yk6Var;
            int i = hseVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hseVar.k = i - Level.ALL_INT;
            } else {
                hseVar = new hse(this, yk6Var);
            }
        } else {
            hseVar = new hse(this, yk6Var);
        }
        Object objA = hseVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hseVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            hseVar.h = list;
            hseVar.k = 1;
            objA = this.a.a(hseVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = hseVar.h;
            hzg.W(objA);
        }
        j7k j7kVar = (j7k) objA;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (j7kVar.a.contains(((qlo) obj).name())) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayListS0 = CollectionsKt.s0(arrayList2, CollectionsKt.B0(arrayList, new gse(j7kVar, (byte) 0)));
        qlo qloVar = (qlo) CollectionsKt.firstOrNull(arrayListS0);
        return new alo(arrayListS0, new Integer(gmk.a(((qloVar == null || (d = (Double) j7kVar.b.get(qloVar.name())) == null) ? 1.0d : ixr.b(d.doubleValue(), 0.0d, 1.0d)) * 100.0d)));
    }
}
