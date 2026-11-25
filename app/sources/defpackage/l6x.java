package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l6x implements k6x {
    public final a92 b = new a92();

    public final boolean c(int i) {
        return (this.b.get() & i) != 0;
    }

    public final void e(int i) {
        a92 a92Var;
        int i2;
        do {
            a92Var = this.b;
            i2 = a92Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!a92Var.compareAndSet(i2, i2 | i));
    }
}
