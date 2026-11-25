package defpackage;

import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mp40 {
    public final String g;
    public final mp60 h;
    public long a = -1;
    public long b = -1;
    public int c = -1;
    public int d = -1;
    public long e = 0;
    public final Object f = new Object();
    public int i = 0;
    public int j = 0;
    public int k = 0;

    public mp40(String str, mp60 mp60Var) {
        this.g = str;
        this.h = mp60Var;
    }

    public final void a(zzm zzmVar, long j) {
        long j2;
        long j3;
        int i;
        synchronized (this.f) {
            try {
                mp60 mp60Var = this.h;
                mp60Var.l();
                synchronized (mp60Var.a) {
                    j2 = mp60Var.o;
                }
                g470.A.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.b == -1) {
                    if (jCurrentTimeMillis - j2 > ((Long) qb40.d.c.a(xa40.U0)).longValue()) {
                        this.d = -1;
                    } else {
                        mp60 mp60Var2 = this.h;
                        mp60Var2.l();
                        synchronized (mp60Var2.a) {
                            i = mp60Var2.q;
                        }
                        this.d = i;
                    }
                    this.b = j;
                    this.a = j;
                } else {
                    this.a = j;
                }
                if (((Boolean) qb40.d.c.a(xa40.A3)).booleanValue() || zzmVar.d.getInt("gw", 2) != 1) {
                    this.c++;
                    int i2 = this.d + 1;
                    this.d = i2;
                    if (i2 == 0) {
                        this.e = 0L;
                        this.h.t(jCurrentTimeMillis);
                    } else {
                        mp60 mp60Var3 = this.h;
                        mp60Var3.l();
                        synchronized (mp60Var3.a) {
                            j3 = mp60Var3.p;
                        }
                        this.e = jCurrentTimeMillis - j3;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        if (((Boolean) jc40.a.e()).booleanValue()) {
            synchronized (this.f) {
                this.c--;
                this.d--;
            }
        }
    }
}
