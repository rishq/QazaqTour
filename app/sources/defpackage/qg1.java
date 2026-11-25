package defpackage;

import com.mapbox.maps.Style;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qg1 implements d9k, dbk, bck {
    public xs2 b;
    public final ArrayList c = new ArrayList();
    public int d;
    public int e;

    @Override // defpackage.bck
    public final void a(Style style) {
        style.getClass();
    }

    @Override // defpackage.d9k
    public final void c() {
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            og1 og1Var = (og1) ((WeakReference) it.next()).get();
            if (og1Var != null) {
                og1Var.h();
            }
        }
        arrayList.clear();
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.b = xs2Var;
    }

    @Override // defpackage.dbk
    public final void onSizeChanged(int i, int i2) {
        this.d = i;
        this.e = i2;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            og1 og1Var = (og1) ((WeakReference) it.next()).get();
            if (og1Var != null) {
                og1Var.i(i, i2);
            }
        }
    }

    @Override // defpackage.d9k
    public final void initialize() {
    }
}
