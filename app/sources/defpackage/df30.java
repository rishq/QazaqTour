package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class df30 {
    public final ky3 a;
    public final jf30 b;
    public final mgl c;
    public final cf30 d;
    public boolean e = false;
    public final bf30 f = new bf30(this);

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    public df30(ky3 ky3Var, g24 g24Var, dmv dmvVar) {
        Range range;
        cf30 q81Var;
        this.a = ky3Var;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                range = (Range) g24Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            } catch (AssertionError e) {
                chj.d0("ZoomControl", "AssertionError, fail to get camera characteristic.", e);
                range = null;
            }
            if (range != null) {
                q81Var = new q81(g24Var);
            } else {
                q81Var = new z340((Object) g24Var, (byte) 14);
            }
        } else {
            q81Var = new z340((Object) g24Var, (byte) 14);
        }
        this.d = q81Var;
        jf30 jf30Var = new jf30(q81Var.l(), q81Var.d());
        this.b = jf30Var;
        jf30Var.e();
        this.c = new mgl(new ot2(jf30Var.d(), jf30Var.b(), jf30Var.c(), jf30Var.a()));
        ky3Var.k(this.f);
    }
}
