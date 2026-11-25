package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lz1 implements Executor {
    public final /* synthetic */ byte b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.b) {
            case 0:
                mz1.G0().f.g.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
