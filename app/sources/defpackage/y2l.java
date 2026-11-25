package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y2l {
    public final SparseArray a;
    public h510 b;

    public y2l(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(h510 h510Var, int i, int i2) {
        int iA = h510Var.a(i);
        SparseArray sparseArray = this.a;
        y2l y2lVar = (y2l) sparseArray.get(iA);
        if (y2lVar == null) {
            y2lVar = new y2l(1);
            sparseArray.put(h510Var.a(i), y2lVar);
        }
        if (i2 > i) {
            y2lVar.a(h510Var, i + 1, i2);
        } else {
            y2lVar.b = h510Var;
        }
    }
}
