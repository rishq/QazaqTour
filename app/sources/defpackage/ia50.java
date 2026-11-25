package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ia50 {
    public final ConcurrentHashMap a;
    public final np40 b;
    public final Bundle c;

    public ia50(Context context, sa50 sa50Var, np40 np40Var, dq50 dq50Var, String str, String str2, es60 es60Var) {
        String str3;
        zzm zzmVar = dq50Var.d;
        this.c = new Bundle();
        sa50Var.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(sa50Var.a);
        this.a = concurrentHashMap;
        this.b = np40Var;
        concurrentHashMap.put("ad_format", str2.toUpperCase(Locale.ROOT));
        qa40 qa40Var = xa40.h9;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        boolean zBooleanValue = ((Boolean) wa40Var.a(qa40Var)).booleanValue();
        ActivityManager.MemoryInfo memoryInfo = null;
        if (zBooleanValue) {
            byte b = es60Var.p;
            int i = b - 1;
            if (b == 0) {
                throw null;
            }
            if (i != 0) {
                str3 = i != 1 ? "na" : "2";
            } else {
                str3 = "1";
            }
            concurrentHashMap.put("asv", str3);
        }
        if (((Boolean) wa40Var2.a(xa40.b2)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            a("rt_f", String.valueOf(runtime.freeMemory()));
            a("rt_m", String.valueOf(runtime.maxMemory()));
            a("rt_t", String.valueOf(runtime.totalMemory()));
            a("wv_c", String.valueOf(g470.A.g.j.get()));
            if (((Boolean) wa40Var2.a(xa40.g2)).booleanValue()) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
                if (activityManager != null) {
                    memoryInfo = new ActivityManager.MemoryInfo();
                    try {
                        activityManager.getMemoryInfo(memoryInfo);
                    } catch (NullPointerException unused) {
                        zvz.W("Error retrieving the memory information.");
                    }
                }
                if (memoryInfo != null) {
                    a("mem_avl", String.valueOf(memoryInfo.availMem));
                    a("mem_tt", String.valueOf(memoryInfo.totalMem));
                    a("low_m", true != memoryInfo.lowMemory ? "0" : "1");
                }
            }
        }
        if (((Boolean) wa40Var2.a(xa40.B6)).booleanValue()) {
            int iS = p2j.S(dq50Var) - 1;
            if (iS == 0) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("scar", "false");
                return;
            }
            if (iS == 1) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("se", "query_g");
            } else if (iS == 2) {
                concurrentHashMap.put("se", "r_adinfo");
            } else if (iS != 3) {
                concurrentHashMap.put("se", "r_both");
            } else {
                concurrentHashMap.put("se", "r_adstring");
            }
            concurrentHashMap.put("scar", "true");
            a("ragent", zzmVar.q);
            a("rtype", p2j.P(p2j.Q(zzmVar)));
        }
    }

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.a.put(str, str2);
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("cnt")) {
            a("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            a("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }
}
