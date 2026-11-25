package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;
import co.datadome.sdk.d;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.userleap.internal.data.SdkConfig;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ byte b;

    public /* synthetic */ n(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a9 A[Catch: all -> 0x016a, Exception -> 0x01ca, TryCatch #19 {Exception -> 0x01ca, all -> 0x016a, blocks: (B:72:0x014d, B:74:0x015d, B:77:0x0164, B:81:0x0171, B:83:0x017f, B:85:0x0185, B:101:0x01c0, B:96:0x019f, B:97:0x01a2, B:100:0x01a9, B:80:0x016c), top: B:272:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a2 A[Catch: all -> 0x016a, Exception -> 0x01ca, TryCatch #19 {Exception -> 0x01ca, all -> 0x016a, blocks: (B:72:0x014d, B:74:0x015d, B:77:0x0164, B:81:0x0171, B:83:0x017f, B:85:0x0185, B:101:0x01c0, B:96:0x019f, B:97:0x01a2, B:100:0x01a9, B:80:0x016c), top: B:272:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
    @Override // java.lang.Runnable
    public final void run() {
        ghg ghgVar;
        Class clsB;
        String str;
        boolean z = true;
        uy2 uy2Var = null;
        arrayListA = null;
        arrayListA = null;
        ArrayList arrayListA = null;
        ArrayList arrayListA2 = null;
        uy2Var = null;
        uy2Var = null;
        int i = 0;
        switch (this.b) {
            case 0:
                if (qp6.a.contains(o.class)) {
                    return;
                }
                try {
                    Object systemService = y8c.a().getSystemService(ggz.ACTIVITY);
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                    }
                    o.a((ActivityManager) systemService);
                    return;
                } catch (Exception unused) {
                    return;
                } catch (Throwable th) {
                    qp6.a(o.class, th);
                    return;
                }
            case 1:
                if (oi.f == null) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(y8c.a());
                    long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
                    long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
                    String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
                    if (j != 0 && j2 != 0 && string != null) {
                        uy2 uy2Var2 = new uy2(Long.valueOf(j), Long.valueOf(j2));
                        uy2Var2.a = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(y8c.a());
                        uy2Var2.f = defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") ? new evt(defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false)) : null;
                        uy2Var2.e = Long.valueOf(System.currentTimeMillis());
                        UUID uuidFromString = UUID.fromString(string);
                        uuidFromString.getClass();
                        uy2Var2.d = uuidFromString;
                        uy2Var = uy2Var2;
                    }
                    oi.f = uy2Var;
                    return;
                }
                return;
            case 2:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 3:
                q01.a();
                return;
            case 4:
                ygl yglVar = a41.o2;
                synchronized (yglVar) {
                    try {
                        int i3 = Build.VERSION.SDK_INT;
                        Object[] objArr = yglVar.a;
                        int i4 = yglVar.b;
                        if (i3 < 30) {
                            while (i < i4) {
                                a41 a41Var = (a41) objArr[i];
                                boolean showLayoutBounds = a41Var.getShowLayoutBounds();
                                Class cls = a41.l2;
                                a41Var.setShowLayoutBounds(o41.A());
                                if (showLayoutBounds != a41Var.getShowLayoutBounds()) {
                                    a41Var.post(new j31(a41Var, (byte) 2));
                                }
                                i++;
                            }
                        } else {
                            while (i < i4) {
                                a41 a41Var2 = (a41) objArr[i];
                                a41Var2.post(new j31(a41Var2, (byte) 3));
                                i++;
                            }
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 5:
                if (qp6.a.contains(fn1.class)) {
                    return;
                }
                try {
                    gn1.R(fn1.a);
                    fn1.a = new an1((byte) 0);
                    return;
                } catch (Throwable th3) {
                    qp6.a(fn1.class, th3);
                    return;
                }
            case 6:
                return;
            case 7:
                Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                return;
            case 8:
                DefaultInAppMessageViewWrapper.m75addDismissRunnable$lambda6();
                return;
            case 9:
                return;
            case 10:
                Context contextA = y8c.a();
                ghg ghgVar2 = ghg.a;
                ArrayList arrayListF = ghg.f(contextA, bhg.g);
                if (arrayListF.isEmpty()) {
                    Object obj = bhg.g;
                    if (!qp6.a.contains(ghg.class)) {
                        try {
                            arrayListA2 = (obj != null && (clsB = (ghgVar = ghg.a).b(contextA, "com.android.vending.billing.IInAppBillingService")) != null && ghgVar.c(clsB, "getPurchaseHistory") != null) ? ghgVar.a(ghgVar.d(contextA, obj)) : new ArrayList();
                        } catch (Throwable th4) {
                            qp6.a(ghg.class, th4);
                        }
                    }
                    arrayListF = arrayListA2;
                    break;
                }
                bhg.a(contextA, arrayListF, false);
                return;
            case 11:
                Context contextA2 = y8c.a();
                ghg ghgVar3 = ghg.a;
                bhg.a(contextA2, ghg.f(contextA2, bhg.g), false);
                Object obj2 = bhg.g;
                if (!qp6.a.contains(ghg.class)) {
                    try {
                        ghg ghgVar4 = ghg.a;
                        arrayListA = ghgVar4.a(ghgVar4.e(contextA2, obj2, "subs"));
                    } catch (Throwable th5) {
                        qp6.a(ghg.class, th5);
                    }
                    break;
                }
                bhg.a(contextA2, arrayListA, true);
                return;
            case 12:
                if (qp6.a.contains(chg.class)) {
                    return;
                }
                try {
                    chg.c.E();
                    return;
                } catch (Throwable th6) {
                    qp6.a(chg.class, th6);
                    return;
                }
            case 13:
                if (qp6.a.contains(chg.class)) {
                    return;
                }
                try {
                    chg.c.E();
                    return;
                } catch (Throwable th7) {
                    qp6.a(chg.class, th7);
                    return;
                }
            case 14:
                Set set = qp6.a;
                if (set.contains(s2l.class)) {
                    return;
                }
                try {
                    fc2 fc2VarL = k4q.L(y8c.a());
                    if (fc2VarL == null || !fc2VarL.e) {
                        s2l s2lVar = s2l.b;
                        if (!set.contains(s2lVar)) {
                            try {
                                avc avcVar = avc.a;
                                xuc xucVarF = avc.f(y8c.b(), false);
                                if (xucVarF != null && (str = xucVarF.j) != null) {
                                    try {
                                        z2l.a().clear();
                                        lwi.Q(new JSONObject(str));
                                        break;
                                    } catch (JSONException unused2) {
                                    }
                                }
                            } catch (Throwable th8) {
                                qp6.a(s2lVar, th8);
                            }
                        }
                        s2l.c = true;
                        return;
                    }
                    return;
                } catch (Throwable th9) {
                    qp6.a(s2l.class, th9);
                    return;
                }
            case 15:
                b7l b7lVar = b7l.a;
                Set set2 = qp6.a;
                if (set2.contains(b7l.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
                    String string2 = sharedPreferences.getString("models", null);
                    JSONObject jSONObject = (string2 == null || string2.length() == 0) ? new JSONObject() : new JSONObject(string2);
                    long j3 = sharedPreferences.getLong("model_request_timestamp", 0L);
                    ehc ehcVar = ehc.a;
                    if (!ehc.b(bhc.ModelRequest) || jSONObject.length() == 0 || set2.contains(b7lVar) || j3 == 0) {
                        jSONObject = b7lVar.d();
                        if (jSONObject == null) {
                            return;
                        } else {
                            sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                        }
                    } else {
                        try {
                            if (System.currentTimeMillis() - j3 >= 259200000) {
                                jSONObject = b7lVar.d();
                                if (jSONObject == null) {
                                    return;
                                } else {
                                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                                }
                            }
                        } catch (Throwable th10) {
                            qp6.a(b7lVar, th10);
                        }
                    }
                    b7lVar.a(jSONObject);
                    b7lVar.c();
                    return;
                } catch (Exception unused3) {
                    return;
                } catch (Throwable th11) {
                    qp6.a(b7l.class, th11);
                    return;
                }
            case 16:
                if (qp6.a.contains(b7l.class)) {
                    return;
                }
                try {
                    apx.a();
                    return;
                } catch (Throwable th12) {
                    qp6.a(b7l.class, th12);
                    return;
                }
            case 17:
                Set set3 = qp6.a;
                if (set3.contains(b7l.class)) {
                    return;
                }
                try {
                    if (!set3.contains(evg.class)) {
                        try {
                            evg.c = true;
                            AtomicBoolean atomicBoolean = vuc.a;
                            evg.d = vuc.b("FBSDKFeatureIntegritySample", y8c.b(), false);
                        } catch (Throwable th13) {
                            qp6.a(evg.class, th13);
                        }
                        break;
                    }
                    return;
                } catch (Throwable th14) {
                    qp6.a(b7l.class, th14);
                    return;
                }
            case 18:
                if (qp6.a.contains(apx.class)) {
                    return;
                }
                try {
                    AtomicBoolean atomicBoolean2 = apx.b;
                    if (atomicBoolean2.get()) {
                        return;
                    }
                    atomicBoolean2.set(true);
                    apx.a.b();
                    return;
                } catch (Throwable th15) {
                    qp6.a(apx.class, th15);
                    return;
                }
            case 19:
                try {
                    var.j.g.a(new mh30());
                    return;
                } catch (Throwable th16) {
                    qi30.a.set(true);
                    Log.w("DataDome", "ProcessLifecycleOwner unavailable; assuming foreground", th16);
                    return;
                }
            case 20:
                d.x.open();
                return;
            case 21:
                pi30 pi30Var = pi30.b;
                if (pi30.m() != null) {
                    SdkConfig.Companion.getClass();
                    if (SdkConfig._isReady) {
                        si30 si30Var = si30.a;
                        si30.c("resetWebView: SDK is ready, no action needed", null, 0, 6);
                    } else {
                        si30 si30Var2 = si30.a;
                        si30.c("resetWebView: SDK not ready, triggering WebView rebuild", null, 0, 6);
                        zk30.b.y();
                    }
                    z = false;
                }
                zk30.m = z;
                return;
            case 22:
                zk30.b.y();
                return;
            case 23:
                si30 si30Var3 = si30.a;
                si30.c(d6e.B("Resuming ", tos.a.b(nl30.class).A(), " after reattachment"), null, 0, 6);
                zk30.b.getClass();
                zk30.u().onResume();
                zk30.u().resumeTimers();
                zk30.u().setVisibility(0);
                zk30.u().requestLayout();
                zk30.u().invalidate();
                return;
            case 24:
                if (zk30.w) {
                    si30 si30Var4 = si30.a;
                    si30.c("Config change window still open after 10000ms - re-enabling WebView cleanup (survey restoration state left untouched)", ezw.WARNING, 0, 4);
                    zk30.b.getClass();
                    zk30.o();
                    return;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (zk30.R) {
                    zk30.b.y();
                    return;
                }
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zk30.b.y();
                return;
            default:
                zk30.b.getClass();
                zk30.o();
                si30 si30Var5 = si30.a;
                si30.c("Config change handling complete", null, 0, 6);
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }
}
