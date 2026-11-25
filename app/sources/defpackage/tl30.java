package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tl30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public tl30(ds40 ds40Var, String str, String str2, long j) {
        this.b = (byte) 1;
        this.d = str;
        this.e = str2;
        this.c = j;
        this.f = ds40Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        String str;
        byte b = 1;
        switch (this.b) {
            case 0:
                ((CountDownLatch) this.d).await();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                f000 f000Var = (f000) this.e;
                ll30 ll30Var = (ll30) this.f;
                f000Var.getClass();
                ll30Var.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) f000Var.d;
                rl30 rl30Var = (rl30) linkedHashMap.get(ll30Var);
                if (rl30Var == null) {
                    rl30Var = new rl30();
                    rl30Var.a = 0;
                    rl30Var.b = 0L;
                }
                int i = rl30Var.a + 1;
                rl30Var.a = i;
                long j = rl30Var.b + jCurrentTimeMillis;
                rl30Var.b = j;
                if (j / ((long) i) > 500) {
                    ((mng) f000Var.c).invoke(500);
                }
                linkedHashMap.put(ll30Var, rl30Var);
                return;
            case 1:
                HashMap map = new HashMap();
                map.put("event", "precacheComplete");
                map.put("src", (String) this.d);
                map.put("cachedSrc", (String) this.e);
                map.put("totalDuration", Long.toString(this.c));
                ds40.i((ds40) this.f, map);
                return;
            default:
                ngu nguVar = (ngu) this.d;
                long j2 = this.c;
                om50 om50Var = (om50) this.e;
                Bundle bundle = (Bundle) this.f;
                g470 g470Var = g470.A;
                g470Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
                if (((Boolean) ec40.a.e()).booleanValue()) {
                    String canonicalName = om50Var.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        canonicalName = "";
                    }
                    zvz.N("Signal runtime (ms) : " + canonicalName + " = " + jElapsedRealtime);
                }
                qa40 qa40Var = xa40.b2;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (((Boolean) qb40Var.c.a(xa40.f2)).booleanValue()) {
                        synchronized (nguVar) {
                            bundle.putLong("sig" + om50Var.b(), jElapsedRealtime);
                        }
                    }
                    break;
                }
                if (((Boolean) qb40Var.c.a(xa40.Z1)).booleanValue()) {
                    f000 f000VarA = ((pa50) nguVar.g).a();
                    f000VarA.B("action", "lat_ms");
                    f000VarA.B("lat_grp", "sig_lat_grp");
                    f000VarA.B("lat_id", String.valueOf(om50Var.b()));
                    f000VarA.B("clat_ms", String.valueOf(jElapsedRealtime));
                    if (((Boolean) qb40Var.c.a(xa40.a2)).booleanValue()) {
                        synchronized (nguVar) {
                            nguVar.b++;
                            break;
                        }
                        g620 g620Var = g470Var.g.c.c;
                        synchronized (g620Var) {
                            str = (String) g620Var.d;
                        }
                        f000VarA.B("seq_num", str);
                        synchronized (nguVar) {
                            try {
                                if (nguVar.b == ((Set) nguVar.d).size() && nguVar.a != 0) {
                                    nguVar.b = 0;
                                    String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - nguVar.a);
                                    if (om50Var.b() <= 39 || om50Var.b() >= 52) {
                                        f000VarA.B("lat_clsg", strValueOf);
                                    } else {
                                        f000VarA.B("lat_gmssg", strValueOf);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    ((pa50) f000VarA.d).b.execute(new oa50(f000VarA, b));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tl30(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
        this.f = obj3;
    }
}
