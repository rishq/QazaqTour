package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l9x implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vl40 c;

    public /* synthetic */ l9x(vl40 vl40Var, byte b) {
        this.b = b;
        this.c = vl40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        vl40 vl40Var = this.c;
        switch (b) {
            case 0:
                vl40Var.b();
                break;
            default:
                vl40Var.b();
                break;
        }
    }
}
