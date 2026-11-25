package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vuc {
    public static final AtomicBoolean a;
    public static final ConcurrentLinkedQueue b;
    public static final ConcurrentHashMap c;
    public static Long d;
    public static v69 e;

    static {
        tos.a.b(vuc.class).A();
        a = new AtomicBoolean(false);
        b = new ConcurrentLinkedQueue();
        c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        y8c y8cVar = y8c.a;
        bundle.putString("sdk_version", "15.0.2");
        bundle.putString("fields", "gatekeepers");
        String str = e4f.j;
        e4f e4fVarN = jq6.N(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        e4fVarN.d = bundle;
        JSONObject jSONObject = e4fVarN.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String str, String str2, boolean z) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        str.getClass();
        ArrayList<jee> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = c;
        if (concurrentHashMap2.containsKey(str2)) {
            v69 v69Var = e;
            if (v69Var != null && (concurrentHashMap = (ConcurrentHashMap) v69Var.a.get(str2)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((jee) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                map = new HashMap();
                for (jee jeeVar : arrayList) {
                    map.put(jeeVar.a(), Boolean.valueOf(jeeVar.b()));
                }
            } else {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str2);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    map2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                v69 v69Var2 = e;
                if (v69Var2 == null) {
                    v69Var2 = new v69((byte) 1);
                }
                ArrayList<jee> arrayList2 = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    arrayList2.add(new jee((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                for (jee jeeVar2 : arrayList2) {
                    concurrentHashMap3.put(jeeVar2.a(), jeeVar2);
                }
                v69Var2.a.put(str2, concurrentHashMap3);
                e = v69Var2;
                map = map2;
            }
        } else {
            map = new HashMap();
        }
        return (map.containsKey(str) && (bool = (Boolean) map.get(str)) != null) ? bool.booleanValue() : z;
    }

    public static final synchronized void c(dhc dhcVar) {
        if (dhcVar != null) {
            try {
                b.add(dhcVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strB = y8c.b();
        Long l = d;
        if (l != null && System.currentTimeMillis() - l.longValue() < CoreConstants.MILLIS_IN_ONE_HOUR && c.containsKey(strB)) {
            e();
            return;
        }
        Context contextA = y8c.a();
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strB}, 1));
        JSONObject jSONObject = null;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!bb20.c0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                y8c y8cVar = y8c.a;
            }
            if (jSONObject != null) {
                d(strB, jSONObject);
            }
        }
        Executor executorC = y8c.c();
        if (a.compareAndSet(false, true)) {
            executorC.execute(new uuc(strB, contextA, str));
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = (JSONObject) c.get(str);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            int i = 0;
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray == null ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject2.put(jSONObject3.getString(Action.KEY_ATTRIBUTE), jSONObject3.getBoolean("value"));
                    } catch (JSONException unused) {
                        y8c y8cVar = y8c.a;
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            c.put(str, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            dhc dhcVar = (dhc) concurrentLinkedQueue.poll();
            if (dhcVar != null) {
                handler.post(new z1(dhcVar, (byte) 4));
            }
        }
    }
}
