package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dk20 implements k8i {
    public final WeakReference b;

    public dk20(ek20 ek20Var) {
        this.b = new WeakReference(ek20Var);
    }

    @h5o(j7i.ON_START)
    public void onStart() {
        ek20 ek20Var = (ek20) this.b.get();
        if (ek20Var != null) {
            ek20Var.f();
        }
    }
}
