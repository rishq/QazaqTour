package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class un50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zn50 c;

    public /* synthetic */ un50(zn50 zn50Var, byte b) {
        this.b = b;
        this.c = zn50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        zn50 zn50Var = this.c;
        switch (b) {
            case 0:
                zn50Var.b4(5);
                break;
            default:
                zn50Var.b.a().execute(new un50(zn50Var, (byte) 0));
                break;
        }
    }
}
