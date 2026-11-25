package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p2h {
    public final qf4 a;
    public final dc8 b;
    public final dc8 c;
    public final io6 d;

    public p2h(qf4 qf4Var, dc8 dc8Var, dc8 dc8Var2, io6 io6Var) {
        dc8Var.getClass();
        dc8Var2.getClass();
        io6Var.getClass();
        this.a = qf4Var;
        this.b = dc8Var;
        this.c = dc8Var2;
        this.d = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(b40 b40Var, yk6 yk6Var) {
        o2h o2hVar;
        if (yk6Var instanceof o2h) {
            o2hVar = (o2h) yk6Var;
            int i = o2hVar.k;
            if ((i & Level.ALL_INT) != 0) {
                o2hVar.k = i - Level.ALL_INT;
            } else {
                o2hVar = new o2h(this, yk6Var);
            }
        } else {
            o2hVar = new o2h(this, yk6Var);
        }
        Object objA = o2hVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o2hVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objA);
            if (szj.isValidTrailId(Long.valueOf(b40Var.getTrailId()))) {
                List<xwt> routes = b40Var.getRoutes();
                if (!(routes instanceof Collection) || !routes.isEmpty()) {
                    Iterator<T> it = routes.iterator();
                    while (it.hasNext()) {
                        if (szj.isValidTrailId(Long.valueOf(((xwt) it.next()).getTrailRemoteId()))) {
                        }
                    }
                }
                o2hVar.h = b40Var;
                o2hVar.k = 1;
                objA = this.a.a(o2hVar);
                if (objA != vo6Var) {
                }
            }
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objA);
                return objA;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b40Var = o2hVar.h;
        hzg.W(objA);
        if (((Boolean) objA).booleanValue()) {
            tzf tzfVar = new tzf(this, b40Var, continuation, (byte) 5);
            o2hVar.h = null;
            o2hVar.k = 2;
            Object objK0 = ln1.K0(this.d, tzfVar, o2hVar);
            return objK0 == vo6Var ? vo6Var : objK0;
        }
        return Boolean.FALSE;
    }
}
