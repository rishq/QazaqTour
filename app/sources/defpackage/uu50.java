package defpackage;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uu50 {
    public static final uu50 d;
    public WeakReference a;
    public boolean b;
    public boolean c;

    static {
        uu50 uu50Var = new uu50();
        uu50Var.b = false;
        uu50Var.c = false;
        d = uu50Var;
    }

    public final void a(boolean z, boolean z2) {
        if ((z2 || z) == (this.c || this.b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(iu50.c.a).iterator();
        while (it.hasNext()) {
            vu50 vu50Var = ((xt50) it.next()).d;
            boolean z3 = z2 || z;
            if (vu50Var.b.get() != 0) {
                ou50.b(vu50Var.a(), "setDeviceLockState", true != z3 ? "unlocked" : "locked");
            }
        }
    }
}
