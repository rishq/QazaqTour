package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gn60 extends FutureTask implements Comparable {
    public final long b;
    public final boolean c;
    public final String d;
    public final /* synthetic */ dn60 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn60(dn60 dn60Var, Callable callable, boolean z) {
        super(callable);
        this.e = dn60Var;
        long andIncrement = dn60.m.getAndIncrement();
        this.b = andIncrement;
        this.d = "Task exception on worker thread";
        this.c = z;
        if (andIncrement == Long.MAX_VALUE) {
            dn60Var.j().h.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gn60 gn60Var = (gn60) obj;
        boolean z = gn60Var.c;
        boolean z2 = this.c;
        if (z2 != z) {
            return z2 ? -1 : 1;
        }
        long j = gn60Var.b;
        long j2 = this.b;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        this.e.j().i.a(Long.valueOf(j2), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.e.j().h.a(th, this.d);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn60(dn60 dn60Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.e = dn60Var;
        long andIncrement = dn60.m.getAndIncrement();
        this.b = andIncrement;
        this.d = str;
        this.c = z;
        if (andIncrement == Long.MAX_VALUE) {
            dn60Var.j().h.b("Tasks index overflow");
        }
    }
}
