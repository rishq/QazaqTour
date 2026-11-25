package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a4c {
    public static final List b = iz4.j(1000L, 8000L, 32000L, 128000L, 300000L);
    public final AtomicInteger a = new AtomicInteger(0);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(gp gpVar, yk6 yk6Var) {
        z3c z3cVar;
        if (yk6Var instanceof z3c) {
            z3cVar = (z3c) yk6Var;
            int i = z3cVar.k;
            if ((i & Level.ALL_INT) != 0) {
                z3cVar.k = i - Level.ALL_INT;
            } else {
                z3cVar = new z3c(this, yk6Var);
            }
        } else {
            z3cVar = new z3c(this, yk6Var);
        }
        Object obj = z3cVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z3cVar.k;
        AtomicInteger atomicInteger = this.a;
        if (i2 == 0) {
            hzg.W(obj);
            int i3 = atomicInteger.get();
            List list = b;
            int i4 = iz4.i(list);
            if (i3 > i4) {
                i3 = i4;
            }
            long jLongValue = ((Number) list.get(i3)).longValue();
            vu9 vu9Var = wu9.c;
            cxr.b.getClass();
            long jH0 = bb20.H0(cxr.c.h(jLongValue + 1) + (jLongValue / 2), cv9.MILLISECONDS);
            z3cVar.h = gpVar;
            z3cVar.k = 1;
            if (cn1.J(jH0, z3cVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gpVar = z3cVar.h;
            hzg.W(obj);
        }
        gpVar.invoke(Boolean.TRUE);
        atomicInteger.incrementAndGet();
        return Unit.a;
    }

    public final void b() {
        this.a.set(0);
    }
}
