package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iu60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cu60 c;

    public /* synthetic */ iu60(cu60 cu60Var, byte b) {
        this.b = b;
        this.c = cu60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        cu60 cu60Var = this.c;
        switch (b) {
            case 0:
                cu60Var.g = cu60Var.l;
                break;
            default:
                cu60Var.l = null;
                break;
        }
    }
}
