package defpackage;

import android.content.SharedPreferences;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hhg {
    public static SharedPreferences b;
    public static final hhg a = new hhg();
    public static final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    public static final boolean d() {
        if (qp6.a.contains(hhg.class)) {
            return false;
        }
        try {
            a.f();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
            if (j != 0 && jCurrentTimeMillis - j < 86400) {
                return false;
            }
            SharedPreferences sharedPreferences2 = b;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", jCurrentTimeMillis).apply();
                return true;
            }
            Intrinsics.l("sharedPreferences");
            throw null;
        } catch (Throwable th) {
            qp6.a(hhg.class, th);
            return false;
        }
    }

    public static final void e(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        Set set = qp6.a;
        if (set.contains(hhg.class)) {
            return;
        }
        try {
            concurrentHashMap.getClass();
            concurrentHashMap2.getClass();
            hhg hhgVar = a;
            hhgVar.f();
            LinkedHashMap linkedHashMapC = hhgVar.c(hhgVar.a(concurrentHashMap), concurrentHashMap2);
            if (set.contains(hhgVar)) {
                return;
            }
            try {
                for (Map.Entry entry : linkedHashMapC.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str != null && str2 != null) {
                        hw2.a(str, str2, false);
                    }
                }
            } catch (Throwable th) {
                qp6.a(hhgVar, th);
            }
        } catch (Throwable th2) {
            qp6.a(hhg.class, th2);
        }
    }

    public final HashMap a(Map map) {
        CopyOnWriteArraySet copyOnWriteArraySet;
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            map.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = sjk.m(map).entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                copyOnWriteArraySet = c;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken")) {
                        String string = jSONObject.getString("purchaseToken");
                        if (d.containsKey(string)) {
                            map.remove(str);
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) string);
                            sb.append(';');
                            sb.append(jCurrentTimeMillis);
                            copyOnWriteArraySet.add(sb.toString());
                        }
                    }
                } catch (Exception unused) {
                }
            }
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).apply();
                return new HashMap(map);
            }
            Intrinsics.l("sharedPreferences");
            throw null;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final void b() {
        CopyOnWriteArraySet copyOnWriteArraySet;
        ConcurrentHashMap concurrentHashMap = d;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j == 0) {
                SharedPreferences sharedPreferences2 = b;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    return;
                } else {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
            }
            if (jCurrentTimeMillis - j > 604800) {
                Iterator it = sjk.m(concurrentHashMap).entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    copyOnWriteArraySet = c;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    if (jCurrentTimeMillis - jLongValue > 86400) {
                        copyOnWriteArraySet.remove(str + ';' + jLongValue);
                        concurrentHashMap.remove(str);
                    }
                }
                SharedPreferences sharedPreferences3 = b;
                if (sharedPreferences3 != null) {
                    sharedPreferences3.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                } else {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final LinkedHashMap c(HashMap map, Map map2) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            map.getClass();
            map2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) map2.get(str);
                if (jSONObject != null && jSONObject.has("purchaseTime")) {
                    try {
                        if (jCurrentTimeMillis - (jSONObject.getLong("purchaseTime") / 1000) <= 86400 && jSONObject2 != null) {
                            String string = jSONObject.toString();
                            string.getClass();
                            String string2 = jSONObject2.toString();
                            string2.getClass();
                            linkedHashMap.put(string, string2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final void f() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = y8c.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
                sharedPreferences.edit().clear().apply();
                sharedPreferences2.edit().clear().apply();
            }
            SharedPreferences sharedPreferences3 = y8c.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            sharedPreferences3.getClass();
            b = sharedPreferences3;
            CopyOnWriteArraySet copyOnWriteArraySet = c;
            Collection stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
            copyOnWriteArraySet.addAll(stringSet == null ? new HashSet() : stringSet);
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{";"}, false, 2, 2, null);
                d.put(listSplit$default.get(0), Long.valueOf(Long.parseLong((String) listSplit$default.get(1))));
            }
            b();
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
