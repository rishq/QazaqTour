package defpackage;

import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.CameraControlInternal$CameraControlException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mz3 extends p14 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw3 b;

    public /* synthetic */ mz3(tw3 tw3Var, byte b) {
        this.a = b;
        this.b = tw3Var;
    }

    @Override // defpackage.p14
    public final void a(int i) {
        byte b = this.a;
        tw3 tw3Var = this.b;
        switch (b) {
            case 0:
                tw3Var.b(new ImageCaptureException("Capture request is cancelled because camera is closed", null));
                break;
            default:
                tw3Var.b(new CameraControl$OperationCanceledException("Camera is closed"));
                break;
        }
    }

    @Override // defpackage.p14
    public final void b(int i, b24 b24Var) {
        byte b = this.a;
        tw3 tw3Var = this.b;
        switch (b) {
            case 0:
                tw3Var.a(null);
                break;
            default:
                chj.D("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                tw3Var.a(null);
                break;
        }
    }

    @Override // defpackage.p14
    public final void c(int i, kx50 kx50Var) {
        byte b = this.a;
        tw3 tw3Var = this.b;
        switch (b) {
            case 0:
                tw3Var.b(new ImageCaptureException("Capture request failed with reason " + ((s14) kx50Var.c), null));
                break;
            default:
                tw3Var.b(new CameraControlInternal$CameraControlException());
                break;
        }
    }
}
