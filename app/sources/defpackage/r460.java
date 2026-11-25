package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r460 implements Runnable {
    public final x460 b;
    public final lpi c;

    public r460(x460 x460Var, lpi lpiVar) {
        this.b = x460Var;
        this.c = lpiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b != this) {
            return;
        }
        lpi lpiVar = this.c;
        if (x460.g.h(this.b, this, x460.f(lpiVar))) {
            x460.o(this.b, false);
        }
    }
}
