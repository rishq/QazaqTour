package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y2 implements Runnable {
    public final puv b;
    public final lpi c;

    public y2(puv puvVar, lpi lpiVar) {
        this.b = puvVar;
        this.c = lpiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b != this) {
            return;
        }
        if (h3.g.r(this.b, this, h3.e(this.c))) {
            h3.b(this.b);
        }
    }
}
