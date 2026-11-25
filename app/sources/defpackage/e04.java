package defpackage;

import android.hardware.camera2.CameraManager;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e04 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ f04 a;

    public e04(f04 f04Var) {
        this.a = f04Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        Log.d("Camera2PresenceSrc", "System onCameraAccessPrioritiesChanged.");
        dl5.G(new v5e(this.a.a(), (byte) 0));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        str.getClass();
        Log.d("Camera2PresenceSrc", "System onCameraAvailable: ".concat(str));
        dl5.G(new v5e(this.a.a(), (byte) 0));
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        str.getClass();
        Log.d("Camera2PresenceSrc", "System onCameraUnavailable: ".concat(str));
        dl5.G(new v5e(this.a.a(), (byte) 0));
    }
}
