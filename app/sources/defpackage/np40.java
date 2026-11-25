package defpackage;

import android.content.SharedPreferences;
import java.math.BigInteger;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class np40 implements b640 {
    public final mp60 b;
    public final g620 c;
    public final mp40 d;
    public final Object a = new Object();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public boolean g = false;

    public np40(String str, mp60 mp60Var) {
        this.d = new mp40(str, mp60Var);
        this.b = mp60Var;
        g620 g620Var = new g620((byte) 14, false);
        g620Var.c = BigInteger.ONE;
        g620Var.d = "0";
        this.c = g620Var;
    }

    public final void a(fp40 fp40Var) {
        synchronized (this.a) {
            this.e.add(fp40Var);
        }
    }

    @Override // defpackage.b640
    public final void x(boolean z) {
        long j;
        int i;
        g470.A.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        mp60 mp60Var = this.b;
        if (z) {
            mp60Var.l();
            synchronized (mp60Var.a) {
                j = mp60Var.o;
            }
            long j2 = jCurrentTimeMillis - j;
            long jLongValue = ((Long) qb40.d.c.a(xa40.U0)).longValue();
            mp40 mp40Var = this.d;
            if (j2 > jLongValue) {
                mp40Var.d = -1;
            } else {
                mp60 mp60Var2 = this.b;
                mp60Var2.l();
                synchronized (mp60Var2.a) {
                    i = mp60Var2.q;
                }
                mp40Var.d = i;
            }
            this.g = true;
            return;
        }
        mp60Var.l();
        synchronized (mp60Var.a) {
            try {
                if (mp60Var.o != jCurrentTimeMillis) {
                    mp60Var.o = jCurrentTimeMillis;
                    SharedPreferences.Editor editor = mp60Var.g;
                    if (editor != null) {
                        editor.putLong("app_last_background_time_ms", jCurrentTimeMillis);
                        mp60Var.g.apply();
                    }
                    mp60Var.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        mp60 mp60Var3 = this.b;
        int i2 = this.d.d;
        mp60Var3.l();
        synchronized (mp60Var3.a) {
            try {
                if (mp60Var3.q == i2) {
                    return;
                }
                mp60Var3.q = i2;
                SharedPreferences.Editor editor2 = mp60Var3.g;
                if (editor2 != null) {
                    editor2.putInt("request_in_session_count", i2);
                    mp60Var3.g.apply();
                }
                mp60Var3.m();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
