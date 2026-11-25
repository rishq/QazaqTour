package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.JsonWriter;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbud;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class za50 implements dn1, k250, pq30, y050, g150, l150, q150, a150, xr50 {
    public final List b;
    public final ua50 c;
    public long d;

    public za50(ua50 ua50Var, av40 av40Var) {
        this.c = ua50Var;
        this.b = Collections.singletonList(av40Var);
    }

    @Override // defpackage.l150
    public final void C(Context context) {
        G(l150.class, "onResume", context);
    }

    @Override // defpackage.q150
    public final void D0() {
        g470.A.getClass();
        zvz.N("Ad Request Latency : " + (SystemClock.elapsedRealtime() - this.d));
        G(q150.class, "onAdLoaded", new Object[0]);
    }

    public final void G(Class cls, String str, Object... objArr) {
        String simpleName = cls.getSimpleName();
        List list = this.b;
        String strConcat = "Event-".concat(simpleName);
        ua50 ua50Var = this.c;
        ua50Var.getClass();
        if (((Boolean) ec40.a.e()).booleanValue()) {
            ua50Var.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(jCurrentTimeMillis);
                jsonWriter.name("source").value(strConcat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    jsonWriter.value(obj != null ? obj.toString() : null);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException e) {
                zvz.U("unable to log", e);
            }
            zvz.V("AD-DBG ".concat(String.valueOf(stringWriter.toString())));
        }
    }

    @Override // defpackage.g150
    public final void L() {
        G(g150.class, "onAdImpression", new Object[0]);
    }

    @Override // defpackage.xr50
    public final void a(ur50 ur50Var, String str) {
        G(vr50.class, "onTaskSucceeded", str);
    }

    @Override // defpackage.xr50
    public final void b(ur50 ur50Var, String str, Throwable th) {
        G(vr50.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        G(a150.class, "onAdFailedToLoad", Integer.valueOf(zzeVar.b), zzeVar.c, zzeVar.d);
    }

    @Override // defpackage.y050
    public final void c() {
        G(y050.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // defpackage.y050
    public final void d() {
        G(y050.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // defpackage.pq30
    public final void f0() {
        G(pq30.class, "onAdClicked", new Object[0]);
    }

    @Override // defpackage.xr50
    public final void g(String str) {
        G(vr50.class, "onTaskCreated", str);
    }

    @Override // defpackage.y050
    public final void i() {
        G(y050.class, "onAdClosed", new Object[0]);
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
        G(y050.class, "onRewarded", qm40Var, str, str2);
    }

    @Override // defpackage.xr50
    public final void l(ur50 ur50Var, String str) {
        G(vr50.class, "onTaskStarted", str);
    }

    @Override // defpackage.y050
    public final void n() {
        G(y050.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // defpackage.y050
    public final void p() {
        G(y050.class, "onAdOpened", new Object[0]);
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        g470.A.getClass();
        this.d = SystemClock.elapsedRealtime();
        G(k250.class, "onAdRequest", new Object[0]);
    }

    @Override // defpackage.l150
    public final void s(Context context) {
        G(l150.class, "onDestroy", context);
    }

    @Override // defpackage.l150
    public final void t(Context context) {
        G(l150.class, "onPause", context);
    }

    @Override // defpackage.dn1
    public final void y(String str, String str2) {
        G(dn1.class, "onAppEvent", str, str2);
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
    }
}
