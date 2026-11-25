package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h8i implements l7i, k8i {
    public final HashSet b = new HashSet();
    public final m7i c;

    public h8i(m7i m7iVar) {
        this.c = m7iVar;
        m7iVar.a(this);
    }

    @Override // defpackage.l7i
    public final void A(i8i i8iVar) {
        this.b.remove(i8iVar);
    }

    @Override // defpackage.l7i
    public final void b(i8i i8iVar) {
        this.b.add(i8iVar);
        m7i m7iVar = this.c;
        if (m7iVar.b() == k7i.DESTROYED) {
            i8iVar.onDestroy();
        } else if (m7iVar.b().isAtLeast(k7i.STARTED)) {
            i8iVar.onStart();
        } else {
            i8iVar.onStop();
        }
    }

    @h5o(j7i.ON_DESTROY)
    public void onDestroy(l8i l8iVar) {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onDestroy();
        }
        l8iVar.getLifecycle().c(this);
    }

    @h5o(j7i.ON_START)
    public void onStart(l8i l8iVar) {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onStart();
        }
    }

    @h5o(j7i.ON_STOP)
    public void onStop(l8i l8iVar) {
        Iterator it = ta20.K(this.b).iterator();
        while (it.hasNext()) {
            ((i8i) it.next()).onStop();
        }
    }
}
