package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class avc {
    public static final avc a = new avc();
    public static final List b = iz4.j("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting");
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final AtomicReference d = new AtomicReference(zuc.NOT_LOADED);
    public static final ConcurrentLinkedQueue e = new ConcurrentLinkedQueue();
    public static boolean f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = e4f.j;
        e4f e4fVarN = jq6.N(null, "app", null);
        e4fVarN.i = true;
        e4fVarN.d = bundle;
        JSONObject jSONObject = e4fVarN.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final xuc b(String str) {
        return (xuc) c.get(str);
    }

    public static final void c() {
        Context contextA = y8c.a();
        String strB = y8c.b();
        boolean zC0 = bb20.c0(strB);
        avc avcVar = a;
        AtomicReference atomicReference = d;
        if (zC0) {
            atomicReference.set(zuc.ERROR);
            avcVar.e();
            return;
        }
        if (c.containsKey(strB)) {
            atomicReference.set(zuc.SUCCESS);
            avcVar.e();
            return;
        }
        zuc zucVar = zuc.NOT_LOADED;
        zuc zucVar2 = zuc.LOADING;
        while (!atomicReference.compareAndSet(zucVar, zucVar2)) {
            if (atomicReference.get() != zucVar) {
                zuc zucVar3 = zuc.ERROR;
                zuc zucVar4 = zuc.LOADING;
                while (!atomicReference.compareAndSet(zucVar3, zucVar4)) {
                    if (atomicReference.get() != zucVar3) {
                        avcVar.e();
                        return;
                    }
                }
                break;
            }
        }
        y8c.c().execute(new uuc(contextA, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strB}, 1)), strB));
    }

    public static xuc d(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        HashMap map;
        HashMap map2;
        HashMap map3;
        String str2;
        String str3;
        String str4;
        String strOptString;
        str.getClass();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        c56 c56Var = rt60.h;
        rt60 rt60VarD = null;
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            if (length2 > 0) {
                HashMap mapG = null;
                HashMap mapG2 = null;
                HashMap mapG3 = null;
                String strOptString2 = null;
                String strOptString3 = null;
                String strOptString4 = null;
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                        if (strOptString.equalsIgnoreCase("other")) {
                            strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapG = c56.g(jSONObjectOptJSONObject);
                        } else if (strOptString.equalsIgnoreCase("transient")) {
                            strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapG2 = c56.g(jSONObjectOptJSONObject);
                        } else if (strOptString.equalsIgnoreCase("login_recoverable")) {
                            strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapG3 = c56.g(jSONObjectOptJSONObject);
                        }
                    }
                    if (i2 >= length2) {
                        break;
                    }
                    i = i2;
                }
                map = mapG;
                map2 = mapG2;
                map3 = mapG3;
                str2 = strOptString2;
                str3 = strOptString3;
                str4 = strOptString4;
            } else {
                map = null;
                map2 = null;
                map3 = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            rt60VarD = new rt60(map, map2, map3, str2, str3, str4);
        }
        if (rt60VarD == null) {
            rt60VarD = c56Var.d();
        }
        rt60 rt60Var = rt60VarD;
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        int i3 = 0;
        boolean zOptBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString5 = jSONObject.optString("gdpv4_nux_content", "");
        strOptString5.getClass();
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        zmw zmwVar = anw.Companion;
        long jOptLong = jSONObject.optLong("seamless_login");
        zmwVar.getClass();
        EnumSet enumSetA = zmw.a(jOptLong);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap map4 = new HashMap();
        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("data")) != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            while (true) {
                int i4 = i3 + 1;
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                jSONObjectOptJSONObject3.getClass();
                wuc wucVarL = ml6.L(jSONObjectOptJSONObject3);
                if (wucVarL != null) {
                    String strA = wucVarL.a();
                    Map map5 = (Map) map4.get(strA);
                    if (map5 == null) {
                        map5 = new HashMap();
                        map4.put(strA, map5);
                    }
                    map5.put(wucVarL.b(), wucVarL);
                }
                if (i4 >= length) {
                    break;
                }
                i3 = i4;
            }
        }
        String strOptString6 = jSONObject.optString("smart_login_bookmark_icon_url");
        strOptString6.getClass();
        String strOptString7 = jSONObject.optString("smart_login_menu_icon_url");
        strOptString7.getClass();
        String strOptString8 = jSONObject.optString("sdk_update_message");
        strOptString8.getClass();
        xuc xucVar = new xuc(zOptBoolean, strOptString5, iOptInt2, enumSetA, map4, z, rt60Var, strOptString6, strOptString7, z2, z3, jSONArrayOptJSONArray3, strOptString8, jSONObject.optString("aam_rules"), jSONObject.optString("suggested_events_setting"), jSONObject.optString("restrictive_data_filter_params"));
        c.put(str, xucVar);
        return xucVar;
    }

    public static final xuc f(String str, boolean z) {
        str.getClass();
        if (!z) {
            ConcurrentHashMap concurrentHashMap = c;
            if (concurrentHashMap.containsKey(str)) {
                return (xuc) concurrentHashMap.get(str);
            }
        }
        xuc xucVarD = d(str, a());
        if (str.equals(y8c.b())) {
            d.set(zuc.SUCCESS);
            a.e();
        }
        return xucVarD;
    }

    public final synchronized void e() {
        zuc zucVar = (zuc) d.get();
        if (zuc.NOT_LOADED != zucVar && zuc.LOADING != zucVar) {
            xuc xucVar = (xuc) c.get(y8c.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (zuc.ERROR == zucVar) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new yuc((do1) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new yuc((do1) concurrentLinkedQueue2.poll(), xucVar));
                    }
                }
            }
        }
    }
}
