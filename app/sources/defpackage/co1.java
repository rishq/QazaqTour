package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class co1 {
    public static final HashMap a = sjk.d(new Pair(bo1.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), new Pair(bo1.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    public static final JSONObject a(bo1 bo1Var, fc2 fc2Var, String str, boolean z, Context context) throws JSONException {
        bo1Var.getClass();
        context.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", a.get(bo1Var));
        if (!q01.c) {
            Log.w("q01", "initStore should have been called before calling setUserID");
            q01.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = q01.a;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str2 = q01.b;
            reentrantReadWriteLock.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            ehc ehcVar = ehc.a;
            bhc bhcVar = bhc.ServiceUpdateCompliance;
            if (!ehc.b(bhcVar)) {
                jSONObject.put("anon_id", str);
            }
            jSONObject.put("application_tracking_enabled", !z);
            y8c y8cVar = y8c.a;
            jSONObject.put("advertiser_id_collection_enabled", s620.a());
            if (fc2Var != null) {
                if (ehc.b(bhcVar) && (Build.VERSION.SDK_INT < 31 || !bb20.a0(context) || !fc2Var.e)) {
                    jSONObject.put("anon_id", str);
                }
                if (fc2Var.c != null && (!ehc.b(bhcVar) || Build.VERSION.SDK_INT < 31 || !bb20.a0(context) || !fc2Var.e)) {
                    jSONObject.put("attribution", fc2Var.c);
                }
                if (fc2Var.a() != null) {
                    jSONObject.put("advertiser_id", fc2Var.a());
                    jSONObject.put("advertiser_tracking_enabled", !fc2Var.e);
                }
                if (!fc2Var.e) {
                    gt10 gt10Var = gt10.a;
                    String strI0 = null;
                    if (!qp6.a.contains(gt10.class)) {
                        try {
                            if (!gt10.c.get()) {
                                gt10Var.b();
                            }
                            HashMap map = new HashMap();
                            map.putAll(gt10.d);
                            map.putAll(gt10Var.a());
                            strI0 = bb20.i0(map);
                        } catch (Throwable th) {
                            qp6.a(gt10.class, th);
                        }
                    }
                    if (strI0.length() != 0) {
                        jSONObject.put("ud", strI0);
                    }
                }
                String str3 = fc2Var.d;
                if (str3 != null) {
                    jSONObject.put("installer_package", str3);
                }
            }
            try {
                bb20.z0(jSONObject, context);
            } catch (Exception e) {
                ug5 ug5Var = ahj.d;
                ug5.q(ohj.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e.toString());
            }
            JSONObject jSONObjectN = bb20.N();
            if (jSONObjectN != null) {
                Iterator<String> itKeys = jSONObjectN.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectN.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th2) {
            q01.a.readLock().unlock();
            throw th2;
        }
    }
}
