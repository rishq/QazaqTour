package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class old {
    public final xp30 a;
    public final bow b;
    public final cr4 c;
    public final rxu d;
    public final long e;
    public final long f;
    public final n13 g;
    public final lld h = new lld(this, 2);
    public final lld i = new lld(this, 3);
    public final lld j = new lld(this, 4);
    public final pvv k;
    public boolean l;
    public boolean m;
    public long n;
    public long o;
    public boolean p;
    public long q;

    public old(xp30 xp30Var, bow bowVar, cr4 cr4Var, rxu rxuVar, long j, long j2, n13 n13Var) {
        this.a = xp30Var;
        this.b = bowVar;
        this.c = cr4Var;
        this.d = rxuVar;
        this.e = j;
        this.f = j2;
        this.g = n13Var;
        this.k = new pvv(xp30Var, new mld(this), new nld(this, (byte) 0));
    }

    public final void a(pld pldVar, long j) {
        int i;
        if (this.l || this.m) {
            this.l = false;
            this.m = false;
            pvv pvvVar = this.k;
            pvvVar.b = false;
            pvvVar.a = 0L;
            ((xp30) pvvVar.c).y().removeCallbacks((vke) pvvVar.f);
            long j2 = (j - this.n) / 1000000;
            long j3 = this.o;
            String strEncodeToString = null;
            n13 n13Var = this.g;
            if (n13Var != null && (i = n13Var.b) != 0) {
                strEncodeToString = Base64.encodeToString(n13Var.a, 0, i, 3);
            }
            String str = strEncodeToString;
            pldVar.getClass();
            bow bowVar = this.b;
            int i2 = bowVar.e;
            if (i2 == 0) {
                return;
            }
            bowVar.a.invoke(new cow(pldVar, j3, j2, i2, bowVar.f, bowVar.b, bowVar.c, bowVar.d, str));
        }
    }

    public final void b(long j, long j2, long j3) {
        boolean z = this.l;
        pvv pvvVar = this.k;
        if (z) {
            c(j, j2, j3);
            pvvVar.b(j / 1000000);
        } else if (this.m) {
            if (j - this.q < TimeUnit.MILLISECONDS.toNanos(this.e)) {
                this.m = false;
                this.l = true;
                c(j, j2, j3);
                pvvVar.b(j / 1000000);
            } else if (this.m) {
                a(pld.SETTLED, this.q);
            }
        }
        rxu rxuVar = this.d;
        if (rxuVar.h != pxu.SETTLING) {
            return;
        }
        long j4 = j / 1000000;
        if (rxuVar.m == 0) {
            rxuVar.m = j4;
        }
        rxuVar.g.b(j4);
    }

    public final void c(long j, long j2, long j3) {
        long j4 = this.n;
        if (j2 < j4) {
            this.o -= (j4 - j2) / 1000000;
            this.n = j2;
        }
        bow bowVar = this.b;
        bowVar.e++;
        bowVar.f = (j3 / 1.6666666666666666E7d) + bowVar.f;
        n13 n13Var = this.g;
        if (n13Var == null) {
            return;
        }
        long j5 = (j - j2) / 1000000;
        if (j5 < 0) {
            j5 = 0;
        }
        int i = n13Var.b;
        while (true) {
            byte[] bArr = n13Var.a;
            if (i >= bArr.length) {
                return;
            }
            byte b = (byte) (127 & j5);
            j5 >>>= 7;
            if (j5 == 0) {
                bArr[i] = b;
                n13Var.b = i + 1;
                return;
            } else {
                bArr[i] = (byte) (b | 128);
                i++;
            }
        }
    }

    public final void d() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.n = TimeUnit.MILLISECONDS.toNanos(jUptimeMillis);
        this.o = this.c.d();
        this.m = false;
        this.p = true;
        this.l = true;
        bow bowVar = this.b;
        bowVar.e = 0;
        bowVar.f = 0.0d;
        n13 n13Var = this.g;
        if (n13Var != null) {
            n13Var.b = 0;
        }
        this.k.b(jUptimeMillis);
    }
}
