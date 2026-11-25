package co.datadome.sdk;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import defpackage.a6e;
import defpackage.el30;
import defpackage.ftg;
import defpackage.ik30;
import defpackage.k530;
import defpackage.kbt;
import defpackage.n;
import defpackage.n1s;
import defpackage.n6t;
import defpackage.nm30;
import defpackage.ol30;
import defpackage.qi30;
import defpackage.rj30;
import defpackage.sl30;
import defpackage.u;
import defpackage.vkf;
import defpackage.w030;
import defpackage.wl30;
import defpackage.xv3;
import defpackage.y83;
import defpackage.yl30;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static String w = "";
    public static final ConditionVariable x = new ConditionVariable();
    public static final AtomicBoolean y = new AtomicBoolean(false);
    public static final List z = Collections.synchronizedList(new ArrayList());
    public Boolean a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public String e;
    public Boolean f;
    public DataDomeSDK.BackBehaviour g;
    public WeakReference h;
    public final WeakReference i;
    public String j;
    public String k;
    public DataDomeSDKListener l;
    public DataDomeSDKManualIntegrationListener m;
    public final AtomicBoolean n;
    public volatile boolean o;
    public boolean p;
    public String q;
    public ol30 r;
    public final ArrayList s;
    public final ExecutorService t;
    public w030 u;
    public c v;

    public d() {
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        this.b = bool;
        this.c = bool;
        this.d = bool;
        this.f = bool;
        this.g = DataDomeSDK.BackBehaviour.GO_BACKGROUND;
        this.h = new WeakReference(null);
        this.i = new WeakReference(this);
        this.k = "";
        new ArrayList();
        this.n = new AtomicBoolean(false);
        this.o = false;
        this.p = false;
        this.q = null;
        this.r = ol30.a;
        this.s = new ArrayList();
        this.t = Executors.newSingleThreadExecutor();
    }

    public static DataDomeSDK.ResponseType b(int i) {
        int i2 = i & 255;
        if (i2 == 1) {
            return DataDomeSDK.ResponseType.BLOCK;
        }
        if (i2 == 2) {
            return DataDomeSDK.ResponseType.HARD_BLOCK;
        }
        if (i2 != 3) {
            return i2 != 4 ? DataDomeSDK.ResponseType.TRAP : DataDomeSDK.ResponseType.REDIRECT;
        }
        return DataDomeSDK.ResponseType.DEVICE_CHECK;
    }

    public static Boolean c(kbt kbtVar) {
        if (kbtVar.e != 302) {
            return Boolean.FALSE;
        }
        String strF = kbtVar.g.f("location");
        if (strF == null) {
            strF = null;
        }
        return (strF == null || strF.isEmpty()) ? Boolean.FALSE : Boolean.valueOf(strF.toLowerCase(Locale.ROOT).contains("dduser-challenge"));
    }

    public static void i(Boolean bool) {
        rj30.a.set(bool.booleanValue());
    }

    public static Boolean isHandlingResponseInProgress() {
        return Boolean.valueOf(y.get());
    }

    public static Boolean l(int i) {
        DataDomeSDK.ResponseType responseTypeB = b(i);
        DataDomeSDK.ResponseType responseType = DataDomeSDK.ResponseType.DEVICE_CHECK;
        if (!responseTypeB.equals(responseType)) {
            return Boolean.FALSE;
        }
        rj30.a("Response type " + responseType);
        return Boolean.valueOf(((i >> 8) & 1) == 1);
    }

    public static String m(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()).equalsIgnoreCase("X-DD-B") || ((String) entry.getKey()).equalsIgnoreCase("X-SF-CC-X-dd-b")) {
                return (String) entry.getValue();
            }
        }
        return null;
    }

    public static void resetHandlingResponseInProgress() {
        y.set(false);
    }

    public final kbt a(kbt kbtVar, Map map, String str, xv3 xv3Var) {
        logEvent(DataDomeSDK.Events.RESPONSE_VALIDATION.getEvent("sdk"));
        boolean zBooleanValue = c(kbtVar).booleanValue();
        this.p = zBooleanValue;
        if (zBooleanValue && !this.f.booleanValue()) {
            Log.e("DataDome", "bypassDataDomeAcceptHeader argument is not enabled is datadome sdk instance");
        }
        this.r = ol30.a;
        if (!n(map).booleanValue() && !this.p) {
            DataDomeSDKListener dataDomeSDKListener = this.l;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onDataDomeResponse(kbtVar.e, str);
            }
            r();
            return kbtVar;
        }
        Log.i("DataDome", "Blocked request by DataDome");
        n1s n1sVar = (n1s) xv3Var;
        OkHttpClient okHttpClient = n1sVar.b;
        n6t n6tVar = n1sVar.c;
        n1s n1sVar2 = new n1s(okHttpClient, n6tVar, n1sVar.d);
        nm30 nm30Var = new nm30(n1sVar2, map, str);
        try {
            Log.i("DataDome", "Validating the response");
            this.o = false;
            if (!y.compareAndSet(false, true)) {
                Log.i("DataDome", "Validating another response already");
                x.block();
            } else if (this.p) {
                f(kbtVar, map);
            } else {
                g(kbtVar, nm30Var);
            }
            if (!this.d.booleanValue()) {
                return kbtVar;
            }
            kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(n1sVar2);
            rj30.a("Retried failed request " + n6tVar.a + " finished with code: " + kbtVarExecute.e);
            return kbtVarExecute;
        } catch (Exception e) {
            Log.e("DataDome", "Response Handling", e);
            y.set(false);
            return kbtVar;
        }
    }

    public final Boolean d(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            if (((String) entry.getKey()).equalsIgnoreCase(HttpHeaders.Names.SET_COOKIE)) {
                String str2 = (String) entry.getValue();
                if (DataDomeUtils.isValidCookie(str2).booleanValue()) {
                    j(str2);
                    String str3 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str)) {
                        Boolean boolIsValidCookie = DataDomeUtils.isValidCookie(str3);
                        boolIsValidCookie.getClass();
                        if (boolIsValidCookie.booleanValue()) {
                            try {
                                CookieManager.getInstance().setCookie(str, str3);
                            } catch (Exception e) {
                                Log.e("DataDome", "Failed to sync cookie to WebView:", e);
                            }
                        }
                    }
                }
            }
        }
        this.r = ol30.b;
        r();
        return Boolean.valueOf(!DataDomeUtils.isNullOrEmpty(m(map)).booleanValue());
    }

    public final Map e(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        ArrayList arrayList = new ArrayList();
        if (map.get(HttpHeaders.Names.COOKIE) != null) {
            arrayList.add((String) map.get(HttpHeaders.Names.COOKIE));
        }
        String strA = DataDomeUtils.a(p(), arrayList);
        if (!strA.equals("datadome=")) {
            map.put(HttpHeaders.Names.COOKIE, strA);
        }
        return map;
    }

    public final void f(kbt kbtVar, Map map) {
        ArrayList arrayList;
        Log.i("DataDome", "Handling Salesforce blocked response");
        DataDomeSDKListener dataDomeSDKListener = this.l;
        if (dataDomeSDKListener != null) {
            dataDomeSDKListener.onHangOnRequest(kbtVar.e);
        }
        kbtVar.getClass();
        vkf vkfVar = kbtVar.g;
        n6t n6tVar = kbtVar.b;
        String strF = vkfVar.f("location");
        if (strF == null) {
            strF = null;
        }
        DataDomeSDKListener dataDomeSDKListener2 = this.l;
        if (strF == null) {
            if (dataDomeSDKListener2 != null) {
                dataDomeSDKListener2.onError(504, "Challenge URL not found");
                return;
            }
            return;
        }
        if (dataDomeSDKListener2 != null) {
            dataDomeSDKListener2.willDisplayCaptcha();
        }
        StringBuilder sbU = u.u("Retrieved challenge URL: ", strF, "\nFor request ");
        sbU.append(n6tVar.a);
        rj30.a(sbU.toString());
        Iterator it = vkfVar.q("set-cookie").iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.s;
            if (!zHasNext) {
                break;
            } else {
                arrayList.add(((String) it.next()).split(";")[0]);
            }
        }
        String str = (String) map.get("dwsid");
        if (!TextUtils.isEmpty(str)) {
            arrayList.add("dwsid=" + str);
        }
        k(strF, n6tVar.a.i, null, n6tVar.c.f("User-Agent"));
        ConditionVariable conditionVariable = x;
        conditionVariable.close();
        conditionVariable.block();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: JSONException -> 0x0062, TryCatch #0 {JSONException -> 0x0062, blocks: (B:5:0x0016, B:9:0x003f, B:12:0x0046, B:14:0x004e, B:16:0x005c, B:20:0x0073, B:22:0x007d, B:24:0x0090, B:25:0x0093, B:27:0x00ad, B:29:0x00b1, B:19:0x0064), top: B:35:0x0016 }] */
    public final void g(kbt kbtVar, nm30 nm30Var) {
        Log.i("DataDome", "Handling the blocked response");
        DataDomeSDKListener dataDomeSDKListener = this.l;
        if (dataDomeSDKListener != null) {
            dataDomeSDKListener.onHangOnRequest(kbtVar.e);
        }
        try {
            StringBuilder sb = new StringBuilder("Blocked response: ");
            String string = nm30Var.c;
            sb.append(string);
            sb.append("\nFor request ");
            n6t n6tVar = kbtVar.b;
            vkf vkfVar = kbtVar.g;
            sb.append(n6tVar.a);
            rj30.a(sb.toString());
            String strF = vkfVar.f("Content-type");
            if (strF == null) {
                strF = null;
            }
            if (strF == null) {
                this.c = Boolean.FALSE;
                string = new JSONObject(string).getString(RtspHeaders.Values.URL);
            } else {
                String strF2 = vkfVar.f("Content-type");
                if (strF2 == null) {
                    strF2 = null;
                }
                if (strF2.contains("text/html")) {
                    this.c = Boolean.TRUE;
                    String strQ = q();
                    if (!strQ.isEmpty()) {
                        this.s.add(strQ);
                    }
                } else {
                    this.c = Boolean.FALSE;
                    string = new JSONObject(string).getString(RtspHeaders.Values.URL);
                }
            }
            if (DataDomeUtils.isNullOrEmpty(string).booleanValue()) {
                DataDomeSDKListener dataDomeSDKListener2 = this.l;
                if (dataDomeSDKListener2 != null) {
                    dataDomeSDKListener2.onError(504, "Challenge URL not found");
                    return;
                }
                return;
            }
            rj30.a("Challenge content: " + string);
            DataDomeSDKListener dataDomeSDKListener3 = this.l;
            if (dataDomeSDKListener3 != null) {
                dataDomeSDKListener3.willDisplayCaptcha();
            }
            n6t n6tVar2 = kbtVar.b;
            k(string, n6tVar2.a.i, null, n6tVar2.c.f("User-Agent"));
            ConditionVariable conditionVariable = x;
            conditionVariable.close();
            conditionVariable.block();
        } catch (JSONException e) {
            Log.e("DataDome", "Blocked Response Handling", e);
            DataDomeSDKListener dataDomeSDKListener4 = this.l;
            if (dataDomeSDKListener4 != null) {
                dataDomeSDKListener4.onError(503, "Problem parsing json");
            }
        }
    }

    public List<DataDomeEvent> getCurrentEvents() {
        return z;
    }

    public final void h(Application application, String str, String str2, DataDomeConfiguration dataDomeConfiguration) throws PackageManager.NameNotFoundException {
        this.h = new WeakReference(application);
        w = str;
        this.k = str2;
        if (!DataDomeUtils.isValidParameter(str).booleanValue()) {
            k530.j("[DataDome] Missing DataDome client key.");
            return;
        }
        if (!DataDomeUtils.isValidParameter(this.k).booleanValue()) {
            Log.e("DataDome", "Empty application version name.");
        }
        if (application != null) {
            AtomicBoolean atomicBoolean = qi30.a;
            synchronized (qi30.class) {
                try {
                    if (!qi30.b) {
                        qi30.b = true;
                        n nVar = new n((byte) 19);
                        try {
                            if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                                nVar.run();
                            } else {
                                new Handler(Looper.getMainLooper()).post(nVar);
                            }
                        } catch (Throwable unused) {
                            qi30.a.set(true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedHashMap linkedHashMap = yl30.a;
            ApplicationInfo applicationInfo = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128);
            applicationInfo.getClass();
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                for (wl30 wl30Var : wl30.values()) {
                    yl30.a.put(wl30Var, Boolean.valueOf(bundle.getBoolean(wl30Var.b(), false)));
                }
            }
            SharedPreferences sharedPreferences = application.getSharedPreferences("PREF_SIGNAL", 0);
            this.u = new w030(sharedPreferences);
            int i = sharedPreferences.getInt("launch_count", 0);
            int i2 = i != Integer.MAX_VALUE ? i + 1 : 0;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            editorEdit.putInt("launch_count", i2);
            editorEdit.apply();
        }
        if (dataDomeConfiguration != null) {
            this.j = dataDomeConfiguration.getOrigin().toString();
            r();
        }
    }

    public final void j(String str) {
        Application application = (Application) this.h.get();
        if (application == null || application.getBaseContext() == null) {
            Log.e("DataDome", "Failed to set a cookie value for DataDome due to an unexpected null application context. A non-null application instance must be provided when the SDK is initialized.");
            return;
        }
        ik30 ik30VarA = ik30.a(application, w);
        if (!str.startsWith("datadome=")) {
            str = "datadome=".concat(str);
        }
        ik30VarA.c(str);
    }

    public final void k(String str, String str2, Integer num, String str3) {
        d dVar;
        Exception exc;
        try {
            if (this.n.compareAndSet(false, true)) {
                dVar = this;
                try {
                    new Handler(Looper.getMainLooper()).post(new y83(dVar, str, str2, num, str3));
                    return;
                } catch (Exception e) {
                    e = e;
                }
            } else {
                try {
                    Log.i("DataDome", "Challenge already displayed");
                    return;
                } catch (Exception e2) {
                    exc = e2;
                    dVar = this;
                }
            }
        } catch (Exception e3) {
            e = e3;
            dVar = this;
        }
        exc = e;
        Log.e("DataDome", "Load challenge View", exc);
        DataDomeSDKListener dataDomeSDKListener = dVar.l;
        if (dataDomeSDKListener != null) {
            dataDomeSDKListener.onError(505, "Can't start challenge web view");
        }
    }

    public void logEvent(DataDomeEvent dataDomeEvent) {
        List list = z;
        if (list.size() < 80) {
            try {
                list.add(dataDomeEvent);
            } catch (Exception unused) {
            }
        }
    }

    public final Boolean n(Map map) {
        String strM = m(map);
        rj30.a("X-DD-B header: " + strM);
        if (strM != null) {
            try {
                int i = Integer.parseInt(strM);
                DataDomeSDK.ResponseType responseTypeB = b(i);
                this.b = Boolean.valueOf(responseTypeB == DataDomeSDK.ResponseType.HARD_BLOCK);
                if (responseTypeB == DataDomeSDK.ResponseType.DEVICE_CHECK && l(i).booleanValue()) {
                    this.a = Boolean.TRUE;
                    rj30.a("Receiving a fast mode device check response");
                }
            } catch (Exception e) {
                Log.e("DataDome", "Failed to convert x-dd-b header to integer " + e.getLocalizedMessage());
            }
        }
        return Boolean.valueOf(!DataDomeUtils.isNullOrEmpty(strM).booleanValue());
    }

    public final void o() {
        ik30 ik30VarA = ik30.a((Context) this.h.get(), w);
        ik30VarA.a.edit().remove("PREF_COOKIES").apply();
        ik30VarA.b = "";
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
        Log.w("DataDome", "Please avoid using this method in production. Deleting the DataDome cookie can lead to unwanted response page display!\nCalled from " + stackTraceElement.getFileName() + " by method: " + stackTraceElement.getMethodName() + " at line: " + stackTraceElement.getLineNumber());
    }

    public final String p() {
        return DataDomeUtils.e(q());
    }

    public final String q() {
        Application application = (Application) this.h.get();
        if (application != null && application.getBaseContext() != null) {
            String strD = ik30.a(application, w).d();
            return (strD == null || !strD.startsWith("datadome=")) ? "" : strD;
        }
        if (this.l != null) {
            logEvent(DataDomeSDK.Events.NULL_CONTEXT.getEvent("sdk"));
            this.l.onError(504, "Empty application context.");
        }
        return "";
    }

    public final void r() {
        el30 el30VarA = el30.a();
        if (((AtomicBoolean) el30VarA.d).get()) {
            return;
        }
        Date date = (Date) el30VarA.c;
        List list = z;
        if (date == null || (new Date().getTime() - ((Date) el30VarA.c).getTime() > el30VarA.b && list.size() >= 5)) {
            ((AtomicBoolean) el30.a().d).set(true);
            boolean z2 = false;
            this.t.execute(new a6e(this, new sl30(this.l, this.h, new ftg(p(), w, this.k, this.j, this.e, list), this.r, this.u), z2, (byte) 14));
        }
    }
}
