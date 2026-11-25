package defpackage;

import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g0t {
    public final CoroutineContext a;
    public final n3d b;
    public final c9j c;
    public final v2y d;
    public final oil e;

    public g0t(CoroutineContext coroutineContext, n3d n3dVar, wp1 wp1Var, c9j c9jVar, k98 k98Var) {
        coroutineContext.getClass();
        n3dVar.getClass();
        this.a = coroutineContext;
        this.b = n3dVar;
        this.c = c9jVar;
        this.d = myh.b(new dcs((Object) k98Var, (byte) 4));
        this.e = uq50.f();
    }

    public final Boolean a() {
        hqv hqvVar = b().b;
        if (hqvVar != null) {
            return hqvVar.a;
        }
        Intrinsics.l("sessionConfigs");
        throw null;
    }

    public final dvv b() {
        return (dvv) this.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x004f, B:46:0x00ba, B:48:0x00c6, B:51:0x00d1, B:54:0x0168), top: B:65:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x004f, B:46:0x00ba, B:48:0x00c6, B:51:0x00d1, B:54:0x0168), top: B:65:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0167  */
    /* JADX WARN: Code duplicated, block: B:54:0x0168 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x004f, B:46:0x00ba, B:48:0x00c6, B:51:0x00d1, B:54:0x0168), top: B:65:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:57:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(Continuation continuation) throws Throwable {
        f0t f0tVar;
        mil milVar;
        mil milVar2;
        mil milVar3;
        String strA;
        Object objK0;
        g0t g0tVar = this;
        if (continuation instanceof f0t) {
            f0tVar = (f0t) continuation;
            int i = f0tVar.l;
            if ((i & Level.ALL_INT) != 0) {
                f0tVar.l = i - Level.ALL_INT;
            } else {
                f0tVar = new f0t(g0tVar, (yk6) continuation);
            }
        } else {
            f0tVar = new f0t(g0tVar, (yk6) continuation);
        }
        Object obj = f0tVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f0tVar.l;
        Continuation continuation2 = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                milVar = g0tVar.e;
                if (!milVar.b() && !g0tVar.b().a()) {
                    return Unit.a;
                }
                f0tVar.h = g0tVar;
                f0tVar.i = milVar;
                f0tVar.l = 1;
                if (milVar.a(f0tVar) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    milVar2 = (mil) f0tVar.h;
                    try {
                        hzg.W(obj);
                        Unit unit = Unit.a;
                        milVar2.c(null);
                        return Unit.a;
                    } catch (Throwable th) {
                        th = th;
                        milVar2.c(null);
                        throw th;
                    }
                }
                milVar3 = f0tVar.i;
                g0tVar = (g0t) f0tVar.h;
                try {
                    hzg.W(obj);
                    strA = ((ksg) obj).a();
                    if (Intrinsics.f(strA, "")) {
                        Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                        Unit unit2 = Unit.a;
                        milVar3.c(null);
                        return unit2;
                    }
                    Pair pair = new Pair("X-Crashlytics-Installation-ID", strA);
                    String str = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    g0tVar.getClass();
                    Pair pair2 = new Pair("X-Crashlytics-Device-Model", new Regex("/").replace(str, ""));
                    String str2 = Build.VERSION.INCREMENTAL;
                    str2.getClass();
                    Pair pair3 = new Pair("X-Crashlytics-OS-Build-Version", new Regex("/").replace(str2, ""));
                    String str3 = Build.VERSION.RELEASE;
                    str3.getClass();
                    Map mapE = sjk.e(pair, pair2, pair3, new Pair("X-Crashlytics-OS-Display-Version", new Regex("/").replace(str3, "")), new Pair("X-Crashlytics-API-Client-Version", "2.0.6"));
                    Log.d("SessionConfigFetcher", "Fetching settings from server.");
                    c9j c9jVar = g0tVar.c;
                    yz0 yz0Var = new yz0((Object) g0tVar, continuation2, (byte) 25);
                    lpn lpnVar = new lpn((byte) 7);
                    f0tVar.h = milVar3;
                    f0tVar.i = null;
                    f0tVar.l = 3;
                    objK0 = ln1.K0((CoroutineContext) c9jVar.e, new yz0(c9jVar, mapE, yz0Var, lpnVar, null, (byte) 26), f0tVar);
                    if (objK0 == vo6Var) {
                        objK0 = Unit.a;
                    }
                    if (objK0 != vo6Var) {
                        milVar2 = milVar3;
                        Unit unit3 = Unit.a;
                        milVar2.c(null);
                        return Unit.a;
                    }
                    return vo6Var;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2 = milVar3;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar4 = f0tVar.i;
            g0t g0tVar2 = (g0t) f0tVar.h;
            hzg.W(obj);
            milVar = milVar4;
            g0tVar = g0tVar2;
            if (!g0tVar.b().a()) {
                Log.d("SessionConfigFetcher", "Remote settings cache not expired. Using cached values.");
                Unit unit4 = Unit.a;
                milVar.c(null);
                return unit4;
            }
            nv5 nv5Var = ksg.c;
            n3d n3dVar = g0tVar.b;
            f0tVar.h = g0tVar;
            f0tVar.i = milVar;
            f0tVar.l = 2;
            Object objJ = nv5Var.j(n3dVar, f0tVar);
            if (objJ != vo6Var) {
                milVar3 = milVar;
                obj = objJ;
                strA = ((ksg) obj).a();
                if (Intrinsics.f(strA, "")) {
                    Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    Unit unit5 = Unit.a;
                    milVar3.c(null);
                    return unit5;
                }
                Pair pair4 = new Pair("X-Crashlytics-Installation-ID", strA);
                String str4 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                g0tVar.getClass();
                Pair pair5 = new Pair("X-Crashlytics-Device-Model", new Regex("/").replace(str4, ""));
                String str5 = Build.VERSION.INCREMENTAL;
                str5.getClass();
                Pair pair6 = new Pair("X-Crashlytics-OS-Build-Version", new Regex("/").replace(str5, ""));
                String str6 = Build.VERSION.RELEASE;
                str6.getClass();
                Map mapE2 = sjk.e(pair4, pair5, pair6, new Pair("X-Crashlytics-OS-Display-Version", new Regex("/").replace(str6, "")), new Pair("X-Crashlytics-API-Client-Version", "2.0.6"));
                Log.d("SessionConfigFetcher", "Fetching settings from server.");
                c9j c9jVar2 = g0tVar.c;
                yz0 yz0Var2 = new yz0((Object) g0tVar, continuation2, (byte) 25);
                lpn lpnVar2 = new lpn((byte) 7);
                f0tVar.h = milVar3;
                f0tVar.i = null;
                f0tVar.l = 3;
                objK0 = ln1.K0((CoroutineContext) c9jVar2.e, new yz0(c9jVar2, mapE2, yz0Var2, lpnVar2, null, (byte) 26), f0tVar);
                if (objK0 == vo6Var) {
                    objK0 = Unit.a;
                }
                if (objK0 != vo6Var) {
                    milVar2 = milVar3;
                    Unit unit6 = Unit.a;
                    milVar2.c(null);
                    return Unit.a;
                }
            }
            return vo6Var;
        } catch (Throwable th3) {
            th = th3;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }
}
