package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dw1 implements aw1 {
    public final dc8 a;
    public final vs5 b;
    public final ov3 c;
    public final io6 d;

    public dw1(dc8 dc8Var, vs5 vs5Var, ov3 ov3Var, io6 io6Var) {
        this.a = dc8Var;
        this.b = vs5Var;
        this.c = ov3Var;
        this.d = io6Var;
    }

    public static List a(List list, List list2) {
        if (list == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            dra draVar = (dra) obj;
            List list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((dra) it.next()).b != draVar.b);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static List c(List list) {
        List listB0;
        return (list == null || (listB0 = CollectionsKt.B0(list, new gp6((byte) 17))) == null) ? y9a.b : listB0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vie vieVar, double d, yk6 yk6Var) {
        bw1 bw1Var;
        Object fctVar;
        if (yk6Var instanceof bw1) {
            bw1Var = (bw1) yk6Var;
            int i = bw1Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bw1Var.j = i - Level.ALL_INT;
            } else {
                bw1Var = new bw1(this, yk6Var);
            }
        } else {
            bw1Var = new bw1(this, yk6Var);
        }
        Object objK0 = bw1Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bw1Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = this.d;
                dc9 dc9Var = new dc9(this, vieVar, d, null, (byte) 2);
                bw1Var.j = 1;
                objK0 = ln1.K0(io6Var, dc9Var, bw1Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            fctVar = (Set) objK0;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        return gct.b(fctVar) == null ? new yv1((Set) fctVar) : xv1.a;
    }

    public final List d(vie vieVar, List list) {
        List listB0;
        return (list == null || (listB0 = CollectionsKt.B0(list, new cw1(this, vieVar, (byte) 0))) == null) ? y9a.b : listB0;
    }
}
