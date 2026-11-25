package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pk20 {
    public static final String e;
    public final WeakReference b;
    public Timer c;
    public String d = null;
    public final Handler a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = pk20.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        e = canonicalName;
    }

    public pk20(Activity activity) {
        this.b = new WeakReference(activity);
    }

    public static final String a() {
        if (qp6.a.contains(pk20.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            qp6.a(pk20.class, th);
            return null;
        }
    }

    public final void b(e4f e4fVar, String str) {
        String str2 = e;
        Set set = qp6.a;
        if (set.contains(this) || e4fVar == null) {
            return;
        }
        try {
            h4f h4fVarC = e4fVar.c();
            try {
                JSONObject jSONObject = h4fVarC.b;
                if (jSONObject == null) {
                    Log.e(str2, Intrinsics.j(h4fVarC.c, "Error sending UI component tree to Facebook: "));
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    ug5 ug5Var = ahj.d;
                    ug5.p(ohj.APP_EVENTS, str2, "Successfully send UI component tree to server");
                    this.d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z = jSONObject.getBoolean("is_app_indexing_enabled");
                    us4 us4Var = us4.a;
                    if (set.contains(us4.class)) {
                        return;
                    }
                    try {
                        us4.g.set(z);
                    } catch (Throwable th) {
                        qp6.a(us4.class, th);
                    }
                }
            } catch (JSONException e2) {
                Log.e(str2, "Error decoding server response.", e2);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    public final void c() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            try {
                y8c.c().execute(new w0v(this, new ok20(this), (byte) 17));
            } catch (RejectedExecutionException e2) {
                Log.e(e, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
