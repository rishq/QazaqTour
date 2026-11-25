package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p950 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s950 c;

    public /* synthetic */ p950(s950 s950Var, byte b) {
        this.b = b;
        this.c = s950Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        s950 s950Var = this.c;
        switch (b) {
            case 0:
                s950Var.a();
                break;
            case 1:
                s950Var.c.execute(new p950(s950Var, (byte) 2));
                break;
            default:
                s950Var.a();
                break;
        }
    }
}
