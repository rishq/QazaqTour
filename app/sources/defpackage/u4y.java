package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u4y implements cm20 {
    public final WeakReference a;
    public int b;
    public int c;

    public u4y(x4y x4yVar) {
        this.a = new WeakReference(x4yVar);
    }

    @Override // defpackage.cm20
    public final void a(int i, float f) {
        x4y x4yVar = (x4y) this.a.get();
        if (x4yVar != null) {
            int i2 = this.c;
            x4yVar.m(i, f, i2 != 2 || this.b == 1, (i2 == 2 && this.b == 0) ? false : true);
        }
    }

    @Override // defpackage.cm20
    public final void b(int i) {
        this.b = this.c;
        this.c = i;
    }

    @Override // defpackage.cm20
    public final void c(int i) {
        x4y x4yVar = (x4y) this.a.get();
        if (x4yVar == null || x4yVar.getSelectedTabPosition() == i || i >= x4yVar.getTabCount()) {
            return;
        }
        int i2 = this.c;
        x4yVar.k(x4yVar.g(i), i2 == 0 || (i2 == 2 && this.b == 0));
    }
}
