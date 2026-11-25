package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sxa extends io6 {
    public static final /* synthetic */ int e = 0;
    public long b;
    public boolean c;
    public x42 d;

    public final void B(li9 li9Var) {
        x42 x42Var = this.d;
        if (x42Var == null) {
            x42Var = new x42();
            this.d = x42Var;
        }
        x42Var.addLast(li9Var);
    }

    public final void E(boolean z) {
        this.b = (z ? 4294967296L : 1L) + this.b;
        if (z) {
            return;
        }
        this.c = true;
    }

    public abstract long G();

    public final boolean H() {
        x42 x42Var = this.d;
        if (x42Var == null) {
            return false;
        }
        li9 li9Var = (li9) (x42Var.isEmpty() ? null : x42Var.removeFirst());
        if (li9Var == null) {
            return false;
        }
        li9Var.run();
        return true;
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        bb20.n(i);
        return str != null ? new ikl(this, str) : this;
    }

    public final void r(boolean z) {
        long j = this.b - (z ? 4294967296L : 1L);
        this.b = j;
        if (j <= 0 && this.c) {
            shutdown();
        }
    }

    public abstract void shutdown();
}
