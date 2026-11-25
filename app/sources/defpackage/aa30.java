package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aa30 implements Runnable {
    public final ba30 b;
    public final r830 c;

    public aa30(ba30 ba30Var, r830 r830Var) {
        this.b = ba30Var;
        this.c = r830Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.d) {
            try {
                if (((aa30) this.b.b.remove(this.c)) != null) {
                    ut8 ut8Var = (ut8) this.b.c.remove(this.c);
                    if (ut8Var != null) {
                        r830 r830Var = this.c;
                        tgj.d().a(ut8.p, "Exceeded time limits on execution for " + r830Var);
                        ut8Var.i.execute(new tt8(ut8Var, (byte) 0));
                    }
                } else {
                    tgj.d().a("WrkTimerRunnable", "Timer with " + this.c + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
