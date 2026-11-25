package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kl8 implements n2o, ubl, m1y, zw30 {
    public long b;
    public long c;
    public Object d;
    public Object e;

    public kl8(long j) {
        i150.f(((d670) this.d) == null);
        this.b = j;
        this.c = j + 65536;
    }

    @Override // defpackage.ubl
    public void a() {
        ofv ofvVar = ((ugv) ((tgv) this.e)).h;
        if (ofvVar != null) {
            ofvVar.invoke();
        }
    }

    @Override // defpackage.ubl
    public boolean b(long j, mfv mfvVar, int i) {
        guh guhVar = (guh) ((tfv) this.d).invoke();
        if (guhVar == null) {
            return false;
        }
        tgv tgvVar = (tgv) this.e;
        long j2 = this.c;
        if (!guhVar.h()) {
            return false;
        }
        ugv ugvVar = (ugv) tgvVar;
        zf zfVar = ugvVar.f;
        if (zfVar != null) {
            zfVar.invoke(Boolean.FALSE, guhVar, new z1o(j), mfvVar);
        }
        this.b = j;
        return vgv.a(ugvVar, j2);
    }

    @Override // defpackage.zw30
    public rs30 c() {
        i150.f(this.b != -1);
        return new gs30((u5d) this.d, this.b, (byte) 0);
    }

    @Override // defpackage.n2o
    public long d(d7c d7cVar) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.c = -1L;
        return j2;
    }

    @Override // defpackage.zw30
    public long e(ds30 ds30Var) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        this.c = -1L;
        return -(j + 2);
    }

    @Override // defpackage.ubl
    public boolean f(long j, mfv mfvVar) {
        guh guhVar = (guh) ((tfv) this.d).invoke();
        if (guhVar == null) {
            return true;
        }
        tgv tgvVar = (tgv) this.e;
        long j2 = this.c;
        if (!guhVar.h() || !vgv.a(tgvVar, j2)) {
            return false;
        }
        if (!((ugv) tgvVar).c(guhVar, j, this.b, mfvVar, false)) {
            return true;
        }
        this.b = j;
        return true;
    }

    @Override // defpackage.ubl
    public boolean g(long j) {
        guh guhVar = (guh) ((tfv) this.d).invoke();
        if (guhVar == null) {
            return true;
        }
        tgv tgvVar = (tgv) this.e;
        long j2 = this.c;
        if (!guhVar.h() || !vgv.a(tgvVar, j2)) {
            return false;
        }
        if (!((ugv) tgvVar).c(guhVar, j, this.b, e3o.o, false)) {
            return true;
        }
        this.b = j;
        return true;
    }

    @Override // defpackage.n2o
    public vav h() {
        ln1.F(this.b != -1);
        return new yw2((u5d) this.d, this.b, (byte) 1);
    }

    @Override // defpackage.ubl
    public boolean i(long j) {
        guh guhVar = (guh) ((tfv) this.d).invoke();
        if (guhVar == null) {
            return false;
        }
        tgv tgvVar = (tgv) this.e;
        long j2 = this.c;
        if (!guhVar.h()) {
            return false;
        }
        ugv ugvVar = (ugv) tgvVar;
        if (ugvVar.c(guhVar, j, this.b, e3o.o, false)) {
            this.b = j;
        }
        return vgv.a(ugvVar, j2);
    }

    @Override // defpackage.m1y
    public boolean isExhausted() {
        ((duy) ((g4y) this.d)).getClass();
        return ((Boolean) ((h0x) this.e).invoke()).booleanValue() || SystemClock.elapsedRealtime() - this.b >= wu9.f(this.c);
    }

    @Override // defpackage.zw30
    public void j(long j) {
        long[] jArr = (long[]) ((g620) this.e).c;
        this.c = jArr[vi50.k(jArr, j, true)];
    }

    @Override // defpackage.n2o
    public void k(long j) {
        long[] jArr = (long[]) ((p9b) this.e).c;
        this.c = jArr[va20.f(jArr, j, true)];
    }

    public void l(Exception exc) throws Exception {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        if (this.b == -9223372036854775807L) {
            ((ie2) ((ll8) this.e).r).getClass();
            synchronized (ge2.p) {
                z = ge2.r > 0;
            }
            if (!z) {
                this.b = 200 + jElapsedRealtime;
            }
        }
        long j = this.b;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.d;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.d;
        this.d = null;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        throw exc3;
    }

    public boolean m(long j, boolean z, boolean z2) {
        gw60 gw60Var = (gw60) this.d;
        vv60 vv60Var = (vv60) this.e;
        vv60Var.S1();
        vv60Var.Y1();
        ln60 ln60Var = (ln60) vv60Var.c;
        if (ln60Var.f()) {
            kk60 kk60Var = vv60Var.K1().s;
            ln60Var.o.getClass();
            kk60Var.b(System.currentTimeMillis());
        }
        long j2 = j - this.b;
        if (!z && j2 < 1000) {
            vv60Var.j().p.a(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.c;
            this.c = j;
        }
        vv60Var.j().p.a(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        qy60.x2(vv60Var.W1().c2(!ln60Var.h.g2()), bundle, true);
        if (!z2) {
            vv60Var.V1().x2("auto", "_e", bundle);
        }
        this.b = j;
        gw60Var.a();
        gw60Var.b(((Long) se40.c0.a(null)).longValue());
        return true;
    }

    public kl8(long j, int i) {
        ln1.F(((g30) this.d) == null);
        this.b = j;
        this.c = j + ((long) i);
    }

    public kl8(ll8 ll8Var) {
        this.e = ll8Var;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
    }
}
