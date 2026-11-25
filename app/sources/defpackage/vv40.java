package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vv40 implements Runnable {
    public final z450 b;
    public final r250 c;

    public vv40(z450 z450Var, r250 r250Var) {
        this.b = z450Var;
        this.c = r250Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b != this) {
            return;
        }
        r250 r250Var = this.c;
        if (nw40.h.j(this.b, this, z450.g(r250Var))) {
            z450.i(this.b);
        }
    }
}
