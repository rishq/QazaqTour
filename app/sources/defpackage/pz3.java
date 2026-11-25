package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pz3 implements jy3 {
    public final tw3 a;
    public final ww3 b;
    public final gz3 c;

    public pz3(gz3 gz3Var) {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        try {
            this.a = tw3Var;
            tw3Var.a = "waitFor3AResult";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        this.b = ww3Var;
        this.c = gz3Var;
    }

    @Override // defpackage.jy3
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        boolean zI;
        gz3 gz3Var = this.c;
        if (gz3Var != null) {
            switch (gz3Var.b) {
                case 2:
                    zI = vz3.i(totalCaptureResult, false);
                    break;
                case 3:
                default:
                    zI = vz3.i(totalCaptureResult, true);
                    break;
                case 4:
                    zI = vz3.i(totalCaptureResult, false);
                    break;
            }
            if (!zI) {
                return false;
            }
        }
        this.a.a(totalCaptureResult);
        return true;
    }
}
