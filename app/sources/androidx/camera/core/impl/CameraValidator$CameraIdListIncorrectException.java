package androidx.camera.core.impl;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class CameraValidator$CameraIdListIncorrectException extends Exception {
    public final int b;

    public CameraValidator$CameraIdListIncorrectException(int i, IllegalArgumentException illegalArgumentException) {
        super("Expected camera missing from device.", illegalArgumentException);
        this.b = i;
    }
}
