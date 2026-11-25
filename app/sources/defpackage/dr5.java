package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.format.DateUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dr5 implements w5b {
    public static final int[] i = {2, 4, 8, 16, 32, 64, 128, 256};
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;

    public dr5(Context context, byte b) {
        String str;
        PackageInfo packageInfo;
        String networkOperatorName = null;
        switch (b) {
            case 3:
                context.getClass();
                try {
                    PackageManager packageManager = context.getPackageManager();
                    str = (packageManager != null && (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0)) != null) ? packageInfo.versionName : null;
                    break;
                } catch (Exception unused) {
                }
                this.a = str;
                try {
                    Object systemService = context.getSystemService("phone");
                    TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                    if (telephonyManager != null) {
                        networkOperatorName = telephonyManager.getNetworkOperatorName();
                    }
                    break;
                } catch (Exception unused2) {
                }
                this.b = networkOperatorName;
                this.c = "Android";
                String language = Locale.getDefault().getLanguage();
                language.getClass();
                this.d = language;
                this.e = "android " + Build.VERSION.RELEASE;
                String str2 = Build.BRAND;
                str2.getClass();
                this.f = str2;
                String str3 = Build.MANUFACTURER;
                str3.getClass();
                this.g = str3;
                String str4 = Build.MODEL;
                str4.getClass();
                this.h = str4;
                break;
            case 4:
                this.a = context.getApplicationContext();
                this.b = g.a;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.h = new zbg(true, true, true, 4, n1b.RESPECT_PERFORMANCE);
                break;
            default:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                this.a = arrayList2;
                arrayList2.addAll(arrayList);
                gwt gwtVar = new gwt(context, this);
                this.e = gwtVar;
                m2x m2xVar = new m2x(context, this);
                this.d = m2xVar;
                p9w p9wVar = new p9w(context, this);
                this.f = p9wVar;
                iaw iawVar = new iaw(context, this);
                kel kelVar = new kel(context, this);
                this.g = kelVar;
                hcl hclVar = new hcl(context, this);
                this.h = hclVar;
                f2x f2xVar = new f2x(context, this);
                this.c = f2xVar;
                CopyOnWriteArrayList<h33> copyOnWriteArrayList = new CopyOnWriteArrayList(Arrays.asList(gwtVar, m2xVar, p9wVar, iawVar, kelVar, hclVar, f2xVar));
                this.b = copyOnWriteArrayList;
                for (h33 h33Var : copyOnWriteArrayList) {
                    if (h33Var instanceof jel) {
                        jel jelVar = (jel) h33Var;
                        jelVar.j = jelVar.a.getResources().getDimension(R.dimen.mapbox_internalMinSpan24);
                    }
                    if (h33Var instanceof m2x) {
                        m2x m2xVar2 = (m2x) h33Var;
                        m2xVar2.E = m2xVar2.a.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold);
                    }
                    if (h33Var instanceof p9w) {
                        p9w p9wVar2 = (p9w) h33Var;
                        p9wVar2.w = p9wVar2.a.getResources().getDimension(R.dimen.mapbox_defaultShovePixelThreshold);
                        p9wVar2.v = 20.0f;
                    }
                    if (h33Var instanceof iaw) {
                        iaw iawVar2 = (iaw) h33Var;
                        iawVar2.w = iawVar2.a.getResources().getDimension(R.dimen.mapbox_defaultShovePixelThreshold);
                        iawVar2.v = 20.0f;
                    }
                    if (h33Var instanceof kel) {
                        kel kelVar2 = (kel) h33Var;
                        kelVar2.q = kelVar2.a.getResources().getDimension(R.dimen.mapbox_defaultMultiTapMovementThreshold);
                        kelVar2.p = (short) 150;
                    }
                    if (h33Var instanceof gwt) {
                        ((gwt) h33Var).v = 15.3f;
                    }
                }
                break;
        }
    }

    public static void i(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public u1s a() {
        Context context = (Context) this.a;
        gq8 gq8Var = (gq8) this.b;
        xvh xvhVarB = (xvh) this.c;
        if (xvhVarB == null) {
            final byte b = 0;
            xvhVarB = myh.b(new Function0(this) { // from class: ybg
                public final /* synthetic */ dr5 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b2 = b;
                    dr5 dr5Var = this.c;
                    switch (b2) {
                        case 0:
                            return new eyk((Context) dr5Var.a).a();
                        default:
                            return e0t.s.G((Context) dr5Var.a);
                    }
                }
            });
        }
        xvh xvhVarB2 = (xvh) this.d;
        if (xvhVarB2 == null) {
            final byte b2 = 1;
            xvhVarB2 = myh.b(new Function0(this) { // from class: ybg
                public final /* synthetic */ dr5 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b2;
                    dr5 dr5Var = this.c;
                    switch (b3) {
                        case 0:
                            return new eyk((Context) dr5Var.a).a();
                        default:
                            return e0t.s.G((Context) dr5Var.a);
                    }
                }
            });
        }
        xvh xvhVarB3 = (xvh) this.e;
        if (xvhVarB3 == null) {
            xvhVarB3 = myh.b(new bk((byte) 21));
        }
        nxa nxaVar = (nxa) this.f;
        if (nxaVar == null) {
            nxaVar = nxa.b;
        }
        yg5 yg5Var = (yg5) this.g;
        if (yg5Var == null) {
            y9a y9aVar = y9a.b;
            yg5Var = new yg5(y9aVar, y9aVar, y9aVar, y9aVar, y9aVar);
        }
        return new u1s(context, gq8Var, xvhVarB, xvhVarB2, xvhVarB3, nxaVar, yg5Var, (zbg) this.h);
    }

    public void b(boolean z) {
        int i2 = z ? 100 : 0;
        dp00 lz6Var = i2 > 0 ? new lz6(i2) : dp00.a;
        gq8 gq8Var = (gq8) this.b;
        this.b = new gq8(gq8Var.a, gq8Var.b, gq8Var.c, gq8Var.d, lz6Var, gq8Var.f, gq8Var.g, gq8Var.h, gq8Var.i, gq8Var.j, gq8Var.k, gq8Var.l, gq8Var.m, gq8Var.n, gq8Var.o);
    }

    public br5 c(String str, String str2, Date date, HashMap map) throws FirebaseRemoteConfigException {
        Date date2;
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = ((ConfigFetchHttpClient) this.f).b();
            ConfigFetchHttpClient configFetchHttpClient = (ConfigFetchHttpClient) this.f;
            HashMap mapH = h();
            String string = ((yr5) this.g).a.getString("last_fetch_etag", null);
            ic0 ic0Var = (ic0) ((Cfor) this.b).get();
            date2 = date;
            try {
                br5 br5VarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapH, string, map, ic0Var != null ? (Long) ((je50) ((lc0) ic0Var).a.c).d(null, null, true).get("_fot") : null, date2);
                uq5 uq5Var = br5VarFetch.b;
                if (uq5Var != null) {
                    yr5 yr5Var = (yr5) this.g;
                    long j = uq5Var.f;
                    synchronized (yr5Var.b) {
                        yr5Var.a.edit().putLong("last_template_version", j).apply();
                    }
                }
                String str4 = br5VarFetch.c;
                if (str4 != null) {
                    yr5 yr5Var2 = (yr5) this.g;
                    synchronized (yr5Var2.b) {
                        yr5Var2.a.edit().putString("last_fetch_etag", str4).apply();
                    }
                }
                ((yr5) this.g).c(yr5.f, 0);
                return br5VarFetch;
            } catch (FirebaseRemoteConfigServerException e) {
                e = e;
                FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
                int i2 = firebaseRemoteConfigServerException.b;
                yr5 yr5Var3 = (yr5) this.g;
                if (i2 == 429 || i2 == 502 || i2 == 503 || i2 == 504) {
                    int i3 = yr5Var3.a().a + 1;
                    long millis = TimeUnit.MINUTES.toMillis(i[Math.min(i3, 8) - 1]);
                    yr5Var3.c(new Date(date2.getTime() + (millis / 2) + ((long) ((Random) this.d).nextInt((int) millis))), i3);
                }
                xr5 xr5VarA = yr5Var3.a();
                int i4 = firebaseRemoteConfigServerException.b;
                if (xr5VarA.a > 1 || i4 == 429) {
                    xr5VarA.b.getTime();
                    throw new FirebaseRemoteConfigFetchThrottledException();
                }
                if (i4 == 401) {
                    str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
                } else if (i4 == 403) {
                    str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
                } else {
                    if (i4 == 429) {
                        throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                    }
                    if (i4 != 500) {
                        switch (i4) {
                            case 502:
                            case 503:
                            case 504:
                                str3 = "The server is unavailable. Please try again later.";
                                break;
                            default:
                                str3 = "The server returned an unexpected error.";
                                break;
                        }
                    } else {
                        str3 = "There was an internal server error.";
                    }
                }
                throw new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.b, "Fetch failed: ".concat(str3), firebaseRemoteConfigServerException);
            }
        } catch (FirebaseRemoteConfigServerException e2) {
            e = e2;
            date2 = date;
        }
    }

    public Task d(Task task, long j, final HashMap map) {
        Task taskContinueWithTask;
        Executor executor = (Executor) this.c;
        n3d n3dVar = (n3d) this.a;
        yr5 yr5Var = (yr5) this.g;
        final Date date = new Date(System.currentTimeMillis());
        byte b = 2;
        if (task.isSuccessful()) {
            Date date2 = new Date(yr5Var.a.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(yr5.e) ? false : date.before(new Date(TimeUnit.SECONDS.toMillis(j) + date2.getTime()))) {
                return Tasks.d(new br5(2, null, null));
            }
        }
        Date date3 = yr5Var.a().b;
        Date date4 = date.before(date3) ? date3 : null;
        if (date4 != null) {
            String str = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime((date4.getTime() - date.getTime()) / 1000);
            date4.getTime();
            taskContinueWithTask = Tasks.c(new FirebaseRemoteConfigFetchThrottledException(str));
        } else {
            m3d m3dVar = (m3d) n3dVar;
            final w470 w470VarC = m3dVar.c();
            final w470 w470VarD = m3dVar.d();
            taskContinueWithTask = Tasks.f(w470VarC, w470VarD).continueWithTask(executor, new wk6() { // from class: ar5
                @Override // defpackage.wk6
                public final Object l(Task task2) {
                    dr5 dr5Var = this.b;
                    Date date5 = date;
                    HashMap map2 = map;
                    Task task3 = w470VarC;
                    if (!task3.isSuccessful()) {
                        return Tasks.c(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task3.getException()));
                    }
                    Task task4 = w470VarD;
                    if (!task4.isSuccessful()) {
                        return Tasks.c(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task4.getException()));
                    }
                    try {
                        br5 br5VarC = dr5Var.c((String) task3.getResult(), ((rt2) task4.getResult()).a, date5, map2);
                        return br5VarC.a != 0 ? Tasks.d(br5VarC) : ((rq5) dr5Var.e).d(br5VarC.b).onSuccessTask((Executor) dr5Var.c, new e42(br5VarC, (byte) 4));
                    } catch (FirebaseRemoteConfigException e) {
                        return Tasks.c(e);
                    }
                }
            });
        }
        return taskContinueWithTask.continueWithTask(executor, new tg5(this, date, b));
    }

    public Task e(cr5 cr5Var, int i2) {
        HashMap map = new HashMap((Map) this.h);
        map.put("X-Firebase-RC-Fetch-Type", cr5Var.b + "/" + i2);
        return ((rq5) this.e).b().continueWithTask((Executor) this.c, new e30((Object) this, (Object) map, (byte) 8));
    }

    public tuv f(evv evvVar) throws Throwable {
        tuv tuvVar = null;
        try {
            if (!evv.SKIP_CACHE_LOOKUP.equals(evvVar)) {
                JSONObject jSONObjectX = ((s0f) this.d).x();
                if (jSONObjectX != null) {
                    tuv tuvVarC = ((c6j) this.c).C(jSONObjectX);
                    i("Loaded cached settings: ", jSONObjectX);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (evv.IGNORE_CACHE_EXPIRATION.equals(evvVar) || tuvVarC.c >= jCurrentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return tuvVarC;
                        } catch (Exception e) {
                            tuvVar = tuvVarC;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return tuvVar;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public tuv g() {
        return (tuv) ((AtomicReference) this.g).get();
    }

    @Override // defpackage.w5b
    public v5b getUser() {
        String str = (String) this.a;
        String str2 = (String) this.c;
        return new v5b(null, null, null, null, null, null, (String) this.d, str2, str, (String) this.e, (String) this.g, (String) this.f, (String) this.h, (String) this.b, null, null, null, null);
    }

    public HashMap h() {
        HashMap map = new HashMap();
        ic0 ic0Var = (ic0) ((Cfor) this.b).get();
        if (ic0Var != null) {
            for (Map.Entry entry : ((je50) ((lc0) ic0Var).a.c).d(null, null, false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    public dr5(Context context, nvv nvvVar, qyx qyxVar, c6j c6jVar, s0f s0fVar, pq8 pq8Var, c78 c78Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new hey());
        this.a = context;
        this.b = nvvVar;
        this.c = c6jVar;
        this.d = s0fVar;
        this.e = pq8Var;
        this.f = c78Var;
        atomicReference.set(ug5.h(qyxVar));
    }

    public /* synthetic */ dr5(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = serializable;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.h = obj7;
    }

    public dr5(u1s u1sVar) {
        this.a = u1sVar.a.getApplicationContext();
        this.b = u1sVar.b;
        this.c = u1sVar.c;
        this.d = u1sVar.d;
        this.e = u1sVar.e;
        this.f = u1sVar.f;
        this.g = u1sVar.g;
        this.h = u1sVar.h;
    }

    public dr5(Context context, kt5 kt5Var, i930 i930Var, wbr wbrVar, WorkDatabase workDatabase, t930 t930Var, ArrayList arrayList) {
        this.h = new c9j((byte) 22);
        this.a = context.getApplicationContext();
        this.c = i930Var;
        this.b = wbrVar;
        this.d = kt5Var;
        this.e = workDatabase;
        this.f = t930Var;
        this.g = arrayList;
    }
}
