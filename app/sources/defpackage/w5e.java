package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w5e implements uw3 {
    public final /* synthetic */ lpi b;
    public final /* synthetic */ dif c;
    public final /* synthetic */ short d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public /* synthetic */ w5e(lpi lpiVar, dif difVar, long j) {
        this.b = lpiVar;
        this.c = difVar;
        this.d = (int) j;
    }

    @Override // defpackage.uw3
    public final Object u(final tw3 tw3Var) {
        final long j = this.d;
        final lpi lpiVar = this.b;
        k4q.V(lpiVar, tw3Var);
        if (!lpiVar.isDone()) {
            lpiVar.k(new y5e(this.c.schedule(new Callable(lpiVar, j) { // from class: x5e
                public final /* synthetic */ lpi c;
                public final /* synthetic */ short d;

                /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
                {
                    this.d = (int) j;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.b.b(new TimeoutException("Future[" + this.c + "] is not done within " + this.d + " ms.")));
                }
            }, j, TimeUnit.MILLISECONDS), (byte) 0), pg9.b());
        }
        return "TimeoutFuture[" + lpiVar + "]";
    }
}
