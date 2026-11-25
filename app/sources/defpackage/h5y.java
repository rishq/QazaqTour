package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h5y extends hm20 {
    public final WeakReference a;
    public byte c = 0;
    public byte b = 0;

    public h5y(x4y x4yVar) {
        this.a = new WeakReference(x4yVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hm20
    public final void a(int i) {
        this.b = this.c;
        this.c = i;
    }

    @Override // defpackage.hm20
    public final void b(int i, float f, int i2) {
        x4y x4yVar = (x4y) this.a.get();
        if (x4yVar != null) {
            byte b = this.c;
            x4yVar.m(i, f, b != 2 || this.b == 1, (b == 2 && this.b == 0) ? false : true);
        }
    }

    @Override // defpackage.hm20
    public final void c(int i) {
        x4y x4yVar = (x4y) this.a.get();
        if (x4yVar == null || x4yVar.getSelectedTabPosition() == i || i >= x4yVar.getTabCount()) {
            return;
        }
        byte b = this.c;
        x4yVar.k(x4yVar.g(i), b == 0 || (b == 2 && this.b == 0));
    }
}
