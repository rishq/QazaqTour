package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cr8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tw3 c;

    public /* synthetic */ cr8(tw3 tw3Var, byte b) {
        this.b = b;
        this.c = tw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        tw3 tw3Var = this.c;
        switch (b) {
            case 0:
                tw3Var.b(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                break;
            default:
                tw3Var.a(null);
                break;
        }
    }
}
