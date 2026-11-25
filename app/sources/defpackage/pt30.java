package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pt30 implements cs30 {
    public final /* synthetic */ byte a;
    public final rd50 b;
    public final ts30 c;

    public pt30(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rd50(4);
                this.c = new ts30(-1, -1, "image/heif");
                break;
            case 2:
                this.b = new rd50(4);
                this.c = new ts30(-1, -1, "image/webp");
                break;
            default:
                this.b = new rd50(4);
                this.c = new ts30(-1, -1, "image/avif");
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
        ts30 ts30Var = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ts30Var.l(ds30Var, s5dVar);
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        byte b = this.a;
        ts30 ts30Var = this.c;
        switch (b) {
            case 0:
                ts30Var.m(j, j2);
                break;
            case 1:
                ts30Var.m(j, j2);
                break;
            default:
                ts30Var.m(j, j2);
                break;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        byte b = this.a;
        rd50 rd50Var = this.b;
        switch (b) {
            case 0:
                tr30 tr30Var = (tr30) ds30Var;
                tr30Var.a(4, false);
                rd50Var.g(4);
                tr30Var.B(rd50Var.a, 0, 4, false);
                if (rd50Var.B() == 1718909296) {
                    rd50Var.g(4);
                    tr30Var.B(rd50Var.a, 0, 4, false);
                    if (rd50Var.B() == 1635150182) {
                        return true;
                    }
                }
                return false;
            case 1:
                tr30 tr30Var2 = (tr30) ds30Var;
                tr30Var2.a(4, false);
                rd50Var.g(4);
                tr30Var2.B(rd50Var.a, 0, 4, false);
                if (rd50Var.B() == 1718909296) {
                    rd50Var.g(4);
                    tr30Var2.B(rd50Var.a, 0, 4, false);
                    if (rd50Var.B() == 1751476579) {
                        return true;
                    }
                }
                return false;
            default:
                rd50Var.g(4);
                tr30 tr30Var3 = (tr30) ds30Var;
                tr30Var3.B(rd50Var.a, 0, 4, false);
                if (rd50Var.B() == 1380533830) {
                    tr30Var3.a(4, false);
                    rd50Var.g(4);
                    tr30Var3.B(rd50Var.a, 0, 4, false);
                    if (rd50Var.B() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        byte b = this.a;
        ts30 ts30Var = this.c;
        switch (b) {
            case 0:
                ts30Var.o(es30Var);
                break;
            case 1:
                ts30Var.o(es30Var);
                break;
            default:
                ts30Var.o(es30Var);
                break;
        }
    }
}
