package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bt40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ct40 c;

    public /* synthetic */ bt40(ct40 ct40Var, byte b) {
        this.b = b;
        this.c = ct40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ct40 ct40Var = this.c;
        switch (b) {
            case 0:
                iq40 iq40Var = ct40Var.f;
                if (iq40Var != null) {
                    iq40Var.g();
                }
                break;
            case 1:
                iq40 iq40Var2 = ct40Var.f;
                if (iq40Var2 != null) {
                    if (!ct40Var.g) {
                        iq40Var2.h();
                        ct40Var.g = true;
                    }
                    ct40Var.f.f();
                }
                break;
            default:
                iq40 iq40Var3 = ct40Var.f;
                if (iq40Var3 != null) {
                    iq40Var3.e();
                }
                break;
        }
    }
}
