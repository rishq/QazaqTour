package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f63 implements viq {
    public final byte c;
    public x1t e;
    public int f;
    public tiq g;
    public h3y h;
    public byte i;
    public rgu j;
    public a[] k;
    public long l;
    public long m;
    public boolean o;
    public boolean p;
    public ark r;
    public ds8 t;
    public final Object b = new Object();
    public final anc d = new anc((byte) 4);
    public long n = Long.MIN_VALUE;
    public avy q = avy.a;
    public long s = -9223372036854775807L;

    /* JADX WARN: Multi-variable type inference failed */
    public f63(int i) {
        this.c = i;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean n(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public final void A(a[] aVarArr, rgu rguVar, long j, long j2, ark arkVar) {
        ln1.F(!this.o);
        this.j = rguVar;
        this.r = arkVar;
        G();
        if (this.n == Long.MIN_VALUE) {
            this.n = j;
        }
        this.k = aVarArr;
        this.l = j2;
        w(aVarArr, j, j2, arkVar);
    }

    public final void B(long j, boolean z, boolean z2) {
        this.o = false;
        this.m = j;
        this.n = j;
        if (!z2) {
            rgu rguVar = this.j;
            rguVar.getClass();
            z2 = rguVar.e(j - this.l) != 0;
        }
        r(j, z, z2);
    }

    public int D(a aVar) {
        return "application/x-camera-motion".equals(aVar.p) ? b(4, 0, 0, 0) : b(0, 0, 0, 0);
    }

    public int E() {
        return 0;
    }

    public boolean F(long j) {
        return false;
    }

    public final void G() {
        ark arkVar;
        if (this.q.p() || (arkVar = this.r) == null) {
            this.s = -9223372036854775807L;
            return;
        }
        int iB = this.q.b(arkVar.a);
        if (iB == -1) {
            this.s = -9223372036854775807L;
            return;
        }
        this.s = this.q.f(iB, new suy(), false).d;
        int i = arkVar.b;
        if (i != -1) {
            this.s = so.c.a(i).e[arkVar.c];
            return;
        }
        int i2 = arkVar.e;
        if (i2 != -1) {
            so.c.a(i2).getClass();
            this.s = 0L;
        }
    }

    public final ExoPlaybackException e(Exception exc, a aVar, boolean z, int i) {
        int iD;
        if (aVar == null || this.p) {
            iD = 4;
        } else {
            this.p = true;
            try {
                iD = D(aVar) & 7;
                this.p = false;
            } catch (ExoPlaybackException unused) {
                this.p = false;
                iD = 4;
            } catch (Throwable th) {
                this.p = false;
                throw th;
            }
        }
        return new ExoPlaybackException(1, exc, i, k(), this.f, aVar, aVar == null ? 4 : iD, this.r, z);
    }

    public long i(long j, long j2) {
        if (this.i == 1) {
            return (o() || m()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public epk j() {
        return null;
    }

    public String k() {
        return "CameraMotionRenderer";
    }

    public final boolean l() {
        return this.n == Long.MIN_VALUE;
    }

    public boolean m() {
        return l();
    }

    public boolean o() {
        return true;
    }

    public abstract void p();

    public abstract void r(long j, boolean z, boolean z2);

    public final int y(anc ancVar, ai8 ai8Var, int i) {
        boolean z = (i & 1) != 0;
        rgu rguVar = this.j;
        rguVar.getClass();
        int iC = rguVar.c(ancVar, ai8Var, i);
        if (iC == -4) {
            if (ai8Var.e(4)) {
                if (!z) {
                    this.n = Long.MIN_VALUE;
                }
                return this.o ? -4 : -3;
            }
            long j = ai8Var.h + this.l;
            ai8Var.h = j;
            if (!z) {
                this.n = Math.max(this.n, j);
                return iC;
            }
        } else if (iC == -5) {
            a aVar = (a) ancVar.d;
            aVar.getClass();
            long j2 = aVar.u;
            if (j2 != Long.MAX_VALUE) {
                nud nudVarA = aVar.a();
                nudVarA.t = j2 + this.l;
                ancVar.d = new a(nudVarA);
            }
        }
        return iC;
    }

    public abstract void z(long j, long j2);

    public void g() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void x() {
    }

    public void C(float f, float f2) {
    }

    @Override // defpackage.viq
    public void a(int i, Object obj) {
    }

    public void q(boolean z, boolean z2) {
    }

    public void w(a[] aVarArr, long j, long j2, ark arkVar) {
    }
}
