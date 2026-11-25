package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i89 {
    public final g89 a;

    public i89(g89 g89Var) {
        g89Var.getClass();
        this.a = g89Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, String str, List list, yk6 yk6Var) {
        h89 h89Var;
        Object next;
        aek aekVar;
        Object objA;
        aek aekVar2;
        Iterable iterableB;
        if (yk6Var instanceof h89) {
            h89Var = (h89) yk6Var;
            int i = h89Var.l;
            if ((i & Level.ALL_INT) != 0) {
                h89Var.l = i - Level.ALL_INT;
            } else {
                h89Var = new h89(this, yk6Var);
            }
        } else {
            h89Var = new h89(this, yk6Var);
        }
        h89 h89Var2 = h89Var;
        Object obj = h89Var2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h89Var2.l;
        Throwable thB = null;
        if (i2 == 0) {
            hzg.W(obj);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((aek) next).c.b, str));
            aekVar = (aek) next;
            if (aekVar != null) {
                long j2 = aekVar.c.a;
                h89Var2.h = list;
                h89Var2.i = aekVar;
                h89Var2.l = 1;
                objA = this.a.a(j, j2, h89Var2);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                aekVar2 = aekVar;
            }
            if (thB == null && !c5q.A(thB)) {
                ect ectVar = gct.c;
                return new fct(thB);
            }
            ect ectVar2 = gct.c;
            List list2 = list;
            if (aekVar != null) {
                iterableB = luv.b(aekVar);
            } else {
                iterableB = jaa.b;
            }
            return CollectionsKt.p0(list2, iterableB);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        aekVar2 = h89Var2.i;
        list = h89Var2.h;
        hzg.W(obj);
        objA = ((gct) obj).b;
        thB = gct.b(objA);
        aekVar = aekVar2;
        if (thB == null) {
        }
        ect ectVar3 = gct.c;
        List list3 = list;
        if (aekVar != null) {
            iterableB = luv.b(aekVar);
        } else {
            iterableB = jaa.b;
        }
        return CollectionsKt.p0(list3, iterableB);
    }
}
