package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bhg {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static Boolean b;
    public static Boolean c;
    public static ahg d;
    public static ni e;
    public static Intent f;
    public static Object g;

    public static void a(Context context, ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String string = new JSONObject(str).getString("productId");
                string.getClass();
                str.getClass();
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e2) {
                Log.e("bhg", "Error parsing in-app purchase data.", e2);
            }
        }
        ghg ghgVar = ghg.a;
        Object obj = g;
        ghg ghgVar2 = ghg.a;
        LinkedHashMap linkedHashMap = null;
        if (!qp6.a.contains(ghg.class)) {
            try {
                LinkedHashMap linkedHashMapK = ghgVar2.k(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList2) {
                    if (!linkedHashMapK.containsKey(str2)) {
                        arrayList3.add(str2);
                    }
                }
                linkedHashMapK.putAll(ghgVar2.g(context, arrayList3, obj, z));
                linkedHashMap = linkedHashMapK;
            } catch (Throwable th) {
                qp6.a(ghg.class, th);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 != null) {
                hw2.a(str5, str4, z);
            }
        }
    }

    public static final void b() {
        byte b2 = 1;
        if (b == null) {
            Boolean boolValueOf = Boolean.valueOf(khg.k0("com.android.vending.billing.IInAppBillingService$Stub") != null);
            b = boolValueOf;
            if (!boolValueOf.equals(Boolean.FALSE)) {
                c = Boolean.valueOf(khg.k0("com.android.billingclient.api.ProxyBillingActivity") != null);
                ghg ghgVar = ghg.a;
                if (!qp6.a.contains(ghg.class)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = ghg.e;
                        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        } else if (jCurrentTimeMillis - j > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        qp6.a(ghg.class, th);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage(a.GOOGLE_PLAY_STORE_PACKAGE);
                intent.getClass();
                f = intent;
                d = new ahg((byte) 0);
                e = new ni(b2);
            }
        }
        if (Intrinsics.f(b, Boolean.FALSE)) {
            return;
        }
        un8 un8Var = hw2.a;
        xuc xucVarB = avc.b(y8c.b());
        if (xucVarB != null && s620.b() && xucVarB.f && a.compareAndSet(false, true)) {
            Context contextA = y8c.a();
            if (contextA instanceof Application) {
                Application application = (Application) contextA;
                ni niVar = e;
                if (niVar == null) {
                    Intrinsics.l("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(niVar);
                Intent intent2 = f;
                if (intent2 == null) {
                    Intrinsics.l("intent");
                    throw null;
                }
                ahg ahgVar = d;
                if (ahgVar != null) {
                    contextA.bindService(intent2, ahgVar, 1);
                } else {
                    Intrinsics.l("serviceConnection");
                    throw null;
                }
            }
        }
    }
}
