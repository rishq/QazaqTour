package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ppq extends d63 {
    public final String a = ppq.class.getName();

    @Override // defpackage.qo00
    public final Bitmap a(Bitmap bitmap, dhw dhwVar) {
        ut3 ut3Var = dhwVar.a;
        cg9 cg9Var = ut3Var instanceof cg9 ? (cg9) ut3Var : null;
        if (cg9Var == null) {
            k530.f("Width required for poi pin");
            return null;
        }
        int i = cg9Var.c;
        ut3 ut3Var2 = dhwVar.b;
        cg9 cg9Var2 = ut3Var2 instanceof cg9 ? (cg9) ut3Var2 : null;
        if (cg9Var2 == null) {
            k530.f("Height required for poi pin");
            return null;
        }
        int iMin = Math.min(i, cg9Var2.c);
        Path pathD = syi.D("M44.5,42m-38.5,0a38.5,38.5 0,1 1,77 0a38.5,38.5 0,1 1,-77 0");
        Path pathD2 = syi.D("M42.548,85.326L37.5,81H51.5L46.452,85.326C45.329,86.289 43.671,86.289 42.548,85.326Z");
        Matrix matrix = new Matrix();
        float f = iMin / 86.0f;
        matrix.setScale(f, f);
        matrix.postTranslate(-5.0f, 4.0f);
        pathD.transform(matrix);
        pathD2.transform(matrix);
        return d63.c(bitmap, dhwVar, pathD, pathD2, 8.0f);
    }

    @Override // defpackage.qo00
    public final String b() {
        return this.a;
    }
}
