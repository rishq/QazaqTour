package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q14 extends p14 {
    public final ArrayList a = new ArrayList();

    public q14(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p14 p14Var = (p14) it.next();
            if (!(p14Var instanceof r14)) {
                this.a.add(p14Var);
            }
        }
    }

    @Override // defpackage.p14
    public final void a(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((p14) it.next()).a(i);
        }
    }

    @Override // defpackage.p14
    public final void b(int i, b24 b24Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((p14) it.next()).b(i, b24Var);
        }
    }

    @Override // defpackage.p14
    public final void c(int i, kx50 kx50Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((p14) it.next()).c(i, kx50Var);
        }
    }

    @Override // defpackage.p14
    public final void d(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((p14) it.next()).d(i);
        }
    }
}
