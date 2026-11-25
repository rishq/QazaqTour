package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jtx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ntx c;

    public /* synthetic */ jtx(ntx ntxVar, byte b) {
        this.b = b;
        this.c = ntxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ntx ntxVar = this.c;
        switch (b) {
            case 0:
                ntxVar.b();
                break;
            case 1:
                ntxVar.a();
                break;
            default:
                ttx ttxVar = ntxVar.r;
                if (ttxVar != null) {
                    ttxVar.c();
                }
                if (ntxVar.q == null) {
                    tw3 tw3Var = ntxVar.p;
                    tw3Var.d = true;
                    ww3 ww3Var = tw3Var.b;
                    if (ww3Var != null && ww3Var.c.cancel(true)) {
                        tw3Var.a = null;
                        tw3Var.b = null;
                        tw3Var.c = null;
                    }
                }
                ntxVar.q = null;
                break;
        }
    }
}
