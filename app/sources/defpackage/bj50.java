package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bj50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cj50 c;

    public /* synthetic */ bj50(cj50 cj50Var, byte b) {
        this.b = b;
        this.c = cj50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        cj50 cj50Var = this.c;
        switch (b) {
            case 0:
                synchronized (cj50Var) {
                    cj50Var.b.clear();
                    cj50Var.a.clear();
                    cj50Var.e.clear();
                    cj50Var.d.clear();
                    cj50Var.g();
                    cj50Var.h();
                    cj50Var.e();
                }
                return;
            default:
                cj50Var.f.execute(new bj50(cj50Var, (byte) 0));
                return;
        }
    }
}
