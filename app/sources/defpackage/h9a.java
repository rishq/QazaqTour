package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h9a extends o41 {
    public final g9a l;

    public h9a(TextView textView) {
        this.l = new g9a(textView);
    }

    @Override // defpackage.o41
    public final boolean L() {
        return this.l.n;
    }

    @Override // defpackage.o41
    public final void V(boolean z) {
        if (r8a.d()) {
            this.l.V(z);
        }
    }

    @Override // defpackage.o41
    public final void W(boolean z) {
        boolean zD = r8a.d();
        g9a g9aVar = this.l;
        if (zD) {
            g9aVar.W(z);
        } else {
            g9aVar.n = z;
        }
    }

    @Override // defpackage.o41
    public final TransformationMethod j0(TransformationMethod transformationMethod) {
        return !r8a.d() ? transformationMethod : this.l.j0(transformationMethod);
    }

    @Override // defpackage.o41
    public final InputFilter[] z(InputFilter[] inputFilterArr) {
        return !r8a.d() ? inputFilterArr : this.l.z(inputFilterArr);
    }
}
