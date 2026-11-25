package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ltx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bt8 c;

    public /* synthetic */ ltx(bt8 bt8Var, byte b) {
        this.b = b;
        this.c = bt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        bt8 bt8Var = this.c;
        switch (b) {
            case 0:
                bt8Var.a();
                break;
            default:
                bt8Var.b();
                break;
        }
    }
}
