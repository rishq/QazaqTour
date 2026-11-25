package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.h;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ni9 implements Executor {
    public final io6 b;

    public ni9(io6 io6Var) {
        this.b = io6Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws DispatchException {
        h hVar = h.b;
        io6 io6Var = this.b;
        if (al6.Q0(io6Var, hVar)) {
            al6.P0(io6Var, hVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.b.toString();
    }
}
