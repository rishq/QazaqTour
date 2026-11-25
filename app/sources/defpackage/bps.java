package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bps extends m2 {
    public final AtomicInteger b;
    public final e6x c;

    public bps() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.b = atomicInteger;
        this.c = al6.O(Integer.valueOf(atomicInteger.get()));
    }

    @Override // defpackage.m2
    public final Object f(xfu xfuVar, l2 l2Var) throws Throwable {
        Object objB = uq50.B(xfuVar, this.c, l2Var);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public final void g() {
        this.c.m(null, Integer.valueOf(this.b.incrementAndGet()));
    }
}
