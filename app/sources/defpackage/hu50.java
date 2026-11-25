package defpackage;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hu50 extends ku50 {
    public static final hu50 e = new hu50();

    @Override // defpackage.ku50
    public final void a(boolean z) {
        Iterator it = Collections.unmodifiableCollection(iu50.c.a).iterator();
        while (it.hasNext()) {
            vu50 vu50Var = ((xt50) it.next()).d;
            if (vu50Var.b.get() != 0) {
                ou50.b(vu50Var.a(), "setState", true != z ? "backgrounded" : "foregrounded", vu50Var.a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ku50
    public final boolean b() {
        Iterator it = Collections.unmodifiableCollection(iu50.c.b).iterator();
        while (it.hasNext()) {
            View view = (View) ((xt50) it.next()).c.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
