package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzgbr;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ha50 {
    public static Bundle a(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue()) {
            for (int i = 0; i < 2; i++) {
                Pair pair = pairArr[i];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }

    public static l460 b(lpi lpiVar, Class cls, iz50 iz50Var, Executor executor) {
        int i = m460.l;
        l460 l460Var = new l460(lpiVar, cls, iz50Var);
        lpiVar.k(l460Var, ja50.c(executor, l460Var));
        return l460Var;
    }

    public static k460 c(lpi lpiVar, Class cls, g560 g560Var, Executor executor) {
        int i = m460.l;
        k460 k460Var = new k460(lpiVar, cls, g560Var);
        lpiVar.k(k460Var, ja50.c(executor, k460Var));
        return k460Var;
    }

    public static e660 d(Throwable th) {
        th.getClass();
        e660 e660Var = new e660();
        e660Var.e(th);
        return e660Var;
    }

    public static f660 e(Object obj) {
        return obj == null ? f660.c : new f660(obj);
    }

    public static r660 f(f560 f560Var, Executor executor) {
        r660 r660Var = new r660();
        r660Var.i = new q660(r660Var, f560Var);
        executor.execute(r660Var);
        return r660Var;
    }

    public static z460 g(lpi lpiVar, iz50 iz50Var, Executor executor) {
        int i = a560.k;
        z460 z460Var = new z460(lpiVar, iz50Var);
        lpiVar.k(z460Var, ja50.c(executor, z460Var));
        return z460Var;
    }

    public static y460 h(lpi lpiVar, g560 g560Var, Executor executor) {
        int i = a560.k;
        executor.getClass();
        y460 y460Var = new y460(lpiVar, g560Var);
        lpiVar.k(y460Var, ja50.c(executor, y460Var));
        return y460Var;
    }

    public static lpi i(lpi lpiVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (lpiVar.isDone()) {
            return lpiVar;
        }
        p660 p660Var = new p660();
        p660Var.i = lpiVar;
        kd50 kd50Var = new kd50((byte) 19);
        kd50Var.c = p660Var;
        p660Var.j = scheduledExecutorService.schedule(kd50Var, j, timeUnit);
        lpiVar.k(kd50Var, y560.zza);
        return p660Var;
    }

    public static Object j(Future future) {
        if (future.isDone()) {
            return pc50.a(future);
        }
        k530.f(b060.b("Future was expected to be done: %s", future));
        return null;
    }

    public static Object k(sp40 sp40Var) {
        try {
            return pc50.a(sp40Var);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zo6((Error) e.getCause());
            }
            throw new zzgbr(e.getCause());
        }
    }

    public static void l(lpi lpiVar, c660 c660Var, Executor executor) {
        lpiVar.k(new d660(lpiVar, c660Var, (byte) 0), executor);
    }
}
