package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hbg extends fz3 {
    public static final hbg b = new hbg();

    @Override // defpackage.fz3
    public final void a(ebg ebgVar, vz3 vz3Var) {
        super.a(ebgVar, vz3Var);
        zgl zglVarJ = zgl.j();
        er2 er2Var = ebg.c;
        if (ebgVar.e(er2Var)) {
            int iIntValue = ((Integer) ebgVar.g(er2Var)).intValue();
            if (((ImageCapturePixelHDRPlusQuirk) lb9.a.d(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    zglVarJ.n(d04.n0(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    zglVarJ.n(d04.n0(key2), Boolean.FALSE);
                }
            }
        }
        vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
    }
}
