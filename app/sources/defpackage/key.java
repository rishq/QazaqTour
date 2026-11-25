package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class key extends eey {
    public final Runnable d;

    public key(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.d;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(yg8.E(runnable));
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        return u.o(sb, this.c ? "Blocking" : "Non-blocking", ']');
    }
}
