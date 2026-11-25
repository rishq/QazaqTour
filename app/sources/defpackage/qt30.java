package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qt30 implements cs30 {
    public final /* synthetic */ byte a;
    public final cs30 b;

    public qt30(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ts30(35152, 2, "image/png");
                break;
            case 2:
                this.b = new xt30();
                break;
            default:
                this.b = new ts30(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // defpackage.cs30
    public final List k() {
        switch (this.a) {
            case 0:
                m160 m160Var = o160.c;
                break;
            case 1:
                m160 m160Var2 = o160.c;
                break;
            default:
                m160 m160Var3 = o160.c;
                break;
        }
        return g260.f;
    }

    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) {
        byte b = this.a;
        cs30 cs30Var = this.b;
        switch (b) {
            case 0:
                return ((ts30) cs30Var).l(ds30Var, s5dVar);
            case 1:
                return ((ts30) cs30Var).l(ds30Var, s5dVar);
            default:
                return ((xt30) cs30Var).l(ds30Var, s5dVar);
        }
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        byte b = this.a;
        cs30 cs30Var = this.b;
        switch (b) {
            case 0:
                ((ts30) cs30Var).m(j, j2);
                break;
            case 1:
                ((ts30) cs30Var).m(j, j2);
                break;
            default:
                ((xt30) cs30Var).m(j, j2);
                break;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        byte b = this.a;
        cs30 cs30Var = this.b;
        switch (b) {
            case 0:
                return ((ts30) cs30Var).n(ds30Var);
            case 1:
                return ((ts30) cs30Var).n(ds30Var);
            default:
                return ((xt30) cs30Var).n(ds30Var);
        }
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        byte b = this.a;
        cs30 cs30Var = this.b;
        switch (b) {
            case 0:
                ((ts30) cs30Var).o(es30Var);
                break;
            case 1:
                ((ts30) cs30Var).o(es30Var);
                break;
            default:
                ((xt30) cs30Var).b = es30Var;
                break;
        }
    }
}
