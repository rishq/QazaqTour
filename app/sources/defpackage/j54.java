package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j54 {
    public static final t44 a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new a7i(2));
        a = new t44(linkedHashSet);
    }

    public static void a(Context context, p44 p44Var, t44 t44Var) throws CameraValidator$CameraIdListIncorrectException {
        Integer numB;
        if (Build.VERSION.SDK_INT >= 34 && n7.f(context) != 0) {
            chj.D("CameraValidator", "Virtual device with ID: " + n7.f(context) + " has " + p44Var.c().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e = null;
        if (t44Var != null) {
            try {
                numB = t44Var.b();
                if (numB == null) {
                    chj.c0("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e2) {
                chj.G("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e2);
                return;
            }
        } else {
            numB = null;
        }
        chj.D("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numB);
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (t44Var == null || numB.intValue() == 1)) {
                t44.c.c(p44Var.c());
                i = 1;
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            chj.d0("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (t44Var == null || numB.intValue() == 0)) {
                t44.b.c(p44Var.c());
                i++;
            }
        } catch (IllegalArgumentException e4) {
            e = e4;
            chj.d0("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e);
        }
        try {
            a.c(p44Var.c());
            chj.D("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i++;
        } catch (IllegalArgumentException unused) {
        }
        if (e == null) {
            return;
        }
        chj.F("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + p44Var.c());
        throw new CameraValidator$CameraIdListIncorrectException(i, e);
    }
}
