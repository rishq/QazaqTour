package defpackage;

import android.util.Log;
import ch.qos.logback.classic.Level;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dvv {
    public static final d0r c = new d0r("firebase_sessions_enabled");
    public static final d0r d = new d0r("firebase_sessions_sampling_rate");
    public static final d0r e = new d0r("firebase_sessions_restart_timeout");
    public static final d0r f = new d0r("firebase_sessions_cache_duration");
    public static final d0r g = new d0r("firebase_sessions_cache_updated_time");
    public final k98 a;
    public hqv b;

    public dvv(k98 k98Var) {
        this.a = k98Var;
        cn1.e0(new oa0(this, null, (byte) 29));
    }

    public final boolean a() {
        hqv hqvVar = this.b;
        if (hqvVar == null) {
            Intrinsics.l("sessionConfigs");
            throw null;
        }
        Long l = hqvVar.e;
        if (hqvVar != null) {
            Integer num = hqvVar.d;
            return l == null || num == null || (System.currentTimeMillis() - l.longValue()) / 1000 >= ((long) num.intValue());
        }
        Intrinsics.l("sessionConfigs");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(d0r d0rVar, Object obj, yk6 yk6Var) {
        cvv cvvVar;
        if (yk6Var instanceof cvv) {
            cvvVar = (cvv) yk6Var;
            int i = cvvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cvvVar.j = i - Level.ALL_INT;
            } else {
                cvvVar = new cvv(this, yk6Var);
            }
        } else {
            cvvVar = new cvv(this, yk6Var);
        }
        Object obj2 = cvvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cvvVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                k98 k98Var = this.a;
                zx5 zx5Var = new zx5(obj, (Object) d0rVar, (Object) this, (Continuation) null, (byte) 26);
                cvvVar.j = 1;
                if (jq6.x(k98Var, zx5Var, cvvVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj2);
            }
        } catch (IOException e2) {
            Log.w("SettingsCache", "Failed to update cache config value: " + e2);
        }
        return Unit.a;
    }

    public final void c(ghl ghlVar) {
        this.b = new hqv((Boolean) ghlVar.c(c), (Double) ghlVar.c(d), (Integer) ghlVar.c(e), (Integer) ghlVar.c(f), (Long) ghlVar.c(g));
    }
}
