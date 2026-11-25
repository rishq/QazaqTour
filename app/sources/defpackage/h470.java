package defpackage;

import com.google.android.gms.internal.ads.zzqr;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h470 implements o470 {
    public final int a;
    public final /* synthetic */ j470 b;

    public h470(j470 j470Var, int i) {
        this.b = j470Var;
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005a  */
    @Override // defpackage.o470
    public final int a(long j) {
        boolean z;
        int iH;
        j470 j470Var = this.b;
        int i = this.a;
        if (j470Var.B()) {
            return 0;
        }
        j470Var.x(i);
        n470 n470Var = j470Var.q[i];
        boolean z2 = j470Var.K;
        synchronized (n470Var) {
            int i2 = n470Var.p;
            int i3 = n470Var.i(i2);
            int i4 = n470Var.p;
            int i5 = n470Var.m;
            z = true;
            if ((i4 != i5) && j >= n470Var.k[i3]) {
                if (j <= n470Var.s || !z2) {
                    iH = n470Var.h(j, i3, i5 - i2, true);
                    if (iH == -1) {
                    }
                } else {
                    iH = i5 - i2;
                }
            }
            iH = 0;
        }
        synchronized (n470Var) {
            if (iH >= 0) {
                try {
                    if (n470Var.p + iH > n470Var.m) {
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z = false;
            }
            i150.d(z);
            n470Var.p += iH;
        }
        if (iH != 0) {
            return iH;
        }
        j470Var.y(i);
        return 0;
    }

    @Override // defpackage.o470
    public final int b(f000 f000Var, vj60 vj60Var, int i) {
        int i2;
        int i3;
        boolean z;
        j470 j470Var = this.b;
        int i4 = this.a;
        if (j470Var.B()) {
            return -3;
        }
        j470Var.x(i4);
        n470 n470Var = j470Var.q[i4];
        boolean z2 = j470Var.K;
        n470Var.getClass();
        boolean z3 = (i & 2) != 0;
        v42 v42Var = n470Var.b;
        synchronized (n470Var) {
            try {
                vj60Var.e = false;
                int i5 = n470Var.p;
                i2 = -4;
                i3 = -5;
                if (i5 != n470Var.m) {
                    r670 r670Var = ((m470) n470Var.c.x(n470Var.n + i5)).a;
                    if (z3 || r670Var != n470Var.e) {
                        n470Var.k(r670Var, f000Var);
                    } else {
                        int i6 = n470Var.i(n470Var.p);
                        if (n470Var.z != null) {
                            int i7 = n470Var.j[i6];
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            int i8 = n470Var.j[i6];
                            vj60Var.a = i8;
                            if (n470Var.p == n470Var.m - 1 && (z2 || n470Var.t)) {
                                vj60Var.a = 536870912 | i8;
                            }
                            vj60Var.f = n470Var.k[i6];
                            v42Var.c = n470Var.i[i6];
                            v42Var.d = n470Var.h[i6];
                            v42Var.e = n470Var.l[i6];
                            i3 = -4;
                        } else {
                            vj60Var.e = true;
                            i3 = -3;
                        }
                    }
                } else if (z2 || n470Var.t) {
                    vj60Var.a = 4;
                    vj60Var.f = Long.MIN_VALUE;
                    i3 = -4;
                } else {
                    r670 r670Var2 = n470Var.w;
                    if (r670Var2 == null || (!z3 && r670Var2 == n470Var.e)) {
                        i3 = -3;
                    } else {
                        n470Var.k(r670Var2, f000Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 != -4) {
            i2 = i3;
        } else if (!vj60Var.b(4)) {
            int i9 = i & 1;
            if ((i & 4) == 0) {
                yyd yydVar = n470Var.a;
                v42 v42Var2 = n470Var.b;
                rd50 rd50Var = (rd50) yydVar.b;
                if (i9 != 0) {
                    yyd.g((kl8) yydVar.d, vj60Var, v42Var2, rd50Var);
                } else {
                    yydVar.d = yyd.g((kl8) yydVar.d, vj60Var, v42Var2, rd50Var);
                    n470Var.p++;
                }
            } else if (i9 == 0) {
                n470Var.p++;
            }
        }
        if (i2 == -3) {
            j470Var.y(i4);
        }
        return i2;
    }

    @Override // defpackage.o470
    public final boolean c() {
        j470 j470Var = this.b;
        return !j470Var.B() && j470Var.q[this.a].n(j470Var.K);
    }

    @Override // defpackage.o470
    public final void k() throws IOException {
        IOException iOException;
        int i = this.a;
        j470 j470Var = this.b;
        iq60 iq60Var = j470Var.q[i].z;
        if (iq60Var != null) {
            throw ((zzqr) iq60Var.b);
        }
        int i2 = j470Var.A == 7 ? 6 : 3;
        mq50 mq50Var = j470Var.i;
        IOException iOException2 = (IOException) mq50Var.e;
        if (iOException2 != null) {
            throw iOException2;
        }
        p670 p670Var = (p670) mq50Var.d;
        if (p670Var != null && (iOException = p670Var.d) != null && p670Var.e > i2) {
            throw iOException;
        }
    }
}
