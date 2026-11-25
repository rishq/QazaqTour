package defpackage;

import androidx.camera.core.CameraControl$OperationCanceledException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zx3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ay3 c;
    public final /* synthetic */ tw3 d;

    public /* synthetic */ zx3(ay3 ay3Var, tw3 tw3Var, byte b) {
        this.b = b;
        this.c = ay3Var;
        this.d = tw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        tw3 tw3Var = this.d;
        ay3 ay3Var = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                ay3Var.b = true;
                CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                tw3 tw3Var2 = (tw3) ay3Var.g;
                if (tw3Var2 != null) {
                    tw3Var2.b(cameraControl$OperationCanceledException);
                    ay3Var.g = null;
                }
                ay3Var.g = tw3Var;
                if (ay3Var.a) {
                    ky3 ky3Var = (ky3) ay3Var.c;
                    tw3 tw3Var3 = new tw3();
                    tw3Var3.c = new k8t();
                    ww3 ww3Var = new ww3(tw3Var3);
                    tw3Var3.b = ww3Var;
                    tw3Var3.a = cy3.class;
                    try {
                        ky3Var.c.execute(new dy3(ky3Var, tw3Var3, b2));
                        tw3Var3.a = "updateSessionConfigAsync";
                    } catch (Exception e) {
                        ww3Var.a(e);
                    }
                    k4q.U(ww3Var).k(new a7(ay3Var, (byte) 15), (dmv) ay3Var.d);
                    ay3Var.b = false;
                }
                break;
            default:
                ay3Var.b = true;
                CameraControl$OperationCanceledException cameraControl$OperationCanceledException2 = new CameraControl$OperationCanceledException("Camera2CameraControl was updated with new options.");
                tw3 tw3Var4 = (tw3) ay3Var.g;
                if (tw3Var4 != null) {
                    tw3Var4.b(cameraControl$OperationCanceledException2);
                    ay3Var.g = null;
                }
                ay3Var.g = tw3Var;
                if (ay3Var.a) {
                    ky3 ky3Var2 = (ky3) ay3Var.c;
                    tw3 tw3Var5 = new tw3();
                    tw3Var5.c = new k8t();
                    ww3 ww3Var2 = new ww3(tw3Var5);
                    tw3Var5.b = ww3Var2;
                    tw3Var5.a = cy3.class;
                    try {
                        ky3Var2.c.execute(new dy3(ky3Var2, tw3Var5, b2));
                        tw3Var5.a = "updateSessionConfigAsync";
                    } catch (Exception e2) {
                        ww3Var2.a(e2);
                    }
                    k4q.U(ww3Var2).k(new a7(ay3Var, (byte) 15), (dmv) ay3Var.d);
                    ay3Var.b = false;
                }
                break;
        }
    }
}
