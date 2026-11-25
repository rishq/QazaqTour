package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rxu {
    public final xp30 a;
    public final cr4 b;
    public final f820 c;
    public final long d;
    public final long e;
    public final long f;
    public final pvv g;
    public long j;
    public long k;
    public long m;
    public long n;
    public long o;
    public pxu h = pxu.IDLE;
    public String i = "";
    public final vke l = new vke(this, 24);

    public rxu(xp30 xp30Var, cr4 cr4Var, f820 f820Var, long j, long j2, long j3) {
        this.a = xp30Var;
        this.b = cr4Var;
        this.c = f820Var;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = new pvv(xp30Var, new ovv() { // from class: oxu
            @Override // defpackage.ovv
            public final long a() {
                return this.b.d;
            }
        }, new nld(this, (byte) 1));
    }

    public final void a(long j, mxu mxuVar) {
        long j2 = this.k;
        long j3 = this.o;
        long j4 = this.j;
        long j5 = j3 - j4;
        long j6 = this.n;
        long j7 = j6 - j3;
        long j8 = this.m;
        nxu nxuVar = new nxu(j2, j5, j7, j8 != 0 ? j8 - j6 : 0L, j - j4, this.i, mxuVar, this.d, this.e, this.f);
        b();
        this.c.invoke(nxuVar);
    }

    public final void b() {
        this.h = pxu.IDLE;
        pvv pvvVar = this.g;
        pvvVar.b = false;
        pvvVar.a = 0L;
        xp30 xp30Var = (xp30) pvvVar.c;
        xp30Var.y().removeCallbacks((vke) pvvVar.f);
        vke vkeVar = this.l;
        vkeVar.getClass();
        this.a.y().removeCallbacks(vkeVar);
    }

    public final void c(long j) {
        this.h = pxu.CONFIRMED;
        this.i = "";
        this.j = j;
        this.o = j;
        this.k = this.b.d() - (SystemClock.uptimeMillis() - this.j);
        long jF = ixr.f((this.j + this.e) - SystemClock.uptimeMillis(), 0L, this.e);
        vke vkeVar = this.l;
        vkeVar.getClass();
        xp30 xp30Var = this.a;
        xp30Var.y().removeCallbacks(vkeVar);
        xp30Var.y().postDelayed(vkeVar, jF);
    }
}
