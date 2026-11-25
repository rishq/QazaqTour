package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b540 extends d540 {
    public final n440 i;
    public final long j;

    public b540(k440 k440Var, z140 z140Var, int i, n440 n440Var) {
        super(k440Var, "mL/M8ecQGt8RmCRDQPcbWEE+oWeZ4Wc+YCIErjOqEy2nibA6S7moTyTBkn8UDgvs", "KC/lBg1nYoL5pL7BWJbzywoEHmWUpTVVfaLhnCVLguw=", z140Var, i, 53);
        this.i = n440Var;
        if (n440Var != null) {
            if (n440Var.m <= -2) {
                WeakReference weakReference = n440Var.i;
                if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                    n440Var.m = -3L;
                }
            }
            this.j = n440Var.m;
        }
    }

    @Override // defpackage.d540
    public final void a() {
        if (this.i != null) {
            long jLongValue = ((Long) this.f.invoke(null, Long.valueOf(this.j))).longValue();
            z140 z140Var = this.e;
            z140Var.d();
            m240.T((m240) z140Var.c, jLongValue);
        }
    }
}
