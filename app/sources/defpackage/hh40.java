package defpackage;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzcec;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hh40 implements eh40, xh40 {
    public final gt40 b;

    public hh40(Context context, VersionInfoParcel versionInfoParcel) throws zzcec {
        u4u u4uVar = g470.A.d;
        gt40 gt40VarF = u4u.f(context, new cu40(0, 0, 0), "", false, false, null, null, versionInfoParcel, null, null, new i840(), null, null, null, null);
        this.b = gt40VarF;
        gt40VarF.K().setWillNotDraw(true);
    }

    public static final void g(Runnable runnable) {
        sp50 sp50Var = ua40.f.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            zvz.N("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            zvz.N("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (m170.l.post(runnable)) {
                return;
            }
            zvz.W("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    @Override // defpackage.ih40
    public final void a(String str, String str2) {
        l(str + "(" + str2 + ");");
    }

    @Override // defpackage.ch40
    public final /* synthetic */ void b(String str, JSONObject jSONObject) {
        dh40.c(this, jSONObject);
    }

    @Override // defpackage.ch40
    public final void c(String str, Map map) {
        try {
            b("openIntentAsync", ua40.f.a.i((HashMap) map));
        } catch (JSONException unused) {
            zvz.W("Could not convert parameters to JSON.");
        }
    }

    @Override // defpackage.xh40
    public final void i(String str, jf40 jf40Var) {
        this.b.r0(str, new hpk(jf40Var, (byte) 28));
    }

    @Override // defpackage.xh40
    public final void k(String str, jf40 jf40Var) {
        this.b.c1(str, new gh40(this, jf40Var));
    }

    @Override // defpackage.eh40, defpackage.ih40
    public final void l(String str) {
        zvz.N("invokeJavascript on adWebView from js");
        g(new d660(this, str, (byte) 21));
    }

    @Override // defpackage.ih40
    public final void n(String str, JSONObject jSONObject) {
        a(str, jSONObject.toString());
    }
}
