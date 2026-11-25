package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jh40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hh40 c;

    public /* synthetic */ jh40(hh40 hh40Var, byte b) {
        this.b = b;
        this.c = hh40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        hh40 hh40Var = this.c;
        switch (b) {
            case 0:
                hh40Var.b.destroy();
                break;
            case 1:
                hh40Var.b.destroy();
                break;
            default:
                hh40Var.i("/result", if40.o);
                hh40Var.b.destroy();
                break;
        }
    }
}
