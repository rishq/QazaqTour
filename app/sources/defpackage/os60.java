package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class os60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ uq60 d;

    public /* synthetic */ os60(uq60 uq60Var, long j, byte b) {
        this.b = b;
        this.c = j;
        this.d = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.c;
        uq60 uq60Var = this.d;
        switch (b) {
            case 0:
                uq60Var.K1().n.b(j);
                uq60Var.j().o.a(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                uq60Var.d2(j, true);
                ((ln60) uq60Var.c).q().d2(new AtomicReference());
                break;
        }
    }
}
