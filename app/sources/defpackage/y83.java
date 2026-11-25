package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import co.datadome.sdk.ChallengeActivity;
import co.datadome.sdk.DataDomeSDK;
import co.datadome.sdk.DataDomeSDKManualIntegrationListener;
import co.datadome.sdk.DataDomeUtils;
import co.datadome.sdk.c;
import co.datadome.sdk.d;
import co.datadome.sdk.internal.SDKTestingMode;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageFullViewFactory;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapSnapshotOptions;
import com.mapbox.maps.SnapshotOverlayOptions;
import com.mapbox.maps.Snapshotter;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y83 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y83(DataDomeSDK.Builder builder, Integer num, Map map, String str, URL url) {
        this.b = (byte) 3;
        this.c = builder;
        this.d = num;
        this.f = map;
        this.e = str;
        this.g = url;
    }

    @Override // java.lang.Runnable
    public final void run() {
        shl shlVarC;
        Throwable th;
        boolean z = false;
        switch (this.b) {
            case 0:
                ioy ioyVar = (ioy) this.c;
                huh huhVar = (huh) this.d;
                String str = (String) this.e;
                j39 j39Var = (j39) this.f;
                fqd fqdVar = (fqd) this.g;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    wpw wpwVarH = cqw.h();
                    shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
                    if (shlVar == null || (shlVarC = shlVar.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        wpw wpwVarJ = shlVarC.j();
                        try {
                            ioy ioyVarE = koy.e(ioyVar, huhVar);
                            y9a y9aVar = y9a.b;
                            u71 u71Var = new u71(str, ioyVarE, y9aVar, y9aVar, fqdVar, j39Var);
                            u71Var.c();
                            u71Var.d();
                            Unit unit = Unit.a;
                            wpw.q(wpwVarJ);
                            shlVarC.w().A();
                            shlVarC.c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th2) {
                            wpw.q(wpwVarJ);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            shlVarC.c();
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    Trace.endSection();
                    throw th5;
                }
            case 1:
                se5 se5Var = (se5) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                AtomicReference atomicReference = (AtomicReference) this.e;
                AtomicInteger atomicInteger = (AtomicInteger) this.f;
                se5 se5Var2 = (se5) this.g;
                synchronized (se5Var.d) {
                    try {
                        Boolean bool = se5Var.a;
                        if (bool != null && bool.booleanValue()) {
                            z = true;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                if (!z) {
                    atomicBoolean.set(true);
                    synchronized (se5Var.d) {
                        th = se5Var.b;
                        break;
                    }
                    if (th != null) {
                        while (!atomicReference.compareAndSet(null, th) && atomicReference.get() == null) {
                        }
                    }
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    if (atomicBoolean.get()) {
                        se5Var2.a((Throwable) atomicReference.get());
                        return;
                    } else {
                        se5Var2.d();
                        return;
                    }
                }
                return;
            case 2:
                ou6 ou6Var = (ou6) this.c;
                MapSnapshotOptions mapSnapshotOptions = (MapSnapshotOptions) this.d;
                String str2 = (String) this.e;
                Point point = (Point) this.f;
                uk8 uk8Var = (uk8) this.g;
                Context context = ou6Var.a;
                mapSnapshotOptions.getClass();
                Snapshotter snapshotter = new Snapshotter(context, mapSnapshotOptions, new SnapshotOverlayOptions(false, false));
                snapshotter.setStyleUri(str2);
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(10.0d)).center(point).build();
                cameraOptionsBuild.getClass();
                snapshotter.setCamera(cameraOptionsBuild);
                snapshotter.start(null, uk8Var);
                return;
            case 3:
                DataDomeSDK.Builder builder = (DataDomeSDK.Builder) this.c;
                Integer num = (Integer) this.d;
                Map map = (Map) this.f;
                String string = (String) this.e;
                URL url = (URL) this.g;
                int i = DataDomeSDK.Builder.C;
                String string2 = url.toString();
                AtomicBoolean atomicBoolean2 = d.y;
                if (DataDomeUtils.isNullOrEmpty(string2).booleanValue() || !(string2.startsWith("https://") || string2.startsWith("http://"))) {
                    k530.l("Domain must not be empty in handleResponse method, and must start with Http protocol");
                    return;
                }
                d.m(map);
                if (!builder.n(map).booleanValue()) {
                    DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener = builder.m;
                    if (dataDomeSDKManualIntegrationListener != null) {
                        dataDomeSDKManualIntegrationListener.onDismiss();
                    }
                    builder.r();
                    return;
                }
                if (!qi30.a.get()) {
                    Log.i("DataDome", "Blocked response while app in background (manual), skipping challenge.");
                    return;
                }
                Log.i("DataDome", "Blocked request by DataDome");
                try {
                    DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener2 = builder.m;
                    if (dataDomeSDKManualIntegrationListener2 != null) {
                        dataDomeSDKManualIntegrationListener2.onRequestInProgress(num);
                    }
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            String strB = DataDomeUtils.b(map);
                            if (strB == null || !strB.contains("text/html")) {
                                builder.c = Boolean.FALSE;
                                string = new JSONObject(string).getString(RtspHeaders.Values.URL);
                            } else {
                                builder.c = Boolean.TRUE;
                                String strQ = builder.q();
                                if (!strQ.isEmpty()) {
                                    builder.s.add(strQ);
                                }
                            }
                            boolean zBooleanValue = DataDomeUtils.isNullOrEmpty(string).booleanValue();
                            DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener3 = builder.m;
                            if (zBooleanValue) {
                                if (dataDomeSDKManualIntegrationListener3 != null) {
                                    dataDomeSDKManualIntegrationListener3.onError(num, "Not captcha's url found");
                                    atomicBoolean2.set(false);
                                    return;
                                }
                                return;
                            }
                            if (dataDomeSDKManualIntegrationListener3 != null) {
                                dataDomeSDKManualIntegrationListener3.willDisplayCaptcha();
                            }
                            Log.i("DataDome", "Showing captcha");
                            builder.k(string, string2, num, builder.e);
                            ConditionVariable conditionVariable = d.x;
                            conditionVariable.close();
                            conditionVariable.block();
                            atomicBoolean2.set(false);
                            DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener4 = builder.m;
                            if (dataDomeSDKManualIntegrationListener4 != null) {
                                dataDomeSDKManualIntegrationListener4.onDismiss();
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener5 = builder.m;
                            if (dataDomeSDKManualIntegrationListener5 != null) {
                                dataDomeSDKManualIntegrationListener5.onError(num, "Not captcha's url found");
                                atomicBoolean2.set(false);
                            }
                            new Handler().postDelayed(new n((byte) 20), 500L);
                            Log.e("DataDome", "Manual Response Handling", e);
                            return;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e2.getLocalizedMessage();
                    DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener6 = builder.m;
                    if (dataDomeSDKManualIntegrationListener6 != null) {
                        dataDomeSDKManualIntegrationListener6.onError(num, "Not captcha's url found");
                        atomicBoolean2.set(false);
                    }
                    Log.e("DataDome", "Manual Response Handling", e2);
                    return;
                }
            case 4:
                DefaultInAppMessageFullViewFactory.m81createInAppMessageView$lambda4((View) this.c, (InAppMessageFullView) this.d, (InAppMessageFull) this.e, (Context) this.f, (View) this.g);
                return;
            case 5:
                URL url2 = (URL) this.c;
                els elsVar = (els) this.d;
                String str3 = (String) this.e;
                ReentrantLock reentrantLock = (ReentrantLock) this.f;
                Condition condition = (Condition) this.g;
                str3.getClass();
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url2.openConnection());
                if (uRLConnection == null) {
                    k530.j("null cannot be cast to non-null type java.net.HttpURLConnection");
                    return;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        inputStream.getClass();
                        String strA = doy.a(new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192));
                        httpURLConnection.getInputStream().close();
                        elsVar.b = new JSONObject(strA).optString(str3);
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            Unit unit2 = Unit.a;
                        } finally {
                            reentrantLock.unlock();
                        }
                        break;
                    } catch (Exception e3) {
                        String name = o2o.class.getName();
                        String message = e3.getMessage();
                        if (message == null) {
                            message = "Error getting public key";
                        }
                        Log.d(name, message);
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            Unit unit3 = Unit.a;
                        } finally {
                            reentrantLock.unlock();
                        }
                        break;
                    }
                    return;
                } catch (Throwable th7) {
                    httpURLConnection.disconnect();
                    reentrantLock.lock();
                    try {
                        condition.signal();
                        Unit unit4 = Unit.a;
                        throw th7;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            default:
                d dVar = (d) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.d;
                Integer num2 = (Integer) this.f;
                String str6 = (String) this.g;
                ArrayList<String> arrayList = dVar.s;
                Application application = (Application) dVar.h.get();
                if (application == null || application.getBaseContext() == null) {
                    Log.e("DataDome", "Failed to display a DataDome challenge page due to an unexpected null application context. A non-null application instance must be provided when the SDK is initialized.");
                    if (dVar.l != null) {
                        dVar.logEvent(DataDomeSDK.Events.NULL_CONTEXT.getEvent("sdk"));
                        dVar.l.onError(504, "Empty application context.");
                        return;
                    }
                    return;
                }
                Context applicationContext = application.getApplicationContext();
                String strP = dVar.p();
                Intent intent = new Intent();
                intent.setClass(applicationContext, ChallengeActivity.class);
                intent.addFlags(276824064);
                intent.putExtra("cookie", strP);
                intent.putExtra("captcha_url", str4);
                intent.putExtra("backBehaviour", dVar.g);
                intent.putExtra("is_response_type_hard_block", dVar.b);
                intent.putExtra("is_response_type_HTML", dVar.c);
                intent.putExtra("request_url", str5);
                if (num2 != null) {
                    intent.putExtra("request_id", num2);
                }
                if (dVar.c.booleanValue() && !arrayList.isEmpty()) {
                    intent.putStringArrayListExtra("blockedResponseCookie", arrayList);
                }
                if (dVar.a.booleanValue()) {
                    intent.putExtra("responsePageVisibility", false);
                }
                if (SDKTestingMode.INSTANCE.isEnabled() && !TextUtils.isEmpty(str6)) {
                    intent.putExtra("user_agent", str6);
                }
                if (dVar.p && arrayList != null && arrayList.size() > 0) {
                    intent.putStringArrayListExtra("blockedResponseCookie", arrayList);
                    intent.putExtra("isSfcc", dVar.p);
                }
                intent.putExtra("responsePageLanguage", dVar.q);
                IntentFilter intentFilter = new IntentFilter("co.datadome.sdk.CAPTCHA_RESULT");
                if (dVar.v != null) {
                    g7.j(applicationContext).w(dVar.v);
                }
                dVar.v = new c(dVar, dVar.l);
                g7.j(applicationContext).q(dVar.v, intentFilter);
                applicationContext.startActivity(intent);
                return;
        }
    }

    public /* synthetic */ y83(d dVar, String str, String str2, Integer num, String str3) {
        this.b = (byte) 6;
        this.c = dVar;
        this.e = str;
        this.d = str2;
        this.f = num;
        this.g = str3;
    }

    public /* synthetic */ y83(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }
}
