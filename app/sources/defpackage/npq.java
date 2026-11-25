package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class npq extends d63 {
    public final String a = npq.class.getName();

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
        Path pathD = syi.D("M18,17m-13,0a13,13 0,1 1,26 0a13,13 0,1 1,-26 0");
        Path pathD2 = syi.D("M13,29L16.446,32.813C16.863,33.271 17.431,33.5 18,33.5C18.569,33.5 19.137,33.271 19.554,32.813L23,29H13Z");
        Matrix matrix = new Matrix();
        float f = iMin / 36.0f;
        matrix.setScale(f, f);
        matrix.postTranslate(-0.0f, 4.0f);
        pathD.transform(matrix);
        pathD2.transform(matrix);
        return d63.c(bitmap, dhwVar, pathD, pathD2, 6.0f);
    }

    @Override // defpackage.qo00
    public final String b() {
        return this.a;
    }
}
