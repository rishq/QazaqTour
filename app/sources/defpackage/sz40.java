package defpackage;

import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sz40 implements q150, pq30, k250, g150, y050, w250 {
    public final vl8 b;
    public final fp40 c;

    public sz40(vl8 vl8Var, fp40 fp40Var) {
        this.b = vl8Var;
        this.c = fp40Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            try {
                if (fp40Var.k != -1) {
                    fp40Var.a.getClass();
                    fp40Var.h = SystemClock.elapsedRealtime();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g150
    public final void L() {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            try {
                if (fp40Var.k != -1 && fp40Var.g == -1) {
                    fp40Var.a.getClass();
                    fp40Var.g = SystemClock.elapsedRealtime();
                    fp40Var.b.a(fp40Var);
                }
                np40 np40Var = fp40Var.b;
                synchronized (np40Var.a) {
                    mp40 mp40Var = np40Var.d;
                    synchronized (mp40Var.f) {
                        mp40Var.j++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w250
    public final void M0(q940 q940Var) {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            np40 np40Var = fp40Var.b;
            synchronized (np40Var.a) {
                np40Var.d.b();
            }
        }
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        vl8 vl8Var = this.b;
        fp40 fp40Var = this.c;
        vl8Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (fp40Var.d) {
            try {
                fp40Var.k = jElapsedRealtime;
                if (jElapsedRealtime != -1) {
                    fp40Var.b.a(fp40Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pq30
    public final void f0() {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            if (fp40Var.k != -1) {
                ep40 ep40Var = new ep40(fp40Var);
                fp40Var.a.getClass();
                ep40Var.a = SystemClock.elapsedRealtime();
                fp40Var.c.add(ep40Var);
                fp40Var.i++;
                np40 np40Var = fp40Var.b;
                synchronized (np40Var.a) {
                    mp40 mp40Var = np40Var.d;
                    synchronized (mp40Var.f) {
                        mp40Var.i++;
                    }
                }
                fp40Var.b.a(fp40Var);
            }
        }
    }

    @Override // defpackage.y050
    public final void i() {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            try {
                if (fp40Var.k != -1 && !fp40Var.c.isEmpty()) {
                    ep40 ep40Var = (ep40) fp40Var.c.getLast();
                    if (ep40Var.b == -1) {
                        ep40Var.c.a.getClass();
                        ep40Var.b = SystemClock.elapsedRealtime();
                        fp40Var.b.a(fp40Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w250
    public final void z0(q940 q940Var) {
        fp40 fp40Var = this.c;
        synchronized (fp40Var.d) {
            np40 np40Var = fp40Var.b;
            synchronized (np40Var.a) {
                np40Var.d.b();
            }
        }
    }

    @Override // defpackage.y050
    public final void c() {
    }

    @Override // defpackage.y050
    public final void d() {
    }

    @Override // defpackage.w250
    public final void h() {
    }

    @Override // defpackage.y050
    public final void n() {
    }

    @Override // defpackage.y050
    public final void p() {
    }

    @Override // defpackage.w250
    public final void C0(boolean z) {
    }

    @Override // defpackage.w250
    public final void J0(boolean z) {
    }

    @Override // defpackage.w250
    public final void e0(q940 q940Var) {
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
    }
}
