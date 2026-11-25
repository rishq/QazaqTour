package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d04 extends owm {
    public static final er2 e = new er2("camera2.captureRequest.templateType", Integer.TYPE, null);
    public static final er2 f = new er2("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);
    public static final er2 g = new er2("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);
    public static final er2 h = new er2("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);
    public static final er2 i = new er2("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);
    public static final er2 j = new er2("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static er2 n0(CaptureRequest.Key key) {
        return new er2("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
