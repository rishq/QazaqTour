package defpackage;

import android.graphics.Matrix;
import android.media.MediaCodecInfo;
import android.view.View;
import com.google.android.gms.internal.ads.zzsn;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class un20 {
    public static float a(View view) {
        return view.getTransitionAlpha();
    }

    public static void b(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    public static void c(View view, float f) {
        view.setTransitionAlpha(f);
    }

    public static void d(View view, int i) {
        view.setTransitionVisibility(i);
    }

    public static void e(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public static void f(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public static int g(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointD = lpk.d(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (vgk.b(supportedPerformancePoints.get(i4)).covers(performancePointD)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && gw40.a == null) {
                if (vi50.a >= 35) {
                    z = false;
                } else {
                    int iH = h(false);
                    int iH2 = h(true);
                    if (iH != 0 && (iH2 != 0 ? !(iH != 2 || iH2 != 2) : iH == 2)) {
                        z = false;
                    }
                }
                gw40.a = Boolean.valueOf(z);
                if (z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static int h(boolean z) {
        List supportedPerformancePoints;
        try {
            r570 r570Var = new r570();
            r570Var.c("video/avc");
            r670 r670Var = new r670(r570Var);
            if (r670Var.m != null) {
                g260 g260VarC = u170.c(r670Var, z, false);
                for (int i = 0; i < g260VarC.e; i++) {
                    if (((h170) g260VarC.get(i)).d != null && ((h170) g260VarC.get(i)).d.getVideoCapabilities() != null && (supportedPerformancePoints = ((h170) g260VarC.get(i)).d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        lpk.g();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (vgk.b(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (zzsn unused) {
        }
        return 0;
    }
}
