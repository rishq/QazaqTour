package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k5d extends avd {
    public final long b;
    public final boolean c;
    public long d;

    public k5d(tsw tswVar, long j, boolean z) {
        super(tswVar);
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.avd, defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        fm3Var.getClass();
        long j2 = this.d;
        long j3 = this.b;
        if (j2 > j3) {
            j = 0;
        } else if (this.c) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long j5 = super.read(fm3Var, j);
        if (j5 != -1) {
            this.d += j5;
        }
        long j6 = this.d;
        if ((j6 >= j3 || j5 != -1) && j6 <= j3) {
            return j5;
        }
        if (j5 > 0 && j6 > j3) {
            long j7 = fm3Var.c - (j6 - j3);
            fm3 fm3Var2 = new fm3();
            fm3Var2.f1(fm3Var);
            fm3Var.S(fm3Var2, j7);
            fm3Var2.a();
        }
        StringBuilder sbP = fbu.p(j3, "expected ", " bytes but got ");
        sbP.append(this.d);
        throw new IOException(sbP.toString());
    }
}
