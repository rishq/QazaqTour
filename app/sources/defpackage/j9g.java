package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j9g implements d98 {
    public final d98 b;
    public final int c;
    public final qir d;
    public final byte[] e;
    public int f;

    public j9g(d98 d98Var, int i, qir qirVar) {
        ln1.w(i > 0);
        this.b = d98Var;
        this.c = i;
        this.d = qirVar;
        this.e = new byte[1];
        this.f = i;
    }

    @Override // defpackage.d98
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.b.getUri();
    }

    @Override // defpackage.d98
    public final Map h() {
        return this.b.h();
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.b.n(nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.f;
        d98 d98Var = this.b;
        if (i3 == 0) {
            byte[] bArr2 = this.e;
            int i4 = 0;
            if (d98Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int i7 = d98Var.read(bArr3, i4, i6);
                        if (i7 != -1) {
                            i4 += i7;
                            i6 -= i7;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        lop lopVar = new lop(bArr3, i5);
                        qir qirVar = this.d;
                        long jMax = !qirVar.m ? qirVar.j : Math.max(qirVar.n.x(true), qirVar.j);
                        int iA = lopVar.a();
                        jbz jbzVar = qirVar.l;
                        jbzVar.getClass();
                        jbzVar.g(iA, lopVar);
                        jbzVar.a(jMax, 1, iA, 0, null);
                        qirVar.m = true;
                    }
                }
                i3 = this.c;
                this.f = i3;
            }
            return -1;
        }
        int i8 = d98Var.read(bArr, i, Math.min(i3, i2));
        if (i8 != -1) {
            this.f -= i8;
        }
        return i8;
    }
}
