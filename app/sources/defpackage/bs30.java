package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bs30 implements xs30 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.xs30
    public final void a(rd50 rd50Var, int i, int i2) {
        rd50Var.k(i);
    }

    @Override // defpackage.xs30
    public final void b(int i, rd50 rd50Var) {
        rd50Var.k(i);
    }

    @Override // defpackage.xs30
    public final int d(qt60 qt60Var, int i, boolean z) {
        return e(qt60Var, i, z);
    }

    @Override // defpackage.xs30
    public final int e(qt60 qt60Var, int i, boolean z) throws EOFException {
        int iS = qt60Var.s(this.a, 0, Math.min(4096, i));
        if (iS != -1) {
            return iS;
        }
        if (z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    @Override // defpackage.xs30
    public final void f(r670 r670Var) {
    }

    @Override // defpackage.xs30
    public final void c(long j, int i, int i2, int i3, ws30 ws30Var) {
    }
}
