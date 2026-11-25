package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dy3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ky3 c;
    public final /* synthetic */ tw3 d;

    public /* synthetic */ dy3(ky3 ky3Var, tw3 tw3Var, byte b) {
        this.b = b;
        this.c = ky3Var;
        this.d = tw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        tw3 tw3Var = this.d;
        ky3 ky3Var = this.c;
        switch (b) {
            case 0:
                tw3Var.a(Boolean.valueOf(ky3Var.w));
                break;
            default:
                final long jW = ky3Var.w();
                final tw3 tw3Var2 = new tw3();
                tw3Var2.c = new k8t();
                ww3 ww3Var = new ww3(tw3Var2);
                tw3Var2.b = ww3Var;
                tw3Var2.a = cy3.class;
                try {
                    ky3Var.k(new jy3() { // from class: fy3
                        @Override // defpackage.jy3
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            if (!ky3.s(totalCaptureResult, jW)) {
                                return false;
                            }
                            tw3Var2.a(null);
                            return true;
                        }
                    });
                    tw3Var2.a = "waitForSessionUpdateId:" + jW;
                } catch (Exception e) {
                    ww3Var.a(e);
                }
                k4q.V(ww3Var, tw3Var);
                break;
        }
    }
}
