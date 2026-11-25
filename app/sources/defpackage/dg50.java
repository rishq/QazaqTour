package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dg50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xt50 c;

    public /* synthetic */ dg50(xt50 xt50Var, byte b) {
        this.b = b;
        this.c = xt50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        xt50 xt50Var = this.c;
        switch (b) {
            case 0:
                xt50Var.c();
                break;
            default:
                if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() && nn1.k.c) {
                    xt50Var.a();
                    break;
                }
                break;
        }
    }
}
