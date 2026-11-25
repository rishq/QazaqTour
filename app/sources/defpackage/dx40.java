package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dx40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fx40 c;

    public /* synthetic */ dx40(fx40 fx40Var, byte b) {
        this.b = b;
        this.c = fx40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        fx40 fx40Var = this.c;
        switch (b) {
            case 0:
                fx40Var.c.execute(new dx40(fx40Var, (byte) 1));
                break;
            default:
                fx40Var.b();
                break;
        }
    }
}
