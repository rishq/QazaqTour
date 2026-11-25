package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bl50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dl50 c;

    public /* synthetic */ bl50(dl50 dl50Var, byte b) {
        this.b = b;
        this.c = dl50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        dl50 dl50Var = this.c;
        switch (b) {
            case 0:
                dl50Var.d.execute(new bl50(dl50Var, (byte) 1));
                break;
            default:
                dl50Var.a.set(new cl50(dl50Var.e.g(), dl50Var.f, dl50Var.c));
                break;
        }
    }
}
