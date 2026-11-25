package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.fragment.app.q;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.userleap.EventListener;
import com.userleap.EventName;
import com.userleap.EventPayload;
import com.userleap.ReplaySessionRecordingFormat;
import com.userleap.SprigEvent;
import com.userleap.SprigSurveyResult;
import com.userleap.UserLeapInterface;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.data.SdkConfig;
import io.ktor.http.ContentType;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zk30 extends ConnectivityManager.NetworkCallback implements UserLeapInterface, Application.ActivityLifecycleCallbacks {
    public static ConnectivityManager A;
    public static boolean B;
    public static String C;
    public static String D;
    public static String E;
    public static Map F;
    public static ReplaySessionRecordingFormat G;
    public static volatile boolean H;
    public static long I;
    public static final v2y J;
    public static final LinkedHashMap K;
    public static long L;
    public static long M;
    public static final n N;
    public static final n O;
    public static volatile boolean P;
    public static boolean Q;
    public static boolean R;
    public static final n S;
    public static volatile long T;
    public static int U;
    public static long V;
    public static final List W;
    public static final zk30 b;
    public static Integer c;
    public static int d;
    public static boolean e;
    public static lzw f;
    public static final yk30 g;
    public static nl30 h;
    public static MutableContextWrapper i;
    public static Context j;
    public static WeakReference k;
    public static final LinkedList l;
    public static boolean m;
    public static final dl30 n;
    public static boolean o;
    public static rk30 p;
    public static oi30 q;
    public static final LinkedHashMap r;
    public static Integer s;
    public static boolean t;
    public static vtx u;
    public static boolean v;
    public static boolean w;
    public static boolean x;
    public static Integer y;
    public static boolean z;

    static {
        zk30 zk30Var = new zk30();
        b = zk30Var;
        g = new yk30();
        l = new LinkedList();
        n = new dl30();
        final byte b2 = 1;
        o = true;
        r = new LinkedHashMap();
        B = true;
        E = "";
        G = ReplaySessionRecordingFormat.SCREENSHOT;
        J = myh.b(xh30.p);
        K = new LinkedHashMap();
        N = new n((byte) 21);
        O = new n((byte) 24);
        S = new n((byte) 25);
        EventName eventName = EventName.QUESTION_ANSWERED;
        EventName eventName2 = EventName.SDK_READY;
        EventName eventName3 = EventName.VISITOR_ID_UPDATED;
        EventName eventName4 = EventName.SURVEY_CLOSE_REQUESTED;
        EventName eventName5 = EventName.SURVEY_APPEARED;
        EventName eventName6 = EventName.LOGGING_EVENT;
        EventName eventName7 = EventName.SURVEY_RETURNED;
        EventName eventName8 = EventName.SURVEY_DID_NOT_APPEAR;
        EventName eventName9 = EventName.SURVEY_WILL_CLOSE;
        EventName eventName10 = EventName.SURVEY_CLOSED;
        EventName eventName11 = EventName.SURVEY_HEIGHT;
        EventName eventName12 = EventName.DISPLAY_IN_APP_BROWSER;
        W = iz4.j(eventName, eventName2, eventName3, eventName4, eventName5, eventName6, eventName7, eventName8, eventName9, eventName10, eventName11, eventName12);
        final byte b3 = 0;
        zk30Var.addEventListener(eventName, new EventListener() { // from class: tk30
            @Override // com.userleap.EventListener
            public final void onEvent(SprigEvent sprigEvent) throws JSONException {
                switch (b3) {
                    case 0:
                        sprigEvent.getClass();
                        Integer surveyId = sprigEvent.getSurveyId();
                        if (surveyId != null) {
                            int iIntValue = surveyId.intValue();
                            rg30 rg30Var = rg30.f;
                            rg30.f.d.put(Integer.valueOf(iIntValue), Boolean.TRUE);
                        }
                        break;
                    case 1:
                        sprigEvent.getClass();
                        Integer surveyId2 = sprigEvent.getSurveyId();
                        if (surveyId2 != null) {
                            int iIntValue2 = surveyId2.intValue();
                            rg30 rg30Var2 = rg30.f;
                            rg30 rg30Var3 = rg30.f;
                            ReplayRequest replayRequest = (ReplayRequest) rg30Var3.a.get(Integer.valueOf(iIntValue2));
                            if (replayRequest != null) {
                                Boolean bool = (Boolean) rg30Var3.d.get(Integer.valueOf(iIntValue2));
                                if (!(bool != null ? bool.booleanValue() : false)) {
                                    rg30Var3.c(replayRequest);
                                } else if (replayRequest.getSessionRecordingFileUrl() != null) {
                                    rg30Var3.d(replayRequest);
                                }
                            }
                        }
                        break;
                    default:
                        sprigEvent.getClass();
                        zk30 zk30Var2 = zk30.b;
                        JSONObject data = sprigEvent.getData();
                        String strOptString = data != null ? data.optString(RtspHeaders.Values.URL) : null;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        zk30Var2.getClass();
                        if (strOptString.length() != 0) {
                            zk30.P = true;
                            zk30.f(new he1(strOptString, (byte) 3));
                        } else {
                            si30 si30Var = si30.a;
                            si30.c(EventName.DISPLAY_IN_APP_BROWSER + " arrived without a url.", ezw.WARNING, 0, 4);
                            zk30.z();
                        }
                        break;
                }
            }
        });
        zk30Var.addEventListener(eventName4, new EventListener() { // from class: tk30
            @Override // com.userleap.EventListener
            public final void onEvent(SprigEvent sprigEvent) throws JSONException {
                switch (b2) {
                    case 0:
                        sprigEvent.getClass();
                        Integer surveyId = sprigEvent.getSurveyId();
                        if (surveyId != null) {
                            int iIntValue = surveyId.intValue();
                            rg30 rg30Var = rg30.f;
                            rg30.f.d.put(Integer.valueOf(iIntValue), Boolean.TRUE);
                        }
                        break;
                    case 1:
                        sprigEvent.getClass();
                        Integer surveyId2 = sprigEvent.getSurveyId();
                        if (surveyId2 != null) {
                            int iIntValue2 = surveyId2.intValue();
                            rg30 rg30Var2 = rg30.f;
                            rg30 rg30Var3 = rg30.f;
                            ReplayRequest replayRequest = (ReplayRequest) rg30Var3.a.get(Integer.valueOf(iIntValue2));
                            if (replayRequest != null) {
                                Boolean bool = (Boolean) rg30Var3.d.get(Integer.valueOf(iIntValue2));
                                if (!(bool != null ? bool.booleanValue() : false)) {
                                    rg30Var3.c(replayRequest);
                                } else if (replayRequest.getSessionRecordingFileUrl() != null) {
                                    rg30Var3.d(replayRequest);
                                }
                            }
                        }
                        break;
                    default:
                        sprigEvent.getClass();
                        zk30 zk30Var2 = zk30.b;
                        JSONObject data = sprigEvent.getData();
                        String strOptString = data != null ? data.optString(RtspHeaders.Values.URL) : null;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        zk30Var2.getClass();
                        if (strOptString.length() != 0) {
                            zk30.P = true;
                            zk30.f(new he1(strOptString, (byte) 3));
                        } else {
                            si30 si30Var = si30.a;
                            si30.c(EventName.DISPLAY_IN_APP_BROWSER + " arrived without a url.", ezw.WARNING, 0, 4);
                            zk30.z();
                        }
                        break;
                }
            }
        });
        final byte b4 = 2;
        zk30Var.addEventListener(eventName12, new EventListener() { // from class: tk30
            @Override // com.userleap.EventListener
            public final void onEvent(SprigEvent sprigEvent) throws JSONException {
                switch (b4) {
                    case 0:
                        sprigEvent.getClass();
                        Integer surveyId = sprigEvent.getSurveyId();
                        if (surveyId != null) {
                            int iIntValue = surveyId.intValue();
                            rg30 rg30Var = rg30.f;
                            rg30.f.d.put(Integer.valueOf(iIntValue), Boolean.TRUE);
                        }
                        break;
                    case 1:
                        sprigEvent.getClass();
                        Integer surveyId2 = sprigEvent.getSurveyId();
                        if (surveyId2 != null) {
                            int iIntValue2 = surveyId2.intValue();
                            rg30 rg30Var2 = rg30.f;
                            rg30 rg30Var3 = rg30.f;
                            ReplayRequest replayRequest = (ReplayRequest) rg30Var3.a.get(Integer.valueOf(iIntValue2));
                            if (replayRequest != null) {
                                Boolean bool = (Boolean) rg30Var3.d.get(Integer.valueOf(iIntValue2));
                                if (!(bool != null ? bool.booleanValue() : false)) {
                                    rg30Var3.c(replayRequest);
                                } else if (replayRequest.getSessionRecordingFileUrl() != null) {
                                    rg30Var3.d(replayRequest);
                                }
                            }
                        }
                        break;
                    default:
                        sprigEvent.getClass();
                        zk30 zk30Var2 = zk30.b;
                        JSONObject data = sprigEvent.getData();
                        String strOptString = data != null ? data.optString(RtspHeaders.Values.URL) : null;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        zk30Var2.getClass();
                        if (strOptString.length() != 0) {
                            zk30.P = true;
                            zk30.f(new he1(strOptString, (byte) 3));
                        } else {
                            si30 si30Var = si30.a;
                            si30.c(EventName.DISPLAY_IN_APP_BROWSER + " arrived without a url.", ezw.WARNING, 0, 4);
                            zk30.z();
                        }
                        break;
                }
            }
        });
    }

    public static boolean A(zk30 zk30Var, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        zk30Var.getClass();
        if (num != null || (num = s) != null) {
            int iIntValue = num.intValue();
            pi30 pi30Var = pi30.b;
            Activity activityM = pi30.m();
            if (activityM != null && Intrinsics.f(r.get(Integer.valueOf(iIntValue)), "conversational")) {
                Configuration configuration = activityM.getResources().getConfiguration();
                configuration.getClass();
                if (configuration.orientation == 2 && configuration.smallestScreenWidthDp < 600) {
                    si30 si30Var = si30.a;
                    si30.c("Conversational survey blocked/dismissed due to phone landscape orientation", ezw.WARNING, 0, 4);
                    return true;
                }
            }
        }
        return false;
    }

    public static void b(ReplaySessionRecordingFormat replaySessionRecordingFormat) {
        if (rg30.f.b != null) {
            si30.d(si30.a, null, "setReplayFormat(" + replaySessionRecordingFormat + ") deferred - recording in progress", 13);
            return;
        }
        int i2 = uk30.a[replaySessionRecordingFormat.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 && !(rg30.f instanceof ug30)) {
                rg30.f = new ug30();
                return;
            }
            return;
        }
        if (rg30.f instanceof bl30) {
            return;
        }
        bl30 bl30Var = new bl30();
        byte b2 = 10;
        sh30.a = new kmu(b2);
        e3o.w = new w5u(b2);
        egc.B = new xpu(b2);
        si30 si30Var = si30.a;
        si30.c("Wireframe session manager initialized.", null, 0, 6);
        rg30.f = bl30Var;
    }

    public static void c(Integer num, String str) {
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            jSONObject.put("survey.id", num.intValue());
        }
        jSONObject.put("reason", str);
        si30 si30Var = si30.a;
        EventName eventName = EventName.SURVEY_DID_NOT_APPEAR;
        eventName.getClass();
        si30Var.a(new SprigEvent(eventName, jSONObject));
    }

    public static void d(String str, Function1 function1) throws JSONException {
        ai3 ai3Var;
        SdkConfig.Companion.getClass();
        if (!SdkConfig._isReady) {
            si30 si30Var = si30.a;
            si30.e(6, "[JSQ]: ".concat(str), null);
            l.add(str);
            return;
        }
        if (T == 0 || System.currentTimeMillis() - T <= 180000) {
            f(new ge(str, function1, (byte) 24));
            return;
        }
        l.add(str);
        T = System.currentTimeMillis();
        boolean z2 = true;
        U++;
        long jCurrentTimeMillis = V > 0 ? (System.currentTimeMillis() - V) / 1000 : -1L;
        si30 si30Var2 = si30.a;
        int i2 = U;
        String str2 = C;
        StringBuilder sb = new StringBuilder("JIT Web View Reset: staleCount: ");
        sb.append(i2);
        sb.append(", secondsSinceReset: ");
        sb.append(jCurrentTimeMillis);
        si30.c(u.p(sb, ", visitorID: ", str2), null, 0, 6);
        pk30.a.getClass();
        gj30 gj30Var = pk30.b;
        if ((gj30Var == null || (ai3Var = gj30Var.c) == null || !ai3Var.isShowing()) && !P) {
            z2 = false;
        }
        g(z2);
    }

    public static void f(Function0 function0) {
        s().post(new k31(function0, (byte) 8));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0087  */
    public static void g(final boolean z2) throws JSONException {
        boolean z3;
        View viewFindViewById;
        Object fctVar;
        View view;
        ai3 ai3Var;
        if (!Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
            s().post(new Runnable() { // from class: sk30
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    zk30.b.getClass();
                    zk30.g(z2);
                }
            });
            return;
        }
        if (z2) {
            P = false;
            Integer num = s;
            if (num != null) {
                int iIntValue = num.intValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "survey.closeRequested");
                jSONObject.put("initiator", "webview.reset");
                jSONObject.put("survey.id", iIntValue);
                jSONObject.put("completed", false);
                jSONObject.put("reason", "The WebView was reset while the in-app browser was open, before the survey finished.");
                String string = jSONObject.toString();
                string.getClass();
                si30 si30Var = si30.a;
                si30.c(d6e.h(iIntValue, "Ending survey ", " early: the WebView was reset while the in-app browser was open."), ezw.WARNING, 0, 4);
                v(string);
                w("SURVEY_WILL_CLOSE", string);
                w("SURVEY_CLOSED", string);
                pk30.a.getClass();
                gj30 gj30Var = pk30.b;
                if (gj30Var != null && (ai3Var = gj30Var.c) != null) {
                    z3 = ai3Var.isShowing();
                }
                if (z3) {
                    gj30 gj30Var2 = pk30.b;
                    if (gj30Var2 != null && (view = gj30Var2.p) != null) {
                        int[] iArr = gow.v;
                        gow.o(view, view.getResources().getText(R.string.userleap_browser_survey_ended), 0).k();
                    }
                } else {
                    pi30 pi30Var = pi30.b;
                    Activity activityM = pi30.m();
                    if (activityM != null) {
                        if (activityM.isFinishing() || activityM.isDestroyed()) {
                            activityM = null;
                        }
                        if (activityM != null && (viewFindViewById = activityM.findViewById(android.R.id.content)) != null) {
                            try {
                                ect ectVar = gct.c;
                                int[] iArr2 = gow.v;
                                gow.o(viewFindViewById, viewFindViewById.getResources().getText(R.string.userleap_browser_survey_ended), 0).k();
                                fctVar = Unit.a;
                            } catch (Throwable th) {
                                ect ectVar2 = gct.c;
                                fctVar = new fct(th);
                            }
                            Throwable thB = gct.b(fctVar);
                            if (thB != null) {
                                si30 si30Var2 = si30.a;
                                si30.c(rr4.l("Could not show the survey-ended message: ", thB.getMessage()), ezw.WARNING, 0, 4);
                            }
                        }
                    }
                }
            }
        }
        s().post(new n((byte) 22));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(Activity activity) {
        SdkConfig.Companion.getClass();
        if (!SdkConfig._isReady) {
            si30 si30Var = si30.a;
            si30.c("SDK not ready, cannot present survey.", ezw.ERROR, 0, 4);
            return false;
        }
        oi30 oi30Var = q;
        if (oi30Var != null && oi30Var.j()) {
            si30 si30Var2 = si30.a;
            si30.c("Survey already active, cannot present another.", ezw.ERROR, 0, 4);
            return false;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            si30 si30Var3 = si30.a;
            si30.c("Activity is finishing or destroyed, cannot present survey.", ezw.ERROR, 0, 4);
            return false;
        }
        if (h == null) {
            si30 si30Var4 = si30.a;
            si30.c(d6e.m(tos.a.b(nl30.class).A(), " not initialized, cannot present survey."), ezw.ERROR, 0, 4);
            return false;
        }
        if (!(activity instanceof l8i)) {
            return false;
        }
        l8i l8iVar = (l8i) activity;
        if (l8iVar.getLifecycle().b().isAtLeast(k7i.RESUMED)) {
            return true;
        }
        si30 si30Var5 = si30.a;
        si30.c("Activity not resumed, cannot present survey: " + l8iVar.getLifecycle().b(), ezw.ERROR, 0, 4);
        return false;
    }

    public static void i(Activity activity) {
        activity.getClass();
        MutableContextWrapper mutableContextWrapper = i;
        if (mutableContextWrapper == null) {
            return;
        }
        Context baseContext = mutableContextWrapper.getBaseContext();
        MutableContextWrapper mutableContextWrapper2 = i;
        if (mutableContextWrapper2 == null) {
            Intrinsics.l("webViewContextWrapper");
            throw null;
        }
        mutableContextWrapper2.setBaseContext(activity);
        k = new WeakReference(activity);
        si30 si30Var = si30.a;
        si30.c("Attaching SprigWebView to context: ".concat(activity.getClass().getSimpleName()), null, 0, 6);
        si30.c("Swap: " + baseContext + " → " + activity, null, 1, 2);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [rk30] */
    public static void j(Context context, final String str, final Map map, final q qVar) {
        ezw ezwVar;
        Context context2;
        Unit unit;
        if (H) {
            si30 si30Var = si30.a;
            si30.c("Attempted to configure SDK again when already configured.", ezw.WARNING, 0, 4);
            return;
        }
        H = true;
        L = System.currentTimeMillis();
        b(G);
        si30.d(si30.a, "Configure for environment: " + str, null, 14);
        if (qVar != null) {
            si30.c("Fragment Activity provided for configure: " + qVar, null, 1, 2);
            ezwVar = null;
            context2 = qVar;
        } else {
            ezwVar = null;
            si30.c("Context provided for configure: " + context, null, 1, 2);
            si30.c("Is activity: " + (context instanceof Activity), null, 2, 2);
            context2 = context;
        }
        si30.c("Proceeding with configuration setup...", ezwVar, 0, 6);
        try {
            si30.c("Checking current activity availability...", ezwVar, 1, 2);
            try {
                pi30 pi30Var = pi30.b;
                Activity activityM = pi30.m();
                si30.c("currentActivityIsAvailable: " + (activityM == null ? false : pi30.h(activityM)), null, 1, 2);
            } catch (Exception e2) {
                si30 si30Var2 = si30.a;
                si30.b("Error checking currentActivityIsAvailable: " + e2.getClass().getSimpleName() + ": " + e2.getMessage(), ezw.ERROR, 1);
            }
            try {
                pi30 pi30Var2 = pi30.b;
                si30.c("currentActivity: " + pi30.m(), null, 1, 2);
            } catch (Exception e3) {
                si30 si30Var3 = si30.a;
                si30.b("Error getting currentActivity: " + e3.getClass().getSimpleName() + ": " + e3.getMessage(), ezw.ERROR, 1);
            }
            si30.c("Setting up configuration activity listener...", null, 0, 6);
            rk30 rk30Var = p;
            if (rk30Var != null) {
                si30.c("Removing existing configuration listener", null, 1, 2);
                pi30 pi30Var3 = pi30.b;
                pi30.p(rk30Var);
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final ovx ovxVar = new ovx(atomicBoolean, (byte) 11);
            s().postDelayed(ovxVar, 30000L);
            p = new pg30() { // from class: rk30
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.pg30
                public final void a(Activity activity) {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    ovx ovxVar2 = ovxVar;
                    Map map2 = map;
                    q qVar2 = qVar;
                    String str2 = str;
                    str2.getClass();
                    try {
                        if (!atomicBoolean2.compareAndSet(false, true)) {
                            si30 si30Var4 = si30.a;
                            si30.c("Configuration listener called but already started, ignoring", null, 0, 6);
                            return;
                        }
                        zk30 zk30Var = zk30.b;
                        zk30Var.getClass();
                        zk30.s().removeCallbacks(ovxVar2);
                        si30 si30Var5 = si30.a;
                        si30.c("Configuration listener triggered with activity: " + activity, null, 0, 6);
                        if (activity == 0) {
                            atomicBoolean2.set(false);
                            zk30.s().postDelayed(ovxVar2, 30000L);
                            si30.c("Activity listener called with null activity", ezw.WARNING, 0, 4);
                            return;
                        }
                        boolean z2 = activity instanceof l8i;
                        boolean zIsFinishing = activity.isFinishing();
                        boolean zIsDestroyed = activity.isDestroyed();
                        k7i k7iVarB = z2 ? ((l8i) activity).getLifecycle().b() : null;
                        boolean zIsAtLeast = k7iVarB != null ? k7iVarB.isAtLeast(k7i.STARTED) : false;
                        si30.c("Activity state: lifecycleState=" + k7iVarB + ", isFinishing=" + zIsFinishing + ", isDestroyed=" + zIsDestroyed, null, 0, 6);
                        if (z2 != 0 && !zIsFinishing && !zIsDestroyed && zIsAtLeast) {
                            si30.c("Configuration proceeding with activity: " + activity + " (lifecycleState=" + k7iVarB + ")", null, 0, 6);
                            rk30 rk30Var2 = zk30.p;
                            if (rk30Var2 != null) {
                                pi30 pi30Var4 = pi30.b;
                                pi30.p(rk30Var2);
                            }
                            zk30.p = null;
                            zk30Var.l(activity, str2, map2, qVar2);
                            return;
                        }
                        atomicBoolean2.set(false);
                        zk30.s().postDelayed(ovxVar2, 30000L);
                        si30.c("Activity not yet usable: " + activity + " (isLifecycleOwner=" + z2 + ", lifecycleState=" + k7iVarB + ", isFinishing=" + zIsFinishing + ", isDestroyed=" + zIsDestroyed + ")", ezw.WARNING, 0, 4);
                    } catch (Exception e4) {
                        si30 si30Var6 = si30.a;
                        si30.c(u.j("EXCEPTION in configuration listener: ", e4.getClass().getSimpleName(), ": ", e4.getMessage()), ezw.ERROR, 0, 4);
                    }
                }
            };
            si30.c("Adding configuration activity listener...", null, 0, 6);
            pi30 pi30Var4 = pi30.b;
            rk30 rk30Var2 = p;
            rk30Var2.getClass();
            pi30.e(rk30Var2);
            si30.c("Configuration activity listener added successfully", null, 0, 6);
            si30.c("Calling ActivityTracker.track()...", null, 0, 6);
            try {
                pi30Var4.q(context2);
                si30.c("ActivityTracker.track() completed", null, 0, 6);
            } catch (Exception e4) {
                si30 si30Var4 = si30.a;
                si30.c("EXCEPTION in ActivityTracker.track(): " + e4.getClass().getSimpleName() + ": " + e4.getMessage(), ezw.ERROR, 0, 4);
            }
            si30.c("Checking post-track state: configurationStarted=" + atomicBoolean.get(), null, 0, 6);
            if (!atomicBoolean.get()) {
                try {
                    pi30 pi30Var5 = pi30.b;
                    Activity activityM2 = pi30.m();
                    boolean zH = activityM2 == null ? false : pi30.h(activityM2);
                    si30.c("Post-track currentActivityIsAvailable: " + zH, null, 0, 6);
                    if (zH && atomicBoolean.compareAndSet(false, true)) {
                        s().removeCallbacks(ovxVar);
                        Activity activityM3 = pi30.m();
                        si30.c("Configuration context is available immediately after track(): " + activityM3, null, 0, 6);
                        rk30 rk30Var3 = p;
                        if (rk30Var3 != null) {
                            pi30.p(rk30Var3);
                        }
                        p = null;
                        if (activityM3 != null) {
                            b.l(activityM3, str, map, qVar);
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            si30.c("currentActivityIsAvailable() was true but currentActivity is null", ezw.ERROR, 0, 4);
                            return;
                        }
                        return;
                    }
                } catch (Exception e5) {
                    si30 si30Var5 = si30.a;
                    si30.c("EXCEPTION checking post-track activity: " + e5.getClass().getSimpleName() + ": " + e5.getMessage(), ezw.ERROR, 0, 4);
                }
            }
            if (atomicBoolean.get()) {
                return;
            }
            si30.c("Waiting for activity for configuration to become ready.", null, 0, 6);
        } catch (Exception e6) {
            si30 si30Var6 = si30.a;
            si30.c(u.j("CRITICAL EXCEPTION in configure(): ", e6.getClass().getSimpleName(), ": ", e6.getMessage()), ezw.ERROR, 0, 4);
        }
    }

    public static boolean k(String str) {
        SdkConfig.Companion.getClass();
        if (SdkConfig._isReady) {
            return false;
        }
        si30 si30Var = si30.a;
        si30.c("SDK not ready. Ignoring ".concat(str), ezw.WARNING, 0, 4);
        return true;
    }

    public static void m(String str) {
        si30 si30Var = si30.a;
        si30.c("No `contentFrameHeight` found in event data: ".concat(str), ezw.ERROR, 0, 4);
        dl30.g(n, "Could not convert to number from value passed in setHeight", null, "data: ".concat(str), 26);
    }

    public static Integer n(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = Integer.valueOf(new JSONObject(str).getInt("survey.id"));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        return (Integer) fctVar;
    }

    public static void o() {
        s().removeCallbacks(O);
        w = false;
        if (h != null) {
            ViewParent parent = u().getParent();
            Activity activity = null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                Context context = viewGroup.getContext();
                context.getClass();
                while (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        context.getClass();
                    }
                }
                if (activity != null && activity.isDestroyed()) {
                    try {
                        viewGroup.removeView(u());
                        si30 si30Var = si30.a;
                        si30.c("Released " + tos.a.b(nl30.class).A() + " from " + viewGroup.getClass().getSimpleName() + " owned by destroyed " + activity.getClass().getSimpleName() + " after an incomplete configuration change", ezw.WARNING, 0, 4);
                    } catch (Exception e2) {
                        si30 si30Var2 = si30.a;
                        si30.c(u.j("Error releasing ", tos.a.b(nl30.class).A(), " from destroyed parent: ", e2.getMessage()), ezw.ERROR, 0, 4);
                    }
                }
            }
        }
        x();
    }

    public static void p() {
        MutableContextWrapper mutableContextWrapper = i;
        if (mutableContextWrapper == null || j == null) {
            return;
        }
        Context baseContext = mutableContextWrapper.getBaseContext();
        MutableContextWrapper mutableContextWrapper2 = i;
        if (mutableContextWrapper2 == null) {
            Intrinsics.l("webViewContextWrapper");
            throw null;
        }
        Context context = j;
        if (context == null) {
            Intrinsics.l("appContext");
            throw null;
        }
        mutableContextWrapper2.setBaseContext(context);
        k = null;
        si30 si30Var = si30.a;
        si30.c("Detaching SprigWebView to app context", null, 0, 6);
        Context context2 = j;
        if (context2 == null) {
            Intrinsics.l("appContext");
            throw null;
        }
        si30.c("Swap: " + baseContext + " → " + context2, null, 1, 2);
    }

    public static boolean q(Activity activity) {
        int i2 = activity.getResources().getConfiguration().uiMode & 48;
        lzw lzwVar = f;
        int i3 = lzwVar == null ? -1 : uk30.b[lzwVar.ordinal()];
        return i3 == 1 || (i3 != 2 && i2 == 32);
    }

    public static /* synthetic */ void r(zk30 zk30Var, String str) throws JSONException {
        zk30Var.getClass();
        d(str, null);
    }

    public static Handler s() {
        return (Handler) J.getValue();
    }

    public static int t() {
        Resources resources;
        DisplayMetrics displayMetrics;
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activityM == null || (resources = activityM.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return d;
        }
        int i2 = displayMetrics.heightPixels - ((int) (400.0f * displayMetrics.density));
        b.getClass();
        return Math.min((int) (d * displayMetrics.density), i2);
    }

    public static nl30 u() {
        nl30 nl30Var = h;
        if (nl30Var != null) {
            return nl30Var;
        }
        Intrinsics.l("webView");
        throw null;
    }

    public static void v(String str) {
        Object fctVar;
        ti30 ti30VarI;
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("onDismissSurvey called with data: ".concat(str), null, 0, 6);
        t = false;
        pk30.a.getClass();
        pk30.c = null;
        oi30 oi30Var = q;
        if (oi30Var != null && oi30Var.j()) {
            oi30Var.b = true;
            ai3 ai3Var = oi30Var.c;
            if (ai3Var != null) {
                ai3Var.dismiss();
            }
        }
        q = null;
        s = null;
        y = null;
        z = false;
        rg30 rg30Var = rg30.f;
        mj30 mj30Var = rg30.f.b;
        if (mj30Var != null && (ti30VarI = mj30Var.i()) != null) {
            ti30VarI.c(new vh30(System.currentTimeMillis(), hi30.SUBMIT_SURVEY, null, null, 12));
        }
        w("SURVEY_CLOSE_REQUESTED", str);
        try {
            ect ectVar = gct.c;
            fctVar = new JSONObject(str).optString("initiator");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (Intrinsics.f((String) (fctVar instanceof fct ? null : fctVar), "survey.completed")) {
            w("SURVEY_COMPLETED", str);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void w(String str, String str2) {
        Object fctVar;
        Object fctVar2;
        str.getClass();
        str2.getClass();
        SprigEvent.Companion.getClass();
        EventName.Companion.getClass();
        try {
            ect ectVar = gct.c;
            String upperCase = c.r(EventName.CAMEL_HUMP.replace(str, "_$0"), CoreConstants.DOT, '_').toUpperCase(Locale.ROOT);
            upperCase.getClass();
            fctVar = EventName.valueOf(upperCase);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        boolean z2 = fctVar instanceof fct;
        SprigEvent sprigEvent = null;
        JSONObject jSONObject = null;
        Object obj = fctVar;
        if (z2) {
            obj = null;
        }
        EventName eventName = (EventName) obj;
        if (eventName != null) {
            if (str2.equalsIgnoreCase("undefined")) {
                str2 = null;
            }
            if (str2 != null) {
                try {
                    fctVar2 = new JSONObject(str2);
                } catch (Throwable th2) {
                    ect ectVar3 = gct.c;
                    fctVar2 = new fct(th2);
                }
                jSONObject = (JSONObject) (fctVar2 instanceof fct ? null : fctVar2);
            }
            sprigEvent = new SprigEvent(eventName, jSONObject);
        }
        if (sprigEvent != null) {
            si30.a.a(sprigEvent);
        }
    }

    public static void x() {
        if (R) {
            si30 si30Var = si30.a;
            si30.c("Deferred WebView rebuild is now unblocked — rescheduling", null, 0, 6);
            Handler handlerS = s();
            n nVar = S;
            handlerS.removeCallbacks(nVar);
            s().postDelayed(nVar, 1000L);
        }
    }

    public static void z() throws JSONException {
        if (s == null) {
            P = false;
        } else {
            d("\n        (function() {\n            if (window.Sprig && typeof window.Sprig._resumeSurveyFromView === 'function') {\n                window.Sprig._resumeSurveyFromView();\n                return 'resumed';\n            }\n            return 'unavailable';\n        })()\n    ", vxr.w);
            P = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    public final void a(EventPayload eventPayload, WeakReference weakReference, SprigSurveyResult sprigSurveyResult) throws JSONException {
        Function0<Boolean> shouldShowSurveyCallback = eventPayload.getShouldShowSurveyCallback();
        byte b2 = 1;
        boolean zBooleanValue = shouldShowSurveyCallback != null ? ((Boolean) shouldShowSurveyCallback.invoke()).booleanValue() : true;
        boolean zA = A(this, null, 3);
        boolean z2 = false;
        if (weakReference == null) {
            pi30 pi30Var = pi30.b;
            Activity activityM = pi30.m();
            if (activityM == null) {
                si30 si30Var = si30.a;
                si30.c("Unable to present survey. No activity available.", ezw.ERROR, 0, 4);
                dl30.g(n, "Unable to present survey. No activity available.", d6e.B("No activity became available for trackAndPresent(", eventPayload.getEvent(), ")"), null, 28);
                d("Sprig('dismissActiveSurvey')", null);
                return;
            }
            if (!zBooleanValue || zA) {
                d("Sprig('dismissActiveSurvey')", null);
                return;
            } else {
                new mc0(new WeakReference(activityM), b2).invoke(sprigSurveyResult.getSurveyState());
                return;
            }
        }
        Activity activity = (Activity) weakReference.get();
        if (!o) {
            z2 = true;
        } else if (activity != null) {
            wg30 wg30Var = wg30.b;
            String event = eventPayload.getEvent();
            event.getClass();
            WeakReference weakReference2 = (WeakReference) wg30.c.get(event);
            Activity activity2 = weakReference2 != null ? (Activity) weakReference2.get() : null;
            if (activity2 != null && activity2.equals(activity)) {
                z2 = true;
            }
        }
        if (zBooleanValue && z2 && !zA) {
            new mc0(weakReference, b2).invoke(sprigSurveyResult.getSurveyState());
        } else {
            d("Sprig('dismissActiveSurvey')", null);
        }
    }

    @Override // com.userleap.UserLeapInterface
    public final void addEventListener(EventName eventName, EventListener eventListener) throws JSONException {
        eventName.getClass();
        eventListener.getClass();
        si30 si30Var = si30.a;
        si30.d(si30Var, eventName + " ==> " + eventListener, "addEventListener", 12);
        ConcurrentHashMap concurrentHashMap = si30.b;
        Object copyOnWriteArraySet = concurrentHashMap.get(eventName);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet();
            concurrentHashMap.put(eventName, copyOnWriteArraySet);
        }
        Set set = (Set) copyOnWriteArraySet;
        set.add(eventListener);
        if (set.size() == 1 && !W.contains(eventName)) {
            d("Sprig.addEventListener(" + eventName.getValue() + ")", null);
        }
        if (eventName == EventName.LOGGING_EVENT) {
            si30.d(si30Var, "Logging events enabled", null, 14);
            si30.c("Android SDK Version: 2.30.2 (DEBUG: false)", null, 1, 2);
            si30.c("WebSDK Version: 2.55.3", null, 1, 2);
            si30.c("Device API level: " + Build.VERSION.SDK_INT, null, 1, 2);
        }
    }

    @Override // com.userleap.UserLeapInterface
    public final void configure(Context context, String str, Map map, q qVar) {
        context.getClass();
        str.getClass();
        if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
            j(context, str, map, qVar);
            return;
        }
        si30 si30Var = si30.a;
        si30.c("configure() called from background thread. Posting to main thread for safety.", ezw.WARNING, 0, 4);
        s().post(new fr8(context, str, map, qVar, (byte) 11));
    }

    @Override // com.userleap.UserLeapInterface
    public final void dismissActiveSurvey() {
        si30.d(si30.a, null, "dismissActiveSurvey", 13);
        t = false;
        vtx vtxVar = u;
        if (vtxVar != null) {
            b.getClass();
            s().removeCallbacks(vtxVar);
        }
        u = null;
        K.clear();
        d("Sprig.dismissActiveSurvey()", null);
    }

    public final void e(Throwable th) {
        d("Sprig('postError', " + new JSONObject().put(ContentType.Message.TYPE, th.getMessage()).put("stack", lza.b(th)) + ");", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final int getBottomSafeArea() {
        return d;
    }

    @Override // com.userleap.UserLeapInterface
    public final String getSdkVersion() {
        return "2.30.2";
    }

    @Override // com.userleap.UserLeapInterface
    public final Integer getVisitorIdentifier() {
        try {
            String str = C;
            if (str != null) {
                return Integer.valueOf(Integer.parseInt(str));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.userleap.UserLeapInterface
    public final String getVisitorIdentifierString() {
        return C;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList] */
    @Override // com.userleap.UserLeapInterface
    public final void integrateOptimizely(Object obj, String str, Map map) throws JSONException {
        Object fctVar;
        ?? arrayList;
        Object fctVar2;
        Set<String> setKeySet;
        Object fctVar3;
        pj30 pj30Var;
        String string;
        Object fctVar4;
        String string2;
        Object fctVar5;
        Object fctVar6;
        obj.getClass();
        f820 f820Var = new f820(1, this, zk30.class, "logError", "logError(Ljava/lang/Throwable;)V", 0, (byte) 14);
        if (str == null) {
            str = "";
        }
        if (map == null) {
            map = aaa.b;
            map.getClass();
        }
        try {
            ect ectVar = gct.c;
            fctVar = obj.getClass().getMethod("getOptimizelyConfig", null).invoke(obj, null);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            f820Var.invoke(thB);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        if (fctVar != null) {
            try {
                Field declaredField = fctVar.getClass().getDeclaredField("experimentsMap");
                declaredField.setAccessible(true);
                fctVar2 = declaredField.get(fctVar);
            } catch (Throwable th2) {
                ect ectVar3 = gct.c;
                fctVar2 = new fct(th2);
            }
            Throwable thB2 = gct.b(fctVar2);
            if (thB2 != null) {
                f820Var.invoke(thB2);
            }
            if (fctVar2 instanceof fct) {
                fctVar2 = null;
            }
            Map map2 = fctVar2 instanceof Map ? (Map) fctVar2 : null;
            if (map2 == null || (setKeySet = map2.keySet()) == null) {
                arrayList = y9a.b;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : setKeySet) {
                    str2.getClass();
                    Class[] clsArr = {String.class, String.class, Map.class};
                    Object[] objArr = {str2, str, map};
                    try {
                        ect ectVar4 = gct.c;
                        fctVar6 = obj.getClass().getMethod("getVariation", (Class[]) Arrays.copyOf(clsArr, 3)).invoke(obj, Arrays.copyOf(objArr, 3));
                    } catch (Throwable th3) {
                        ect ectVar5 = gct.c;
                        fctVar6 = new fct(th3);
                    }
                    Throwable thB3 = gct.b(fctVar6);
                    if (thB3 != null) {
                        f820Var.invoke(thB3);
                    }
                    if (fctVar6 instanceof fct) {
                        fctVar6 = null;
                    }
                    if (fctVar6 != null) {
                        arrayList2.add(fctVar6);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    obj2.getClass();
                    try {
                        ect ectVar6 = gct.c;
                        fctVar5 = obj2.getClass().getMethod("getFeatureVariableUsageInstances", null).invoke(obj2, null);
                    } catch (Throwable th4) {
                        ect ectVar7 = gct.c;
                        fctVar5 = new fct(th4);
                    }
                    Throwable thB4 = gct.b(fctVar5);
                    if (thB4 != null) {
                        f820Var.invoke(thB4);
                    }
                    if (fctVar5 instanceof fct) {
                        fctVar5 = null;
                    }
                    List list = fctVar5 instanceof List ? (List) fctVar5 : null;
                    if (list == null) {
                        list = y9a.b;
                    }
                    oz4.w(arrayList3, list);
                }
                ArrayList arrayListS = CollectionsKt.S(arrayList3);
                arrayList = new ArrayList();
                for (Object obj3 : arrayListS) {
                    obj3.getClass();
                    try {
                        ect ectVar8 = gct.c;
                        fctVar3 = obj3.getClass().getMethod("getId", null).invoke(obj3, null);
                    } catch (Throwable th5) {
                        ect ectVar9 = gct.c;
                        fctVar3 = new fct(th5);
                    }
                    Throwable thB5 = gct.b(fctVar3);
                    if (thB5 != null) {
                        f820Var.invoke(thB5);
                    }
                    if (fctVar3 instanceof fct) {
                        fctVar3 = null;
                    }
                    if (fctVar3 == null || (string = fctVar3.toString()) == null) {
                        pj30Var = null;
                    } else {
                        try {
                            fctVar4 = obj3.getClass().getMethod("getValue", null).invoke(obj3, null);
                        } catch (Throwable th6) {
                            ect ectVar10 = gct.c;
                            fctVar4 = new fct(th6);
                        }
                        Throwable thB6 = gct.b(fctVar4);
                        if (thB6 != null) {
                            f820Var.invoke(thB6);
                        }
                        if (fctVar4 instanceof fct) {
                            fctVar4 = null;
                        }
                        if (fctVar4 == null || (string2 = fctVar4.toString()) == null || string.length() <= 0 || string2.length() <= 0) {
                            pj30Var = null;
                        } else {
                            pj30Var = new pj30(string, string2);
                        }
                    }
                    if (pj30Var != null) {
                        arrayList.add(pj30Var);
                    }
                }
            }
        } else {
            arrayList = y9a.b;
        }
        arrayList.getClass();
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList));
        for (pj30 pj30Var2 : arrayList) {
            pj30Var2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", pj30Var2.a);
            jSONObject2.put("variation", pj30Var2.b);
            arrayList4.add(jSONObject2);
        }
        jSONObject.put("experiments", new JSONArray((Collection) arrayList4));
        d("Sprig('integrateOptimizely', " + jSONObject + ")", null);
    }

    public final void l(Activity activity, String str, Map map, q qVar) {
        Object fctVar;
        si30 si30Var = si30.a;
        si30.c("configureWebView called with context: " + activity, null, 0, 6);
        M = System.currentTimeMillis();
        List list = ek30.a;
        si30.c("Checking if Sprig can support this device.", null, 0, 6);
        List<String> list2 = ek30.b;
        ArrayList<String> arrayList = new ArrayList(jz4.q(10, list2));
        for (String str2 : list2) {
            try {
                ect ectVar = gct.c;
                str2.getClass();
                fctVar = activity.getPackageManager().getPackageInfo(str2, 0).versionName;
                fctVar.getClass();
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            arrayList.add((String) fctVar);
        }
        for (String str3 : arrayList) {
            if (str3 != null) {
                si30 si30Var2 = si30.a;
                List list3 = ek30.a;
                si30.c("Checking for " + str3 + " in " + list3, null, 1, 2);
                if (list3.contains(str3)) {
                    String strH = coi.h("Found ", str3, " in ", list3, ".");
                    ezw ezwVar = ezw.CRITICAL;
                    si30.b(strH, ezwVar, 1);
                    si30.c("Sprig could not be started on this device.", ezwVar, 0, 4);
                    return;
                }
            }
        }
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        E = str;
        F = map;
        if (!x) {
            Context applicationContext2 = activity.getApplicationContext();
            applicationContext2.getClass();
            ((Application) applicationContext2).registerComponentCallbacks(g);
            x = true;
            si30 si30Var3 = si30.a;
            si30.c("Orientation ComponentCallbacks registered", null, 0, 6);
        }
        f(new i81(activity, qVar, str, map, this));
        activity.getApplicationContext();
        new OkHttpClient();
        try {
            ConnectivityManager connectivityManager = A;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(this);
            }
        } catch (Exception unused) {
        }
        A = null;
        si30 si30Var4 = si30.a;
        si30.c("Setting up ConnectivityManager listener with context: " + activity.getApplicationContext(), null, 0, 6);
        Object systemService = activity.getApplicationContext().getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
        A = connectivityManager2;
        connectivityManager2.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build(), this);
    }

    @Override // com.userleap.UserLeapInterface
    public final void logout() throws JSONException {
        si30.d(si30.a, "", "logout", 12);
        D = null;
        d("Sprig('logoutUser')", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r2.orientation != r7) goto L34;
     */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.app.Activity r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk30.onActivityCreated(android.app.Activity, android.os.Bundle):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Activity activity2;
        activity.getClass();
        pk30 pk30Var = pk30.a;
        boolean z2 = w;
        pk30Var.getClass();
        pk30.c(activity, z2);
        WeakReference weakReference = k;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            p();
        }
        if (activity.isChangingConfigurations() || h == null) {
            return;
        }
        ViewParent parent = u().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity2 = null;
                break;
            } else if (context instanceof Activity) {
                activity2 = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
                context.getClass();
            }
        }
        if (activity2 == null || activity2 == activity) {
            try {
                viewGroup.removeView(u());
                viewGroup.removeAllViews();
                si30 si30Var = si30.a;
                si30.c("Released " + tos.a.b(nl30.class).A() + " from stale parent " + viewGroup.getClass().getSimpleName() + " owned by " + activity.getClass().getSimpleName(), null, 0, 6);
            } catch (Exception e2) {
                si30 si30Var2 = si30.a;
                si30.c(u.j("Error releasing ", tos.a.b(nl30.class).A(), " from stale parent: ", e2.getMessage()), ezw.ERROR, 0, 4);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        oi30 oi30Var = q;
        if (oi30Var == null || !oi30Var.j()) {
            return;
        }
        if (!activity.isChangingConfigurations()) {
            si30 si30Var = si30.a;
            si30.c("Survey showing when activity paused without a configuration change - leaving normal cleanup enabled", ezw.WARNING, 0, 4);
            return;
        }
        si30 si30Var2 = si30.a;
        si30.c("Survey showing when activity paused for a configuration change", ezw.WARNING, 0, 4);
        v = true;
        w = true;
        Handler handlerS = s();
        n nVar = O;
        handlerS.removeCallbacks(nVar);
        s().postDelayed(nVar, 10000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        i(activity);
        f(xh30.m);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        if (v) {
            si30 si30Var = si30.a;
            si30.c("Saving survey restoration state", null, 0, 6);
            bundle.putBoolean("sprig_restore_survey", true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        super.onAvailable(network);
        boolean z2 = B;
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (z2) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            f(xh30.n);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        super.onLost(network);
        B = false;
    }

    @Override // com.userleap.UserLeapInterface
    public final void overrideUserInterfaceMode(lzw lzwVar) {
        lzwVar.getClass();
        f = lzwVar;
    }

    @Override // com.userleap.UserLeapInterface
    public final void pauseDisplayingSurveys() {
        e = true;
        dismissActiveSurvey();
        si30 si30Var = si30.a;
        si30.c("Pausing the display of surveys", null, 0, 6);
    }

    @Override // com.userleap.UserLeapInterface
    public final void presentSurvey(Activity activity) {
        View decorView;
        View rootView = null;
        if (!t) {
            si30 si30Var = si30.a;
            si30.c("No survey ready to present. Call track() and wait for it to be ready first.", ezw.WARNING, 0, 4);
            c(null, "No survey ready to present");
            return;
        }
        if (activity == null) {
            si30 si30Var2 = si30.a;
            si30.c("No activity provided to present survey. Attempting to find and use current activity.", ezw.DEBUG, 0, 4);
        }
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activity == null) {
            activity = activityM;
        }
        if (activity == null) {
            si30 si30Var3 = si30.a;
            si30.c("Unable to present survey. No activity provide and current activity could not be determined.", ezw.ERROR, 0, 4);
            dl30.g(n, "Unable to present survey.", "No activity provide and current activity could not be determined.", null, 28);
            c(s, "No activity available to present survey");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - I < 500) {
            si30 si30Var4 = si30.a;
            si30.c(d6e.j(jCurrentTimeMillis - I, "Survey presentation debounced - too soon after last presentation (", "ms < 500ms)"), ezw.WARNING, 0, 4);
            return;
        }
        I = jCurrentTimeMillis;
        si30 si30Var5 = si30.a;
        si30.c("Attempting to present survey using activity: " + activity, null, 0, 6);
        si30.c("Current activity is: " + activityM, null, 1, 2);
        if (!Intrinsics.f(activityM, activity)) {
            si30.b("Given activity is not current activity", ezw.WARNING, 2);
        }
        if (!h(activity)) {
            c(s, "Survey presentation precondition not met");
            return;
        }
        if (A(this, null, 3)) {
            c(s, "Conversational survey blocked due to orientation");
            dismissActiveSurvey();
            return;
        }
        Window window = activity.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            rootView = decorView.getRootView();
        }
        if (rootView != null) {
            Rect rect = new Rect();
            rootView.getWindowVisibleDisplayFrame(rect);
            int height = rootView.getHeight();
            if (height - rect.bottom > ((double) height) * 0.15d) {
                si30.c("Survey presentation blocked because keyboard is visible", ezw.WARNING, 0, 4);
                c(s, "Keyboard was visible");
                dismissActiveSurvey();
                return;
            }
        }
        f(new zb10(new WeakReference(activity), (byte) 14));
    }

    @Override // com.userleap.UserLeapInterface
    public final void presentSurveyWithId(String str, Function1 function1) throws JSONException {
        str.getClass();
        si30.d(si30.a, str, "presentSurveyWithId", 12);
        ht3 ht3Var = new ht3(function1, (byte) 6);
        String strF = rr4.f();
        K.put(strF, new EventPayload(str, null, null, null, null, null, ht3Var, 62, null));
        d(u.k("Sprig.mobileDisplaySurvey(", zti.X(str), ", ", zti.X(strF), ")"), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void removeEventListener(EventName eventName, EventListener eventListener) throws JSONException {
        int size;
        eventName.getClass();
        eventListener.getClass();
        si30.d(si30.a, eventName + " - " + eventListener, "removeEventListener", 12);
        Set set = (Set) si30.b.get(eventName);
        if (set == null) {
            size = 0;
        } else {
            set.remove(eventListener);
            size = set.size();
        }
        if (size != 0 || W.contains(eventName)) {
            return;
        }
        d("Sprig.removeEventListener(" + eventName.getValue() + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void removeVisitorAttributes(List list) throws JSONException {
        list.getClass();
        d("Sprig('removeAttributes', " + new JSONArray((Collection) list) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setBottomSafeArea(int i2) {
        d = i2;
    }

    @Override // com.userleap.UserLeapInterface
    public final void setEmailAddress(String str) throws JSONException {
        str.getClass();
        d("Sprig('setEmail', " + zti.X(str) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setKeyboardHeightForSurveyPlacement(Integer num) {
        si30 si30Var = si30.a;
        si30.c("Setting fixed keyboard height for surveys: " + num, ezw.WARNING, 0, 4);
        c = num;
    }

    @Override // com.userleap.UserLeapInterface
    public final void setLocale(String str) throws JSONException {
        str.getClass();
        d("Sprig.locale = ".concat(zti.X(str)), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setPartnerAnonymousId(String str) throws JSONException {
        str.getClass();
        d("Sprig('setPartnerAnonymousId', " + zti.X(str) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setPreviewKey(String str) throws JSONException {
        str.getClass();
        si30.d(si30.a, str, "setPreviewKey", 12);
        d("Sprig('setPreviewKey', " + zti.X(str) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setReplaySessionRecordingFormat(ReplaySessionRecordingFormat replaySessionRecordingFormat) {
        replaySessionRecordingFormat.getClass();
        si30.d(si30.a, null, "setReplayFormat(" + replaySessionRecordingFormat + ")", 13);
        G = replaySessionRecordingFormat;
        if (H) {
            b(replaySessionRecordingFormat);
        }
    }

    @Override // com.userleap.UserLeapInterface
    public final void setSessionReplayApprovalBlock(fk30 fk30Var) {
        throw null;
    }

    @Override // com.userleap.UserLeapInterface
    public final void setUserIdentifier(String str) throws JSONException {
        str.getClass();
        D = str;
        d("Sprig('setUserId', " + zti.X(str) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setVisitorAttribute(String str, boolean z2) throws JSONException {
        str.getClass();
        d(u.k("Sprig('setAttribute', ", zti.X(str), ", ", zti.X(String.valueOf(z2)), ")"), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setVisitorAttributes(Map map, String str, String str2) throws JSONException {
        map.getClass();
        String strX = "undefined";
        String strX2 = (str == null || str.length() == 0) ? "undefined" : zti.X(str);
        if (str2 != null && str2.length() != 0) {
            strX = zti.X(str2);
        }
        JSONObject jSONObject = new JSONObject(map);
        StringBuilder sbW = rr4.w("Sprig.mobileIdentifyAndSetAttributes(", strX2, ", ", strX, ", ");
        sbW.append(jSONObject);
        sbW.append(")");
        d(sbW.toString(), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void stopRecording() {
        si30.d(si30.a, null, "stopRecording", 13);
        rg30.f.f(ni30.USER_INITIATED);
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(EventPayload eventPayload) throws JSONException {
        ti30 ti30VarI;
        eventPayload.getClass();
        if (k("track(" + eventPayload + ")")) {
            return;
        }
        String strF = rr4.f();
        K.put(strF, eventPayload);
        vh30 vh30Var = new vh30(System.currentTimeMillis(), hi30.TRACK_EVENT, eventPayload.getEvent(), null, 8);
        si30.d(si30.a, String.valueOf(eventPayload), "track", 12);
        mj30 mj30Var = rg30.f.b;
        if (mj30Var != null && (ti30VarI = mj30Var.i()) != null) {
            ti30VarI.c(vh30Var);
        }
        Map<String, Object> properties = eventPayload.getProperties();
        Object jSONObject = properties != null ? new JSONObject(properties) : "undefined";
        String strX = zti.X(eventPayload.getEvent());
        String strX2 = zti.X(eventPayload.getUserId());
        String strX3 = zti.X(eventPayload.getPartnerAnonymousId());
        String strX4 = zti.X(strF);
        StringBuilder sbW = rr4.w("Sprig.mobileTrackEvent(", strX, ", ", strX2, ", ");
        sbW.append(strX3);
        sbW.append(", ");
        sbW.append(jSONObject);
        sbW.append(", ");
        r(b, u.p(sbW, strX4, ")"));
    }

    @Override // com.userleap.UserLeapInterface
    public final void trackAndPresent(EventPayload eventPayload, Activity activity) throws JSONException {
        eventPayload.getClass();
        if (k("trackAndPresent(" + eventPayload + ")")) {
            return;
        }
        si30.d(si30.a, eventPayload + " - " + activity, "trackAndPresent", 12);
        if (activity == null) {
            pi30 pi30Var = pi30.b;
            activity = pi30.m();
        }
        Application application = activity != null ? activity.getApplication() : null;
        if (activity != null) {
            if (o) {
                wg30 wg30Var = wg30.b;
                String event = eventPayload.getEvent();
                event.getClass();
                wg30.c.put(event, new WeakReference(activity));
            }
            if (application != null) {
                application.registerActivityLifecycleCallbacks(wg30.b);
            }
        }
        w04 w04Var = new w04(new zks(), application, eventPayload, (byte) 6);
        ovx ovxVar = new ovx(w04Var, (byte) 10);
        s().postDelayed(ovxVar, 30000L);
        eventPayload.setResultCallback(new wkh((byte) 2, w04Var, ovxVar, eventPayload, activity != null ? new WeakReference(activity) : null));
        track(eventPayload);
    }

    @Override // com.userleap.UserLeapInterface
    public final void turnOffSessionReplayCapture() {
        si30.d(si30.a, null, "turnOffSessionReplayCapture", 13);
        rg30.f.f(ni30.USER_INITIATED);
    }

    @Override // com.userleap.UserLeapInterface
    public final void unpauseDisplayingSurveys() {
        e = false;
        si30 si30Var = si30.a;
        si30.c("Unpausing the display of surveys", null, 0, 6);
    }

    public final void y() {
        if (!Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
            s().post(new n((byte) 26));
            return;
        }
        boolean z2 = Q;
        n nVar = S;
        if (z2) {
            si30 si30Var = si30.a;
            si30.c("recreateWebViewIfSafe skipped — already recreating", null, 0, 6);
            R = false;
            s().removeCallbacks(nVar);
            return;
        }
        if (h == null || i == null) {
            si30 si30Var2 = si30.a;
            si30.c("recreateWebViewIfSafe skipped — WebView not initialized", null, 0, 6);
            R = false;
            s().removeCallbacks(nVar);
            return;
        }
        oi30 oi30Var = q;
        if ((oi30Var != null && oi30Var.j()) || w) {
            if (!R) {
                R = true;
                si30 si30Var3 = si30.a;
                si30.c("recreateWebViewIfSafe deferred — survey showing or config change in progress; rebuild queued until it clears", null, 0, 6);
            }
            s().removeCallbacks(nVar);
            s().postDelayed(nVar, 5000L);
            return;
        }
        R = false;
        s().removeCallbacks(nVar);
        Q = true;
        s().removeCallbacks(N);
        si30 si30Var4 = si30.a;
        si30.c("Cancelled pending resetWebView before rebuild", null, 0, 6);
        si30.c("Recreating SprigWebView due to inactivity refresh", null, 0, 6);
        AtomicBoolean atomicBoolean = ml30.d;
        ml30.a = System.currentTimeMillis();
        try {
            try {
                SdkConfig.Companion.getClass();
                SdkConfig._isReady = false;
                ViewParent parent = u().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(u());
                }
                u().b();
                u().removeJavascriptInterface("android_hook");
                u().destroy();
                ml30.b();
                String str = C;
                if (str != null) {
                    si30.c("Existing visitor ID being injected back to SDK: ".concat(str), null, 0, 6);
                    Map map = F;
                    if (map == null) {
                        map = aaa.b;
                        map.getClass();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put("visitorId", str);
                    F = linkedHashMap;
                }
                V = System.currentTimeMillis();
                MutableContextWrapper mutableContextWrapper = i;
                if (mutableContextWrapper == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                nl30 nl30Var = new nl30(mutableContextWrapper, E, F, this);
                nl30Var.setImportantForAutofill(8);
                h = nl30Var;
                ml30.a();
                si30.c("SprigWebView recreated — waiting for onSdkReady", null, 0, 6);
                Q = false;
            } catch (Exception e2) {
                si30 si30Var5 = si30.a;
                si30.c("Error recreating SprigWebView: " + e2.getMessage(), ezw.ERROR, 0, 4);
            }
        } catch (Throwable th) {
            Q = false;
            throw th;
        }
    }

    @Override // com.userleap.UserLeapInterface
    public final void setVisitorAttribute(String str, String str2) throws JSONException {
        str.getClass();
        str2.getClass();
        d(u.k("Sprig('setAttribute', ", zti.X(str), ", ", zti.X(str2), ")"), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setVisitorAttribute(String str, int i2) throws JSONException {
        str.getClass();
        d(u.k("Sprig('setAttribute', ", zti.X(str), ", ", zti.X(String.valueOf(i2)), ")"), null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void configure(Context context, String str) {
        context.getClass();
        str.getClass();
        configure(context, str, null, null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void setVisitorAttributes(Map map) throws JSONException {
        map.getClass();
        d("Sprig('setAttributes', " + new JSONObject(map) + ")", null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void presentSurveyWithId(String str) throws JSONException {
        str.getClass();
        presentSurveyWithId(str, null);
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, null, null, null, null, null, null, 126, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void trackAndPresent(String str, q qVar) throws JSONException {
        str.getClass();
        qVar.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: trackAndPresent. Using Non-Deprecated call.", ezw.WARNING, 0, 4);
        trackAndPresent(new EventPayload(str, null, null, null, null, null, null, SyslogConstants.LOG_CLOCK, null), qVar);
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, Function1 function1) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, callback: ((SurveyState) -> Unit)?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, null, null, null, null, null, function1, 48, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void trackAndPresent(String str, String str2, q qVar) throws JSONException {
        str.getClass();
        qVar.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: trackAndPresent. Using Non-Deprecated call", ezw.WARNING, 0, 4);
        trackAndPresent(new EventPayload(str, str2, null, null, null, null, null, SyslogConstants.LOG_CLOCK, null), qVar);
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, Function1 function1) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, userId: String?, callback: ((SurveyState) -> Unit)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, null, null, null, null, function1, 48, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void trackAndPresent(String str, String str2, String str3, q qVar) throws JSONException {
        str.getClass();
        qVar.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: trackAndPresent. Using Non-Deprecated call", ezw.WARNING, 0, 4);
        trackAndPresent(new EventPayload(str, str2, str3, null, null, null, null, SyslogConstants.LOG_CLOCK, null), qVar);
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, String str3) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, userId: String?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, str3, null, null, null, null, 32, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, String str3, Function1 function1) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, UserId: String? partnerAnonymousId: String?, callback: ((SurveyState) -> Unit)?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, str3, null, null, null, function1, 48, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, Map map) throws JSONException {
        str.getClass();
        map.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, properties: Map<String, Any>)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, null, null, map, null, null, null, 32, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, Map map, Function1 function1) throws JSONException {
        str.getClass();
        map.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, properties: Map<String, Any>, callback: ((SurveyState) -> Unit)?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, null, null, map, null, null, function1, 48, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, Map map, Function1 function1) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, userUd: String?, propertis: Map<String, Any>?, callback: ((SurveyState) -> Unit)?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, null, map, null, null, function1, 48, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, String str3, Map map) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, userId: String?, partnerAnonymousId: String?, properties: Map<String, Any>?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, str3, map, null, null, null, 32, null));
    }

    @Override // com.userleap.UserLeapInterface
    public final void track(String str, String str2, String str3, Map map, Function1 function1) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.c("Deprecated SDK API call: track. Using Non-Deprecated call: track(event: String, userId: String?, partnerAnonymousId: String?, properties: Map<String, Any>?, callback: ((SurveyState) -> Unit)?)", ezw.WARNING, 0, 4);
        track(new EventPayload(str, str2, str3, map, null, null, function1, 48, null));
    }
}
