package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.mapbox.common.LifecycleMonitorAndroid;
import com.mapbox.common.LifecycleMonitoringState;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er5 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ er5(Map.Entry entry, LifecycleMonitoringState lifecycleMonitoringState, String str) {
        this.b = (byte) 5;
        this.d = entry;
        this.e = lifecycleMonitoringState;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectOptJSONObject;
        boolean zBooleanValue = true;
        switch (this.b) {
            case 0:
                azs azsVar = (azs) this.d;
                String str = (String) this.c;
                uq5 uq5Var = (uq5) this.e;
                z930 z930Var = azsVar.a;
                ic0 ic0Var = (ic0) ((Cfor) z930Var.c).get();
                if (ic0Var == null) {
                    return;
                }
                JSONObject jSONObject = uq5Var.e;
                if (jSONObject.length() < 1) {
                    return;
                }
                JSONObject jSONObject2 = uq5Var.b;
                if (jSONObject2.length() >= 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("choiceId");
                    if (strOptString.isEmpty()) {
                        return;
                    }
                    synchronized (((Map) z930Var.d)) {
                        try {
                            if (!strOptString.equals(((Map) z930Var.d).get(str))) {
                                ((Map) z930Var.d).put(str, strOptString);
                                Bundle bundle = new Bundle();
                                bundle.putString("arm_key", str);
                                bundle.putString("arm_value", jSONObject2.optString(str));
                                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                                lc0 lc0Var = (lc0) ic0Var;
                                lc0Var.a("fp", "personalization_assignment", bundle);
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("_fpid", strOptString);
                                lc0Var.a("fp", "_fpc", bundle2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                aq6 aq6Var = (aq6) this.d;
                String str2 = (String) this.c;
                String str3 = (String) this.e;
                xp6 xp6Var = aq6Var.h;
                xp6Var.getClass();
                try {
                    ((oh9) xp6Var.d.d).l(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = xp6Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                a61 a61Var = (a61) this.d;
                uq50 uq50Var = (uq50) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.e;
                try {
                    rqd rqdVarO = o41.o(a61Var.a);
                    if (rqdVarO == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    qqd qqdVar = (qqd) rqdVarO.a;
                    synchronized (qqdVar.c) {
                        qqdVar.e = threadPoolExecutor;
                        break;
                    }
                    rqdVarO.a.a(new t8a(uq50Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    uq50Var.S(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 3:
                noa noaVar = (noa) this.d;
                Intent intent = (Intent) this.c;
                hey heyVar = (hey) this.e;
                try {
                    noaVar.handleIntent(intent);
                    return;
                } finally {
                    heyVar.b(null);
                }
            case 4:
                ((GaugeManager) this.d).lambda$stopCollectingGauges$3((String) this.c, (aq1) this.e);
                return;
            case 5:
                LifecycleMonitorAndroid.notifyObservers$lambda$4$lambda$2$lambda$1((Map.Entry) this.d, (LifecycleMonitoringState) this.e, (String) this.c);
                return;
            case 6:
                wbr wbrVar = (wbr) this.d;
                puv puvVar = (puv) this.c;
                la30 la30Var = (la30) this.e;
                try {
                    zBooleanValue = ((Boolean) puvVar.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (wbrVar.k) {
                    try {
                        r830 r830VarC = ghz.c(la30Var.e);
                        String str4 = r830VarC.a;
                        if (wbrVar.c(str4) == la30Var) {
                            wbrVar.b(str4);
                        }
                        tgj.d().a(wbr.l, wbr.class.getSimpleName() + ServerSentEventKt.SPACE + str4 + " executed; reschedule = " + zBooleanValue);
                        Iterator it = wbrVar.j.iterator();
                        while (it.hasNext()) {
                            ((a0b) it.next()).a(r830VarC, zBooleanValue);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 7:
                ((SessionManager) this.d).lambda$setApplicationContext$0((Context) this.c, (PerfSession) this.e);
                return;
            case 8:
                ar00 ar00Var = (ar00) this.d;
                jaz jazVar = (jaz) this.c;
                aq1 aq1Var = (aq1) this.e;
                rup rupVarY = sup.y();
                rupVarY.k();
                ((sup) rupVarY.c).C(jazVar);
                ar00Var.d(rupVarY, aq1Var);
                return;
            default:
                ar00 ar00Var2 = (ar00) this.d;
                oym oymVar = (oym) this.c;
                aq1 aq1Var2 = (aq1) this.e;
                ar00Var2.getClass();
                rup rupVarY2 = sup.y();
                rupVarY2.k();
                ((sup) rupVarY2.c).B(oymVar);
                ar00Var2.d(rupVarY2, aq1Var2);
                return;
        }
    }

    public /* synthetic */ er5(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.e = obj3;
    }
}
