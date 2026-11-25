package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p7i implements yyj {
    public final /* synthetic */ skd b;

    public p7i(skd skdVar) {
        this.b = skdVar;
    }

    @Override // defpackage.yyj
    public final void b() {
        Iterator it = ((LinkedHashSet) this.b.d).iterator();
        while (it.hasNext()) {
            ((yyj) it.next()).b();
        }
    }

    @Override // defpackage.yyj
    public final void c() {
        Iterator it = ((LinkedHashSet) this.b.d).iterator();
        while (it.hasNext()) {
            ((yyj) it.next()).c();
        }
    }

    @Override // defpackage.yyj
    public final void d() {
        Iterator it = ((LinkedHashSet) this.b.d).iterator();
        while (it.hasNext()) {
            ((yyj) it.next()).b();
        }
    }

    @Override // defpackage.yyj
    public final void f() {
        Iterator it = ((LinkedHashSet) this.b.d).iterator();
        while (it.hasNext()) {
            ((yyj) it.next()).f();
        }
    }
}
