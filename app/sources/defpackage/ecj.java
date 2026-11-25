package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ecj {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public boolean c;

    public ecj(ky3 ky3Var, g24 g24Var, dmv dmvVar) {
        new AtomicInteger(-1);
        this.b = new Object();
        boolean zA = a(g24Var);
        new mgl(-1);
        hnj hnjVar = new hnj();
        if (zA) {
            ky3Var.k(hnjVar);
        }
    }

    public static boolean a(g24 g24Var) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) g24Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i : iArr) {
                if (i == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ecj b() {
        return new ecj(null, true);
    }

    public static ecj e(Object obj) {
        return new ecj(obj, false);
    }

    public Object c() {
        return this.b;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.c ? "FALL_THROUGH" : String.valueOf(this.b);
            default:
                return super.toString();
        }
    }

    public ecj(Object obj, boolean z) {
        this.b = obj;
        this.c = z;
    }
}
