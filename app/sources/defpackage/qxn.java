package defpackage;

import android.os.Build;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qxn {
    public static final Set b;
    public final f18 a;

    static {
        b = Build.VERSION.SDK_INT >= 33 ? w52.a0(new ajl[]{new ajl(uvp.CAMERA, null, null), new ajl(uvp.READ_MEDIA_IMAGES, null, null)}) : w52.a0(new ajl[]{new ajl(uvp.CAMERA, null, null), new ajl(uvp.READ_EXTERNAL_STORAGE, null, null)});
    }

    public qxn(f18 f18Var) {
        f18Var.getClass();
        this.a = f18Var;
    }
}
