package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gmd implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jmd c;
    public final /* synthetic */ long d;

    public /* synthetic */ gmd(jmd jmdVar, long j, byte b) {
        this.b = b;
        this.c = jmdVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.d;
        jmd jmdVar = this.c;
        switch (b) {
            case 0:
                jmdVar.b.execute(new gmd(jmdVar, j, (byte) 3));
                break;
            case 1:
                jmdVar.b.execute(new gmd(jmdVar, j, (byte) 2));
                break;
            case 2:
                if (j == jmdVar.k) {
                    jmdVar.b();
                }
                break;
            default:
                if (j == jmdVar.k) {
                    ScheduledFuture scheduledFuture = jmdVar.j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        jmdVar.j = null;
                    }
                    tw3 tw3Var = jmdVar.r;
                    if (tw3Var != null) {
                        tw3Var.a(new nv5());
                        jmdVar.r = null;
                    }
                }
                break;
        }
    }
}
