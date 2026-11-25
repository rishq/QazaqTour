package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oh20 {
    public final wpk a;
    public final uh20 b;
    public final short c;
    public boolean d;
    public long g;
    public boolean i;
    public boolean l;
    public boolean m;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public float j = 1.0f;
    public h3y k = h3y.a;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public oh20(Context context, wpk wpkVar, long j) {
        this.a = wpkVar;
        this.c = (int) j;
        this.b = new uh20(context);
    }

    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5, long j6, vj3 vj3Var) {
        long j7;
        boolean z3;
        long j8;
        long j9;
        long j10;
        long j11;
        float f;
        float f2;
        vj3Var.b = -9223372036854775807L;
        vj3Var.c = -9223372036854775807L;
        boolean z4 = this.d;
        if (z4 && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        long jQ = (long) ((j - j2) / ((double) this.j));
        if (z4) {
            this.k.getClass();
            jQ -= va20.Q(SystemClock.elapsedRealtime()) - j3;
        }
        vj3Var.b = jQ;
        if (!z || z2) {
            if (this.l) {
                if (this.h == -9223372036854775807L || this.i) {
                    int i = this.e;
                    if (i != 0) {
                        if (i == 1) {
                            j7 = -9223372036854775807L;
                        } else if (i == 2) {
                            j7 = -9223372036854775807L;
                            if (j2 < j4) {
                                z3 = false;
                            }
                        } else {
                            if (i != 3) {
                                ea20.q();
                                return 0;
                            }
                            this.k.getClass();
                            j7 = -9223372036854775807L;
                            long jQ2 = va20.Q(SystemClock.elapsedRealtime()) - this.g;
                            if (this.d) {
                                long j12 = this.f;
                                if (j12 == -9223372036854775807L || j12 == j2 || jQ >= -30000 || jQ2 <= 100000) {
                                }
                            }
                            z3 = false;
                        }
                        z3 = true;
                    } else {
                        j7 = -9223372036854775807L;
                        z3 = this.d;
                    }
                } else {
                    z3 = false;
                    j7 = -9223372036854775807L;
                }
                if (z3) {
                    return 0;
                }
                if (!this.d || j2 == this.f) {
                    return 5;
                }
                this.k.getClass();
                long jNanoTime = System.nanoTime();
                uh20 uh20Var = this.b;
                long j13 = (vj3Var.b * 1000) + jNanoTime;
                long j14 = uh20Var.n;
                if (j != j14) {
                    uh20Var.o = uh20Var.l;
                    uh20Var.p = uh20Var.m;
                    uh20Var.q = j14;
                    uh20Var.j = uh20Var.k;
                }
                long j15 = uh20Var.o;
                if (j15 != -1) {
                    if (j5 != j7) {
                        f = (j6 - j15) * j5;
                        f2 = uh20Var.h;
                    } else {
                        f = (j - uh20Var.q) * 1000;
                        f2 = uh20Var.h;
                    }
                    long j16 = uh20Var.p + ((long) (f / f2));
                    if (Math.abs(j13 - j16) <= 20000000) {
                        j13 = j16;
                    } else {
                        uh20Var.b();
                    }
                }
                uh20Var.l = j6;
                uh20Var.m = j13;
                uh20Var.n = j;
                qh20 qh20Var = uh20Var.c;
                if (qh20Var != null) {
                    long j17 = qh20Var.d;
                    long j18 = uh20Var.c.e;
                    if (j17 != j7 && j18 != j7) {
                        long j19 = (((j13 - j17) / j18) * j18) + j17;
                        if (j13 <= j19) {
                            j8 = j19 - j18;
                        } else {
                            j19 += j18;
                            j8 = j19;
                        }
                        long j20 = j19 - j13;
                        long j21 = j13 - j8;
                        long jAbs = Math.abs(j20 - j21);
                        if (jAbs < j18 / 2) {
                            j10 = j18;
                            long j22 = j10 / 4;
                            j9 = j8;
                            if (jAbs < j22) {
                                j11 = uh20Var.j;
                                if (j11 != 0) {
                                    uh20Var.k = j11;
                                } else {
                                    if (j20 < j21) {
                                        j22 = -j22;
                                    }
                                    uh20Var.k = j22;
                                    j11 = j22;
                                }
                            } else {
                                j11 = 0;
                                uh20Var.k = 0L;
                            }
                        } else {
                            j9 = j8;
                            j10 = j18;
                            j11 = uh20Var.j;
                            uh20Var.k = j11;
                        }
                        if (j20 + j11 >= j21) {
                            j19 = j9;
                        }
                        j13 = j19 - ((j10 * 80) / 100);
                    }
                }
                vj3Var.c = j13;
                long j23 = (j13 - jNanoTime) / 1000;
                vj3Var.b = j23;
                boolean z5 = (this.h == j7 || this.i) ? false : true;
                if (this.a.R0(j23, j2, z2, z5)) {
                    return 4;
                }
                long j24 = vj3Var.b;
                if (j24 >= -30000 || z2) {
                    return j24 > 50000 ? 5 : 1;
                }
                return z5 ? 3 : 2;
            }
            if (this.a.R0(jQ, j2, z2, true)) {
                return 4;
            }
            if (!this.d || vj3Var.b >= 30000) {
                this.m = true;
                return 5;
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (this.m && !this.l))) {
            this.h = -9223372036854775807L;
            return true;
        }
        if (this.h == -9223372036854775807L) {
            return false;
        }
        this.k.getClass();
        if (SystemClock.elapsedRealtime() < this.h) {
            return true;
        }
        this.h = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.i = z;
        long j = this.c;
        if (j > 0) {
            this.k.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.h = jElapsedRealtime;
    }

    public final void d() {
        this.d = true;
        this.k.getClass();
        this.g = va20.Q(SystemClock.elapsedRealtime());
        uh20 uh20Var = this.b;
        uh20Var.d = true;
        uh20Var.b();
        if (!uh20Var.b) {
            DisplayManager displayManager = (DisplayManager) uh20Var.a.getSystemService("display");
            qh20 th20Var = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    th20Var = Build.VERSION.SDK_INT >= 33 ? new th20(choreographer, displayManager) : new rh20(choreographer, displayManager);
                } catch (RuntimeException e) {
                    sm30.J("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            uh20Var.c = th20Var;
            uh20Var.b = true;
        }
        qh20 qh20Var = uh20Var.c;
        if (qh20Var != null) {
            qh20Var.a();
        }
        uh20Var.c(false);
    }

    public final void e(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                ea20.q();
                return;
            }
            this.e = Math.min(this.e, 2);
        }
        this.b.b();
    }

    public final void f(Surface surface) {
        this.l = surface != null;
        this.m = false;
        uh20 uh20Var = this.b;
        if (uh20Var.e != surface) {
            uh20Var.a();
            uh20Var.e = surface;
            uh20Var.c(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void g(float f) {
        ln1.w(f > 0.0f);
        if (f == this.j) {
            return;
        }
        this.j = f;
        uh20 uh20Var = this.b;
        uh20Var.h = f;
        uh20Var.c(false);
    }
}
