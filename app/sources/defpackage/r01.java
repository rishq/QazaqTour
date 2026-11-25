package defpackage;

import android.os.Bundle;
import androidx.fragment.app.q;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class r01 {
    public static FirebaseAnalytics a;
    public static String b;
    public static String c;
    public static final HashMap d = new HashMap();
    public static wk3 e;

    static {
        Arrays.asList("Pro Upgrade", "Auth Prompt");
    }

    public static Bundle a(Map map) {
        if (map.size() == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                bundle.putString(s39.z(str), (String) map.get(str));
            } else if (obj instanceof Integer) {
                bundle.putInt(s39.z(str), ((Integer) map.get(str)).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(s39.z(str), ((Long) map.get(str)).longValue());
            }
        }
        return bundle;
    }

    public static Map b(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        String str = b;
        if (str != null) {
            map.put("installation_id", str);
        }
        map.putAll(d);
        return map;
    }

    public static void c(int i, boolean z, boolean z2) {
        String str;
        String str2 = "unknown";
        if (z) {
            str = z2 ? "free" : "pro";
        } else {
            i = -1;
            str = "unknown";
        }
        if (i >= 0) {
            if (i < 50) {
                str2 = "0 - 49";
            } else if (i < 100) {
                str2 = "50-99";
            } else if (i < 250) {
                str2 = "100 - 249";
            } else if (i < 500) {
                str2 = "250 - 499";
            } else {
                str2 = i < 1000 ? "500 - 999" : "1000+";
            }
        }
        try {
            a.b("DeviceType", "phone");
            a.b("UserReputation", str2);
            a.b("UserType", str);
        } catch (Exception e2) {
            y.b("AnalyticsUtil", "Error setting custom dimensions", e2);
        }
        String str3 = c;
        if (str3 != null) {
            a.b("AppsFlyerId", str3);
        }
    }

    public static void d(String str, Map map) {
        Map mapB = b(map);
        try {
            y.e("AnalyticsUtil", "Event " + str);
            for (String str2 : mapB.keySet()) {
                Object obj = mapB.get(str2);
                if (obj != null) {
                    y.e("AnalyticsUtil", "   " + str2 + " - " + obj.toString());
                }
            }
        } catch (Exception e2) {
            y.b("AnalyticsUtil", "Error logging event information", e2);
        }
        try {
            if (a != null) {
                Bundle bundleA = a(mapB);
                FirebaseAnalytics firebaseAnalytics = a;
                String strZ = s39.z(str);
                je50 je50Var = firebaseAnalytics.a;
                je50Var.getClass();
                je50Var.g(new as50(je50Var, null, strZ, bundleA, false));
            }
        } catch (Exception e3) {
            y.b("AnalyticsUtil", "Error recording firebase event", e3);
        }
    }

    public static void e(String str, q qVar) {
        y.e("AnalyticsUtil", "Screen: ".concat(str));
        try {
            FirebaseAnalytics firebaseAnalytics = a;
            if (firebaseAnalytics == null || qVar == null) {
                return;
            }
            firebaseAnalytics.setCurrentScreen(qVar, s39.z(str), null);
        } catch (Exception e2) {
            y.i("AnalyticsUtil", "error tagging Firebase screen", e2);
        }
    }
}
