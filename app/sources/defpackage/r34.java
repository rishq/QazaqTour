package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r34 {
    public final xp30 a;
    public final ArrayMap b = new ArrayMap(4);

    public r34(xp30 xp30Var) {
        this.a = xp30Var;
    }

    public static r34 a(Context context) {
        xp30 s34Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            s34Var = new t34(context, (byte) 10);
        } else {
            s34Var = i >= 29 ? new s34(context, (byte) 10) : new xp30(context, (byte) 10);
        }
        return new r34(s34Var);
    }

    public final g24 b(String str) {
        g24 g24Var;
        synchronized (this.b) {
            g24Var = (g24) this.b.get(str);
            if (g24Var == null) {
                try {
                    g24 g24Var2 = new g24(this.a.s(str), str);
                    this.b.put(str, g24Var2);
                    g24Var = g24Var2;
                } catch (AssertionError e) {
                    throw new CameraAccessExceptionCompat(e.getMessage(), e);
                }
            }
        }
        return g24Var;
    }

    public final String[] c() {
        try {
            return ((CameraManager) this.a.b).getCameraIdList();
        } catch (CameraAccessException e) {
            throw new CameraAccessExceptionCompat(e);
        }
    }
}
