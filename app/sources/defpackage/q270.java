package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q270 implements uy50 {
    public final uy50 b;
    public final int c;
    public final u370 d;
    public final byte[] e;
    public int f;

    public q270(uy50 uy50Var, int i, u370 u370Var) {
        i150.d(i > 0);
        this.b = uy50Var;
        this.c = i;
        this.d = u370Var;
        this.e = new byte[1];
        this.f = i;
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
        qe60Var.getClass();
        this.b.b(qe60Var);
    }

    @Override // defpackage.uy50
    public final Map c() {
        return this.b.c();
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.b.i();
    }

    @Override // defpackage.uy50
    public final void k() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) {
        int i3 = this.f;
        uy50 uy50Var = this.b;
        if (i3 == 0) {
            byte[] bArr2 = this.e;
            int i4 = 0;
            if (uy50Var.s(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int iS = uy50Var.s(bArr3, i4, i6);
                        if (iS != -1) {
                            i4 += iS;
                            i6 -= iS;
                        }
                    }
                    while (i5 > 0) {
                        int i7 = i5 - 1;
                        if (bArr3[i7] != 0) {
                            break;
                        }
                        i5 = i7;
                    }
                    if (i5 > 0) {
                        rd50 rd50Var = new rd50(bArr3, i5);
                        u370 u370Var = this.d;
                        long jMax = !u370Var.l ? u370Var.i : Math.max(u370Var.m.p(true), u370Var.i);
                        int iN = rd50Var.n();
                        xs30 xs30Var = u370Var.k;
                        xs30Var.getClass();
                        xs30Var.b(iN, rd50Var);
                        xs30Var.c(jMax, 1, iN, 0, null);
                        u370Var.l = true;
                    }
                }
                i3 = this.c;
                this.f = i3;
            }
            return -1;
        }
        int iS2 = uy50Var.s(bArr, i, Math.min(i3, i2));
        if (iS2 != -1) {
            this.f -= iS2;
        }
        return iS2;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) {
        throw new UnsupportedOperationException();
    }
}
