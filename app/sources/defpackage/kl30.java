package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.webkit.JavascriptInterface;
import com.google.gson.Gson;
import com.userleap.EventPayload;
import com.userleap.SurveyState;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.data.SdkConfig;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kl30 {
    public final /* synthetic */ zk30 a;
    public final /* synthetic */ nl30 b;
    public final /* synthetic */ String c;

    public kl30(zk30 zk30Var, nl30 nl30Var, String str) {
        this.a = zk30Var;
        this.b = nl30Var;
        this.c = str;
    }

    @JavascriptInterface
    public final String environment() {
        return this.c;
    }

    @JavascriptInterface
    public final void getDismissOnPageChange(boolean z) {
        si30 si30Var = si30.a;
        si30.e(12, String.valueOf(z), "getDismissOnPageChange");
        il30 dismissOnPageChangeListener = this.b.getDismissOnPageChangeListener();
        if (dismissOnPageChangeListener != null) {
            v90 v90Var = (v90) dismissOnPageChangeListener;
            AtomicBoolean atomicBoolean = (AtomicBoolean) v90Var.c;
            w0v w0vVar = (w0v) v90Var.d;
            aiv aivVar = (aiv) v90Var.e;
            zk30 zk30Var = zk30.b;
            if (atomicBoolean.compareAndSet(false, true)) {
                zk30Var.getClass();
                zk30.s().removeCallbacks(w0vVar);
                aivVar.invoke(Boolean.valueOf(z));
            }
            zk30Var.getClass();
            zk30.u().setDismissOnPageChangeListener(null);
        }
    }

    @JavascriptInterface
    public final void onSdkEvent(String str, String str2) {
        str.getClass();
        str2.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str + ": " + str2, "onSdkEvent");
        this.a.getClass();
        zk30.w(str, str2);
    }

    @JavascriptInterface
    public final void postJSConsoleMessage(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "postJSConsoleMessage");
        JSONObject jSONObject = new JSONObject(str);
        nl30 nl30Var = this.b;
        try {
            ect ectVar = gct.c;
            String string = jSONObject.getString(LinkHeader.Parameters.Type);
            string.getClass();
            String string2 = jSONObject.getString("level");
            string2.getClass();
            String string3 = jSONObject.getString(ContentType.Message.TYPE);
            string3.getClass();
            nl30Var.setLastJSMessage$userleap_release(new jl30(string, string2, string3));
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    @JavascriptInterface
    public final void scheduleOrCaptureReplay(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "scheduleOrCaptureReplay");
        this.a.getClass();
        rg30 rg30Var = rg30.f;
        if (rg30.g || rg30.h.get() != null) {
            si30.c("Ignoring replay request: session replay capture has been turned off.", null, 0, 6);
            dl30.i(zk30.n, "Ignoring replay request: session replay capture has been turned off", null, "turnOffSessionReplayCapture() was called. Replays stay off until the app is restarted.", null, 58);
            return;
        }
        si30.c("No replay approval block was implemented by the host app. Replay capture will begin.", null, 0, 6);
        si30.d(si30Var, str, "onScheduleOrCaptureReplay", 12);
        try {
            SdkConfig.Companion.getClass();
            if (SdkConfig.instance != null) {
                zk30.b(zk30.G);
                rg30 rg30Var2 = rg30.f;
                ReplayRequest.Companion.getClass();
                ReplayRequest replayRequest = (ReplayRequest) new Gson().fromJson(str, ReplayRequest.class);
                replayRequest.setLookAheadSeconds(replayRequest.getSeconds());
                rg30Var2.g(replayRequest);
            }
        } catch (Exception e) {
            dl30.g(zk30.n, "Problem parsing replayCapture response", null, u.j("data: ", str, ", exception: ", e.getMessage()), 26);
            si30 si30Var2 = si30.a;
            si30.c(u.j("onScheduleOrCaptureReplay data was invalid: ", str, " - ", e.getMessage()), ezw.ERROR, 0, 4);
        }
    }

    @JavascriptInterface
    public final void sdkReady(String str) throws JSONException {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "sdkReady");
        this.a.getClass();
        SdkConfig.Companion.getClass();
        if (SdkConfig._isReady) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ml30.a > 0) {
            int i = zk30.U;
            if (ml30.a > 0) {
                ArrayList arrayList = ml30.f;
                if (ml30.d.compareAndSet(true, false)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Future) it.next()).cancel(true);
                    }
                    arrayList.clear();
                    ml30.g.removeCallbacks(ml30.h);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = ml30.a;
                long j2 = jCurrentTimeMillis2 - j;
                long j3 = ml30.b;
                long j4 = ml30.c;
                StringBuilder sbP = fbu.p(j2, "WebView rebuild complete — total=", "ms (teardown=");
                sbP.append(j3 - j);
                u.B(j4 - j3, "ms, create=", "ms, sdkReady=", sbP);
                sbP.append(jCurrentTimeMillis2 - j4);
                sbP.append("ms), staleCount=");
                sbP.append(i);
                sbP.append("");
                si30.c(sbP.toString(), null, 0, 6);
                ml30.a = 0L;
            }
        } else {
            long j5 = jCurrentTimeMillis - zk30.L;
            long j6 = jCurrentTimeMillis - zk30.M;
            si30.c("⏱️ Elapsed Time for SDK Configuration:", null, 0, 6);
            si30.c(d6e.r(new StringBuilder("total="), "ms", j5), null, 1, 2);
            si30.c(d6e.r(new StringBuilder("webView="), "ms", j6), null, 2, 2);
        }
        try {
            SdkConfig.instance = (SdkConfig) new Gson().fromJson(str, SdkConfig.class);
            SdkConfig._isReady = true;
            zk30.T = System.currentTimeMillis();
            String str2 = zk30.D;
            if (str2 != null) {
                zk30.b.setUserIdentifier(str2);
            }
            aiv aivVar = new aiv(str, (byte) 1);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            w0v w0vVar = new w0v(atomicBoolean, aivVar, (byte) 29);
            zk30.u().setDismissOnPageChangeListener(new v90(atomicBoolean, w0vVar, aivVar, (byte) 26));
            zk30.s().postDelayed(w0vVar, 5000L);
            zk30.d("android_hook.getDismissOnPageChange(Sprig._config.dismissOnPageChange)", null);
        } catch (Exception e) {
            dl30.g(zk30.n, "Problem with SDK config data.", null, u.j("data: ", str, ", exception: ", e.getMessage()), 26);
        }
    }

    @JavascriptInterface
    public final void surveyCallback(String str, String str2, String str3) {
        String str4;
        long jOptLong;
        d6e.y(str, str2, str3);
        si30 si30Var = si30.a;
        si30.e(12, u.k(str, ServerSentEventKt.COLON, str2, ": data: ", str3), "surveyCallback");
        if (bti.J(str2) == null) {
            dl30.g(this.b.b, "Survey state could not be converted.", null, d6e.B("State received was ", str2, "."), 26);
        }
        zk30 zk30Var = this.a;
        SurveyState surveyStateJ = bti.J(str2);
        if (surveyStateJ == null) {
            surveyStateJ = SurveyState.DISABLED;
        }
        zk30Var.getClass();
        surveyStateJ.getClass();
        zk30.T = System.currentTimeMillis();
        zk30.t = false;
        zk30.w("SURVEY_STATE_RETURNED", str3);
        EventPayload eventPayload = (EventPayload) zk30.K.remove(str);
        boolean z = zk30.e;
        if (z || eventPayload == null) {
            if (z) {
                si30.c("Surveys paused. Dismissing request and ignoring.", ezw.WARNING, 0, 4);
                str4 = "Surveys are paused";
            } else {
                si30.c("No matching survey in the queue. Dismissing request and ignoring.", ezw.WARNING, 0, 4);
                str4 = "Survey was dismissed before callback";
            }
            zk30.c(zk30.n(str3), str4);
            zk30Var.dismissActiveSurvey();
            return;
        }
        if (surveyStateJ == SurveyState.READY || surveyStateJ == SurveyState.PREVIOUS_SURVEY_READY) {
            zk30.t = true;
        }
        if (surveyStateJ == SurveyState.PREVIOUS_SURVEY_READY) {
            zk30.c(zk30.n(str3), "A previous survey is already waiting to be presented");
        }
        try {
            jOptLong = new JSONObject(str3).optLong("delay", 0L);
        } catch (Exception unused) {
            jOptLong = 0;
        }
        vtx vtxVar = new vtx(eventPayload, surveyStateJ, str3, (byte) 7);
        if (jOptLong > 0) {
            si30 si30Var2 = si30.a;
            si30.c(d6e.j(jOptLong, "Delaying survey presentation by ", "ms"), ezw.DEBUG, 0, 4);
            zk30.b.getClass();
            zk30.s().postDelayed(vtxVar, jOptLong);
        } else {
            vtxVar.run();
        }
        zk30.u = vtxVar;
    }

    @JavascriptInterface
    public final void surveyClosed(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyClosed");
        this.a.getClass();
        zk30.w("SURVEY_CLOSED", str);
    }

    @JavascriptInterface
    public final void surveyHeight(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyHeight");
        this.a.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object objOpt = jSONObject.opt("contentFrameHeight");
            Number number = objOpt instanceof Number ? (Number) objOpt : null;
            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
            int i = jSONObject.getInt("survey.id");
            if (dValueOf == null) {
                zk30.m(str);
                return;
            }
            si30.c("Height of survey received: " + dValueOf + ": " + str, null, 0, 6);
            zk30.f(new xk30(i, dValueOf));
        } catch (JSONException unused) {
            zk30.m(str);
        }
    }

    @JavascriptInterface
    public final void surveyPresented(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyPresented");
        this.a.getClass();
    }

    @JavascriptInterface
    public final void surveyWidth(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyWidth");
        this.a.getClass();
    }

    @JavascriptInterface
    public final void surveyWillAppear(String str) {
        ti30 ti30VarI;
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyWillAppear");
        this.a.getClass();
        mj30 mj30Var = rg30.f.b;
        if (mj30Var == null || (ti30VarI = mj30Var.i()) == null) {
            return;
        }
        ti30VarI.c(new vh30(System.currentTimeMillis(), hi30.SHOW_SURVEY, null, Integer.valueOf(new JSONObject(str).getInt("survey.id")), 4));
    }

    @JavascriptInterface
    public final void surveyWillClose(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyWillClose");
        this.a.getClass();
        zk30.w("SURVEY_WILL_CLOSE", str);
    }

    @JavascriptInterface
    public final void surveyWillDismiss(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyWillDismiss");
        this.a.getClass();
        zk30.v(str);
    }

    @JavascriptInterface
    public final void surveyWillPresent(String str) {
        Resources resources;
        Configuration configuration;
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "surveyWillPresent");
        this.a.getClass();
        zk30.T = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                int i = jSONObject.getInt("survey.id");
                LinkedHashMap linkedHashMap = zk30.r;
                Integer numValueOf = Integer.valueOf(i);
                Object objOpt = jSONObject.opt("layout");
                Integer numValueOf2 = null;
                linkedHashMap.put(numValueOf, objOpt instanceof String ? (String) objOpt : null);
                zk30.s = Integer.valueOf(i);
                if (Intrinsics.f(linkedHashMap.get(Integer.valueOf(i)), "conversational")) {
                    pi30 pi30Var = pi30.b;
                    Activity activityM = pi30.m();
                    if (activityM != null && (resources = activityM.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                        numValueOf2 = Integer.valueOf(configuration.orientation);
                    }
                    zk30.y = numValueOf2;
                }
                zk30.w("SURVEY_RETURNED", str);
            } catch (Exception e) {
                dl30 dl30Var = zk30.n;
                String strConcat = "willPresent event missing survey ID: ".concat(str);
                String message = e.getMessage();
                dl30.i(dl30Var, strConcat, null, message == null ? "" : message, lza.b(e), 50);
            }
        } catch (Exception e2) {
            dl30 dl30Var2 = zk30.n;
            String strConcat2 = "invalid willPresent event data: ".concat(str);
            String message2 = e2.getMessage();
            dl30.i(dl30Var2, strConcat2, null, message2 == null ? "" : message2, lza.b(e2), 50);
        }
    }

    @JavascriptInterface
    public final void textFieldBlurred() {
        si30 si30Var = si30.a;
        si30.e(12, null, "textFieldBlurred");
        xh30 xh30Var = xh30.o;
        this.a.getClass();
        zk30.f(xh30Var);
    }

    @JavascriptInterface
    public final void textFieldFocused(String str) {
        str.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str, "textFieldFocused");
        this.a.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Rect rect = new Rect();
            Object objOpt = jSONObject.opt("top");
            Number number = objOpt instanceof Number ? (Number) objOpt : null;
            rect.top = number != null ? number.intValue() : 0;
            Object objOpt2 = jSONObject.opt("left");
            Number number2 = objOpt2 instanceof Number ? (Number) objOpt2 : null;
            rect.left = number2 != null ? number2.intValue() : 0;
            Object objOpt3 = jSONObject.opt("bottom");
            Number number3 = objOpt3 instanceof Number ? (Number) objOpt3 : null;
            rect.bottom = number3 != null ? number3.intValue() : 0;
            Object objOpt4 = jSONObject.opt("right");
            Number number4 = objOpt4 instanceof Number ? (Number) objOpt4 : null;
            rect.right = number4 != null ? number4.intValue() : 0;
            oi30 oi30Var = zk30.q;
            if (oi30Var != null) {
                oi30Var.k(rect);
            }
        } catch (JSONException unused) {
            si30 si30Var2 = si30.a;
            si30.c("Unable to parse text field boundary: ".concat(str), ezw.ERROR, 0, 4);
        }
    }

    @JavascriptInterface
    public final void visitorIdUpdated(String str, String str2) {
        str.getClass();
        str2.getClass();
        si30 si30Var = si30.a;
        si30.e(12, str2, "visitorIdUpdated");
        this.a.getClass();
        zk30.C = str;
        zk30.w("VISITOR_ID_UPDATED", str2);
    }
}
