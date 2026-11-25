package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pvu implements cj9 {
    public cj9 a(Runnable runnable) {
        return b(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public abstract cj9 b(Runnable runnable, long j, TimeUnit timeUnit);

    public final cj9 c(Runnable runnable, long j, long j2) {
        e74 e74Var = new e74((byte) 3);
        e74 e74Var2 = new e74(e74Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long nanos = timeUnit.toNanos(j2);
        long jA = qvu.a(TimeUnit.NANOSECONDS);
        cj9 cj9VarB = b(new ovu(this, timeUnit.toNanos(j) + jA, runnable, jA, e74Var2, nanos), j, timeUnit);
        if (cj9VarB == v9a.INSTANCE) {
            return cj9VarB;
        }
        jj9.replace(e74Var, cj9VarB);
        return e74Var2;
    }
}
