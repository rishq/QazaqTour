package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wy40 implements q150, s540 {
    public final fp50 b;
    public final f150 c;
    public final w150 d;
    public final AtomicBoolean e = new AtomicBoolean();
    public final AtomicBoolean f = new AtomicBoolean();

    public wy40(fp50 fp50Var, f150 f150Var, w150 w150Var) {
        this.b = fp50Var;
        this.c = f150Var;
        this.d = w150Var;
    }

    @Override // defpackage.q150
    public final synchronized void D0() {
        if (this.b.e != 1) {
            if (this.e.compareAndSet(false, true)) {
                this.c.i();
            }
        }
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        if (this.b.e == 1 && r540Var.j && this.e.compareAndSet(false, true)) {
            this.c.i();
        }
        if (r540Var.j && this.f.compareAndSet(false, true)) {
            w150 w150Var = this.d;
            synchronized (w150Var) {
                w150Var.R1(new xpu((byte) 20));
            }
        }
    }
}
