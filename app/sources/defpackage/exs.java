package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class exs implements Executor {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ Object d;

    public /* synthetic */ exs(Executor executor, Object obj, byte b) {
        this.b = b;
        this.c = executor;
        this.d = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.b;
        Executor executor = this.c;
        switch (b) {
            case 0:
                executor.execute(runnable);
                break;
            case 1:
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    ((z560) this.d).e(e);
                    return;
                }
                break;
            default:
                executor.execute(runnable);
                break;
        }
    }
}
