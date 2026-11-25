package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dxv extends jxv {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Matrix c;

    public dxv(ArrayList arrayList, Matrix matrix) {
        this.b = arrayList;
        this.c = matrix;
    }

    @Override // defpackage.jxv
    public final void a(Matrix matrix, hwv hwvVar, int i, Canvas canvas) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((jxv) it.next()).a(this.c, hwvVar, i, canvas);
        }
    }
}
