package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl$OperationCanceledException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j7z {
    public final ky3 a;
    public final mgl b;
    public final mgl c;
    public final boolean d;
    public boolean e;
    public final int f;
    public tw3 g;
    public boolean h;

    public j7z(ky3 ky3Var, g24 g24Var, dmv dmvVar) {
        this.a = ky3Var;
        boolean zC = o2o.C(new pe(g24Var, (byte) 27));
        this.d = zC;
        int iB = (zC && g24Var.e()) ? g24Var.b() : 0;
        this.f = iB;
        this.b = new mgl(0);
        this.c = new mgl(Integer.valueOf(iB));
        ky3Var.k(new jy3() { // from class: i7z
            @Override // defpackage.jy3
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                j7z j7zVar = this.a;
                if (j7zVar.g != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == j7zVar.h) {
                        j7zVar.g.a(null);
                        j7zVar.g = null;
                    }
                }
                return false;
            }
        });
    }

    public final void a(tw3 tw3Var, int i) {
        if (!this.d) {
            if (tw3Var != null) {
                tw3Var.b(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.e) {
            b(0);
            if (tw3Var != null) {
                tw3Var.b(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        this.h = i != 0;
        this.a.m(i);
        b(i);
        tw3 tw3Var2 = this.g;
        if (tw3Var2 != null) {
            tw3Var2.b(new CameraControl$OperationCanceledException("There is a new enableTorch being set"));
        }
        this.g = tw3Var;
    }

    public final void b(int i) {
        Integer numValueOf = Integer.valueOf(i != 1 ? 0 : 1);
        boolean zS = egj.S();
        mgl mglVar = this.b;
        if (zS) {
            mglVar.k(numValueOf);
        } else {
            mglVar.i(numValueOf);
        }
    }
}
