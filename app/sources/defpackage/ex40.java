package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ex40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fx40 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ ex40(fx40 fx40Var, int i, int i2, byte b) {
        this.b = b;
        this.c = fx40Var;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        int i = this.e;
        int i2 = this.d;
        fx40 fx40Var = this.c;
        switch (b) {
            case 0:
                fx40Var.c.execute(new ex40(fx40Var, i2, i, (byte) 1));
                break;
            default:
                fx40Var.g(i2 - 1, i);
                break;
        }
    }
}
