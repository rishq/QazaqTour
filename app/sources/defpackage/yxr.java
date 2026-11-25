package defpackage;

import com.google.firebase.perf.util.Timer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yxr {
    public static final int i;
    public t01 b;
    public final t01 e;
    public final t01 f;
    public final long g;
    public final long h;
    public long c = 500;
    public double d = 500.0d;
    public Timer a = new Timer();

    static {
        b71.d();
        i = 1000000;
    }

    public yxr(t01 t01Var, jy9 jy9Var, ws5 ws5Var, String str) {
        st5 st5Var;
        long jLongValue;
        rt5 rt5Var;
        long jLongValue2;
        du5 du5Var;
        eu5 eu5Var;
        this.b = t01Var;
        long jK = str == "Trace" ? ws5Var.k() : ws5Var.k();
        if (str == "Trace") {
            synchronized (eu5.class) {
                eu5Var = eu5.g;
                if (eu5Var == null) {
                    eu5Var = new eu5();
                    eu5.g = eu5Var;
                }
            }
            yao yaoVar = ws5Var.a.getLong("fpr_rl_trace_event_count_fg");
            if (yaoVar.b() && ws5.l(((Long) yaoVar.a()).longValue())) {
                ws5Var.c.e(((Long) yaoVar.a()).longValue(), "com.google.firebase.perf.TraceEventCountForeground");
                jLongValue = ((Long) yaoVar.a()).longValue();
            } else {
                yao yaoVarC = ws5Var.c(eu5Var);
                jLongValue = (yaoVarC.b() && ws5.l(((Long) yaoVarC.a()).longValue())) ? ((Long) yaoVarC.a()).longValue() : 300L;
            }
        } else {
            synchronized (st5.class) {
                st5Var = st5.g;
                if (st5Var == null) {
                    st5Var = new st5();
                    st5.g = st5Var;
                }
            }
            yao yaoVar2 = ws5Var.a.getLong("fpr_rl_network_event_count_fg");
            if (yaoVar2.b() && ws5.l(((Long) yaoVar2.a()).longValue())) {
                ws5Var.c.e(((Long) yaoVar2.a()).longValue(), "com.google.firebase.perf.NetworkEventCountForeground");
                jLongValue = ((Long) yaoVar2.a()).longValue();
            } else {
                yao yaoVarC2 = ws5Var.c(st5Var);
                jLongValue = (yaoVarC2.b() && ws5.l(((Long) yaoVarC2.a()).longValue())) ? ((Long) yaoVarC2.a()).longValue() : 700L;
            }
        }
        long j = jLongValue;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.e = new t01(j, jK, timeUnit);
        this.g = j;
        long jK2 = str == "Trace" ? ws5Var.k() : ws5Var.k();
        if (str == "Trace") {
            synchronized (du5.class) {
                du5Var = du5.g;
                if (du5Var == null) {
                    du5Var = new du5();
                    du5.g = du5Var;
                }
            }
            yao yaoVar3 = ws5Var.a.getLong("fpr_rl_trace_event_count_bg");
            if (yaoVar3.b() && ws5.l(((Long) yaoVar3.a()).longValue())) {
                ws5Var.c.e(((Long) yaoVar3.a()).longValue(), "com.google.firebase.perf.TraceEventCountBackground");
                jLongValue2 = ((Long) yaoVar3.a()).longValue();
            } else {
                yao yaoVarC3 = ws5Var.c(du5Var);
                jLongValue2 = (yaoVarC3.b() && ws5.l(((Long) yaoVarC3.a()).longValue())) ? ((Long) yaoVarC3.a()).longValue() : 30L;
            }
        } else {
            synchronized (rt5.class) {
                rt5Var = rt5.g;
                if (rt5Var == null) {
                    rt5Var = new rt5();
                    rt5.g = rt5Var;
                }
            }
            yao yaoVar4 = ws5Var.a.getLong("fpr_rl_network_event_count_bg");
            if (yaoVar4.b() && ws5.l(((Long) yaoVar4.a()).longValue())) {
                ws5Var.c.e(((Long) yaoVar4.a()).longValue(), "com.google.firebase.perf.NetworkEventCountBackground");
                jLongValue2 = ((Long) yaoVar4.a()).longValue();
            } else {
                yao yaoVarC4 = ws5Var.c(rt5Var);
                jLongValue2 = (yaoVarC4.b() && ws5.l(((Long) yaoVarC4.a()).longValue())) ? ((Long) yaoVarC4.a()).longValue() : 70L;
            }
        }
        long j2 = jLongValue2;
        this.f = new t01(j2, jK2, timeUnit);
        this.h = j2;
    }

    public final synchronized void a(boolean z) {
        try {
            this.b = z ? this.e : this.f;
            this.c = z ? this.g : this.h;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0001, B:9:0x002c, B:14:0x0051, B:16:0x005d, B:19:0x006e, B:21:0x0076, B:10:0x0034, B:11:0x003c, B:12:0x003f, B:13:0x0048), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0001, B:9:0x002c, B:14:0x0051, B:16:0x005d, B:19:0x006e, B:21:0x0076, B:10:0x0034, B:11:0x003c, B:12:0x003f, B:13:0x0048), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[DONT_GENERATE] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x007b, please report this as an issue */
    public final synchronized boolean b() {
        double d;
        double d2;
        double seconds;
        double d3;
        double d4;
        try {
            Timer timer = new Timer();
            Timer timer2 = this.a;
            timer2.getClass();
            double d5 = timer.c - timer2.c;
            t01 t01Var = this.b;
            long j = t01Var.a;
            long j2 = t01Var.b;
            int[] iArr = xxr.a;
            TimeUnit timeUnit = (TimeUnit) t01Var.c;
            int i2 = iArr[timeUnit.ordinal()];
            if (i2 == 1) {
                d = j / j2;
                d2 = 1.0E9d;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        seconds = j / timeUnit.toSeconds(j2);
                    } else {
                        d = j / j2;
                        d2 = 1000.0d;
                    }
                    d3 = (d5 * seconds) / ((double) i);
                    if (d3 > 0.0d) {
                        this.d = Math.min(this.d + d3, this.c);
                        this.a = timer;
                    }
                    d4 = this.d;
                    if (d4 >= 1.0d) {
                        return false;
                    }
                    this.d = d4 - 1.0d;
                    return true;
                }
                d = j / j2;
                d2 = 1000000.0d;
            }
            seconds = d * d2;
            d3 = (d5 * seconds) / ((double) i);
            if (d3 > 0.0d) {
                this.d = Math.min(this.d + d3, this.c);
                this.a = timer;
            }
            d4 = this.d;
            if (d4 >= 1.0d) {
                return false;
            }
            this.d = d4 - 1.0d;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
