package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x2 implements Runnable {
    public final b6 b;
    public final lpi c;

    public x2(b6 b6Var, ouv ouvVar) {
        this.b = b6Var;
        this.c = ouvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b != this) {
            return;
        }
        if (g3.g.G(this.b, this, g3.g(this.c))) {
            g3.d(this.b, false);
        }
    }
}
