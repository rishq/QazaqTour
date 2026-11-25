package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vl20 extends yl20 {
    public float[] g;
    public l76 h;

    @Override // defpackage.yl20
    public final void c(l76 l76Var) {
        this.h = l76Var;
    }

    @Override // defpackage.yl20
    public final void d(View view, float f) {
        float[] fArr = this.g;
        fArr[0] = a(f);
        c0f.L(this.h, view, fArr);
    }
}
