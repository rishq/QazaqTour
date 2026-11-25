package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rs40 implements uy50 {
    public final pv50 b;
    public final long c;
    public final uy50 d;
    public long e;
    public Uri f;

    public rs40(pv50 pv50Var, int i, uy50 uy50Var) {
        this.b = pv50Var;
        this.c = i;
        this.d = uy50Var;
    }

    @Override // defpackage.uy50
    public final Map c() {
        return l260.h;
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.f;
    }

    @Override // defpackage.uy50
    public final void k() {
        this.b.k();
        this.d.k();
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.e;
        long j2 = this.c;
        if (j < j2) {
            int iS = this.b.s(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.e + ((long) iS);
            this.e = j3;
            i3 = iS;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < j2) {
            return i3;
        }
        int iS2 = this.d.s(bArr, i + i3, i2 - i3);
        int i4 = i3 + iS2;
        this.e += (long) iS2;
        return i4;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) {
        s160 s160Var2;
        Uri uri = s160Var.a;
        long j = s160Var.d;
        long j2 = s160Var.c;
        this.f = uri;
        long j3 = this.c;
        s160 s160Var3 = null;
        if (j2 >= j3) {
            s160Var2 = null;
        } else {
            long jMin = j3 - j2;
            if (j != -1) {
                jMin = Math.min(j, jMin);
            }
            s160Var2 = new s160(s160Var.a, j2, jMin);
        }
        if (j == -1 || j2 + j > j3) {
            s160Var3 = new s160(s160Var.a, Math.max(j3, j2), j != -1 ? Math.min(j, (j2 + j) - j3) : -1L);
        }
        long jT = s160Var2 != null ? this.b.t(s160Var2) : 0L;
        long jT2 = s160Var3 != null ? this.d.t(s160Var3) : 0L;
        this.e = j2;
        if (jT == -1 || jT2 == -1) {
            return -1L;
        }
        return jT + jT2;
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
    }
}
