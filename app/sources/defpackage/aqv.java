package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aqv extends zpv {
    public static aqv d(mq10 mq10Var, Size size) {
        if (((g04) mq10Var.b(mq10.Y0, null)) == null) {
            bwm.w((String) mq10Var.b(bey.T0, mq10Var.toString()), "Implementation is missing option unpacker for ");
            return null;
        }
        aqv aqvVar = new aqv();
        gqv gqvVar = (gqv) mq10Var.b(mq10.W0, null);
        ebo eboVar = ebo.d;
        int i = gqv.a().g.c;
        if (gqvVar != null) {
            i = gqvVar.g.c;
            for (CameraDevice.StateCallback stateCallback : gqvVar.c) {
                ArrayList arrayList = aqvVar.c;
                if (!arrayList.contains(stateCallback)) {
                    arrayList.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : gqvVar.d) {
                ArrayList arrayList2 = aqvVar.d;
                if (!arrayList2.contains(stateCallback2)) {
                    arrayList2.add(stateCallback2);
                }
            }
            aqvVar.b.a(gqvVar.g.e);
            eboVar = gqvVar.g.b;
        }
        aqvVar.b.e = zgl.k(eboVar);
        if (mq10Var instanceof k4r) {
            Rational rational = l4r.a;
            if (((PreviewPixelHDRnetQuirk) lb9.a.d(PreviewPixelHDRnetQuirk.class)) != null && !l4r.a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                zgl zglVarJ = zgl.j();
                zglVarJ.n(d04.n0(CaptureRequest.TONEMAP_MODE), 2);
                aqvVar.b.c(new d04(ebo.i(zglVarJ), (byte) 11));
            }
        }
        aqvVar.b.a = ((Integer) mq10Var.b(d04.e, Integer.valueOf(i))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) mq10Var.b(d04.g, new s24());
        ArrayList arrayList3 = aqvVar.c;
        if (!arrayList3.contains(stateCallback3)) {
            arrayList3.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) mq10Var.b(d04.h, new e24());
        ArrayList arrayList4 = aqvVar.d;
        if (!arrayList4.contains(stateCallback4)) {
            arrayList4.add(stateCallback4);
        }
        x74 x74Var = new x74((CameraCaptureSession.CaptureCallback) mq10Var.b(d04.i, new ez3()));
        aqvVar.b.b(x74Var);
        ArrayList arrayList5 = aqvVar.e;
        if (!arrayList5.contains(x74Var)) {
            arrayList5.add(x74Var);
        }
        er2 er2Var = mq10.j1;
        Integer num = (Integer) mq10Var.b(er2Var, 0);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            vz3 vz3Var = aqvVar.b;
            if (iIntValue != 0) {
                ((zgl) vz3Var.e).n(er2Var, num);
            }
        }
        int iC = mq10Var.C();
        if (iC != 0) {
            vz3 vz3Var2 = aqvVar.b;
            if (iC != 0) {
                ((zgl) vz3Var2.e).n(mq10.h1, Integer.valueOf(iC));
            }
        }
        zgl zglVarJ2 = zgl.j();
        er2 er2Var2 = d04.j;
        zglVarJ2.n(er2Var2, (String) mq10Var.b(er2Var2, null));
        er2 er2Var3 = d04.f;
        Long l = (Long) mq10Var.b(er2Var3, -1L);
        l.getClass();
        zglVarJ2.n(er2Var3, l);
        aqvVar.b.c(zglVarJ2);
        aqvVar.b.c(mpd.k(mq10Var).e());
        return aqvVar;
    }

    public final void a(lq5 lq5Var) {
        this.b.c(lq5Var);
    }

    public final void b(bt8 bt8Var, cx9 cx9Var, int i) {
        xs4 xs4VarA = vu2.a(bt8Var);
        if (cx9Var == null) {
            k530.j("Null dynamicRange");
            return;
        }
        xs4VarA.c = cx9Var;
        xs4VarA.f = Integer.valueOf(i);
        this.a.add(xs4VarA.e());
        this.b.d(bt8Var);
    }

    public final gqv c() {
        return new gqv(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.e(), this.f, this.g, this.h, this.i);
    }
}
