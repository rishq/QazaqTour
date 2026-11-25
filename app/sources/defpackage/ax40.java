package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ax40 implements y050 {
    public final fp50 b;
    public final np40 c;

    public ax40(fp50 fp50Var, np40 np40Var) {
        this.b = fp50Var;
        this.c = np40Var;
    }

    @Override // defpackage.y050
    public final void i() {
        if (this.b.r0) {
            np40 np40Var = this.c;
            synchronized (np40Var.a) {
                mp40 mp40Var = np40Var.d;
                synchronized (mp40Var.f) {
                    mp40Var.k++;
                }
            }
        }
    }

    @Override // defpackage.y050
    public final void c() {
    }

    @Override // defpackage.y050
    public final void d() {
    }

    @Override // defpackage.y050
    public final void n() {
    }

    @Override // defpackage.y050
    public final void p() {
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
    }
}
