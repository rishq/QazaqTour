package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k2b implements Executor {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k2b(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((n3y) obj).e(runnable);
                break;
            default:
                vy2 vy2Var = ((zpy) obj).i;
                runnable.getClass();
                vy2Var.a.submit(runnable).getClass();
                break;
        }
    }
}
