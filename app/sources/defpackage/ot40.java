package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ot40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gt40 c;

    public /* synthetic */ ot40(gt40 gt40Var, byte b) {
        this.b = b;
        this.c = gt40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        gt40 gt40Var = this.c;
        switch (b) {
            case 0:
                gt40Var.destroy();
                break;
            case 1:
                gt40Var.onResume();
                break;
            case 2:
                gt40Var.onPause();
                break;
            case 3:
                gt40Var.destroy();
                break;
            case 4:
                gt40Var.c("onSdkImpression", new j52(0));
                break;
            case 5:
                gt40Var.destroy();
                break;
            default:
                gt40Var.M();
                break;
        }
    }
}
