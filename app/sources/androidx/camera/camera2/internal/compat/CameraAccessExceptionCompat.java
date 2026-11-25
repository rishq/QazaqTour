package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import defpackage.fta;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class CameraAccessExceptionCompat extends Exception {
    public static final Set c = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));
    public static final Set d = Collections.unmodifiableSet(new HashSet(Arrays.asList(Integer.valueOf(fta.NOT_ALLOWED), Integer.valueOf(fta.EMPTY_PERMISSION_LIST))));
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    public CameraAccessExceptionCompat(String str, AssertionError assertionError) {
        Integer numValueOf = Integer.valueOf(fta.EMPTY_PERMISSION_LIST);
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", numValueOf, str), assertionError);
        this.b = fta.EMPTY_PERMISSION_LIST;
        if (c.contains(numValueOf)) {
            new CameraAccessException(fta.EMPTY_PERMISSION_LIST, str, assertionError);
        }
    }

    public CameraAccessExceptionCompat(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.b = fta.NOT_ALLOWED;
        if (c.contains(Integer.valueOf(fta.NOT_ALLOWED))) {
            new CameraAccessException(fta.NOT_ALLOWED, null, runtimeException);
        }
    }

    public CameraAccessExceptionCompat(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.b = cameraAccessException.getReason();
    }
}
