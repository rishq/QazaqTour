package defpackage;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class czs implements i4d {
    public static final Random j = new Random();
    public static final HashMap k = new HashMap();
    public final Context b;
    public final ScheduledExecutorService c;
    public final a3d d;
    public final n3d e;
    public final v2d f;
    public final Cfor g;
    public final String h;
    public final HashMap a = new HashMap();
    public final HashMap i = new HashMap();

    public czs(Context context, ScheduledExecutorService scheduledExecutorService, a3d a3dVar, n3d n3dVar, v2d v2dVar, Cfor cfor) {
        this.b = context;
        this.c = scheduledExecutorService;
        this.d = a3dVar;
        this.e = n3dVar;
        this.f = v2dVar;
        this.g = cfor;
        a3dVar.a();
        this.h = a3dVar.c.b;
        AtomicReference atomicReference = bzs.a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference atomicReference2 = bzs.a;
        if (atomicReference2.get() == null) {
            bzs bzsVar = new bzs();
            while (!atomicReference2.compareAndSet(null, bzsVar)) {
                if (atomicReference2.get() != null) {
                }
            }
            my2.b(application);
            my2.f.a(bzsVar);
        }
        Tasks.b(scheduledExecutorService, new pq5(this, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public final synchronized g4d a(a3d a3dVar, String str, n3d n3dVar, v2d v2dVar, Executor executor, rq5 rq5Var, rq5 rq5Var2, rq5 rq5Var3, dr5 dr5Var, fr5 fr5Var, yr5 yr5Var, opv opvVar) {
        v2d v2dVar2;
        if (!this.a.containsKey(str)) {
            if (str.equals("firebase")) {
                a3dVar.a();
                if (a3dVar.b.equals("[DEFAULT]")) {
                    v2dVar2 = v2dVar;
                } else {
                    v2dVar2 = null;
                }
            } else {
                v2dVar2 = null;
            }
            Context context = this.b;
            synchronized (this) {
                ScheduledExecutorService scheduledExecutorService = this.c;
                rt60 rt60Var = new rt60();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                rt60Var.b = linkedHashSet;
                rt60Var.d = new ss5(a3dVar, n3dVar, dr5Var, rq5Var2, context, str, linkedHashSet, yr5Var, scheduledExecutorService);
                rt60Var.c = scheduledExecutorService;
                g4d g4dVar = new g4d(v2dVar2, executor, rq5Var, rq5Var2, rq5Var3, dr5Var, fr5Var, yr5Var, rt60Var, opvVar);
                rq5Var2.b();
                rq5Var3.b();
                rq5Var.b();
                this.a.put(str, g4dVar);
                k.put(str, g4dVar);
            }
        }
        return (g4d) this.a.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    public final synchronized g4d b(String str) throws Throwable {
        Throwable th;
        z930 z930Var;
        try {
            try {
                rq5 rq5VarC = c(str, "fetch");
                rq5 rq5VarC2 = c(str, "activate");
                rq5 rq5VarC3 = c(str, "defaults");
                try {
                    yr5 yr5Var = new yr5(this.b.getSharedPreferences("frc_" + this.h + "_" + str + "_settings", 0));
                    fr5 fr5Var = new fr5(this.c, rq5VarC2, rq5VarC3);
                    a3d a3dVar = this.d;
                    Cfor cfor = this.g;
                    a3dVar.a();
                    if (a3dVar.b.equals("[DEFAULT]")) {
                        try {
                            if (str.equals("firebase")) {
                                z930Var = new z930(cfor);
                            } else {
                                z930Var = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        z930Var = null;
                    }
                    if (z930Var != null) {
                        azs azsVar = new azs(z930Var);
                        synchronized (fr5Var.a) {
                            fr5Var.a.add(azsVar);
                        }
                    }
                    z930 z930Var2 = new z930((byte) 18);
                    z930Var2.c = rq5VarC2;
                    z930Var2.d = rq5VarC3;
                    ScheduledExecutorService scheduledExecutorService = this.c;
                    opv opvVar = new opv();
                    opvVar.e = Collections.newSetFromMap(new ConcurrentHashMap());
                    opvVar.b = rq5VarC2;
                    opvVar.c = z930Var2;
                    opvVar.d = scheduledExecutorService;
                    return a(this.d, str, this.e, this.f, this.c, rq5VarC, rq5VarC2, rq5VarC3, d(str, rq5VarC, yr5Var), fr5Var, yr5Var, opvVar);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            throw th;
        }
    }

    public final rq5 c(String str, String str2) {
        at5 at5Var;
        rq5 rq5Var;
        String strP = u.p(rr4.w("frc_", this.h, "_", str, "_"), str2, ".json");
        ScheduledExecutorService scheduledExecutorService = this.c;
        Context context = this.b;
        HashMap map = at5.c;
        synchronized (at5.class) {
            try {
                HashMap map2 = at5.c;
                if (!map2.containsKey(strP)) {
                    map2.put(strP, new at5(context, strP));
                }
                at5Var = (at5) map2.get(strP);
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap map3 = rq5.d;
        synchronized (rq5.class) {
            try {
                String str3 = at5Var.b;
                HashMap map4 = rq5.d;
                if (!map4.containsKey(str3)) {
                    map4.put(str3, new rq5(scheduledExecutorService, at5Var));
                }
                rq5Var = (rq5) map4.get(str3);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rq5Var;
    }

    public final synchronized dr5 d(String str, rq5 rq5Var, yr5 yr5Var) {
        n3d n3dVar;
        Object zg5Var;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str2;
        a3d a3dVar;
        try {
            n3dVar = this.e;
            a3d a3dVar2 = this.d;
            a3dVar2.a();
            zg5Var = a3dVar2.b.equals("[DEFAULT]") ? this.g : new zg5((byte) 10);
            scheduledExecutorService = this.c;
            random = j;
            a3d a3dVar3 = this.d;
            a3dVar3.a();
            str2 = a3dVar3.c.a;
            a3dVar = this.d;
            a3dVar.a();
        } catch (Throwable th) {
            throw th;
        }
        return new dr5(n3dVar, zg5Var, scheduledExecutorService, random, rq5Var, new ConfigFetchHttpClient(this.b, a3dVar.c.b, str2, str, yr5Var.a.getLong("fetch_timeout_in_seconds", 60L), yr5Var.a.getLong("fetch_timeout_in_seconds", 60L)), yr5Var, this.i);
    }
}
