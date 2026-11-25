package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ok20 extends TimerTask {
    public final /* synthetic */ pk20 b;

    public ok20(pk20 pk20Var) {
        this.b = pk20Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        try {
            boolean zContains = qp6.a.contains(pk20.class);
            Handler handler = null;
            pk20 pk20Var = this.b;
            if (zContains) {
                weakReference = null;
            } else {
                try {
                    weakReference = pk20Var.b;
                } catch (Throwable th) {
                    qp6.a(pk20.class, th);
                    weakReference = null;
                }
            }
            Activity activity = (Activity) weakReference.get();
            View viewX = ln1.X(activity);
            if (activity != null && viewX != null) {
                String simpleName = activity.getClass().getSimpleName();
                us4 us4Var = us4.a;
                boolean z = false;
                if (!qp6.a.contains(us4.class)) {
                    try {
                        z = us4.g.get();
                    } catch (Throwable th2) {
                        qp6.a(us4.class, th2);
                    }
                }
                if (z) {
                    FutureTask futureTask = new FutureTask(new mh9(viewX));
                    if (!qp6.a.contains(pk20.class)) {
                        try {
                            handler = pk20Var.a;
                        } catch (Throwable th3) {
                            qp6.a(pk20.class, th3);
                        }
                    }
                    handler.post(futureTask);
                    String str = "";
                    try {
                        str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                    } catch (Exception e) {
                        Log.e(pk20.a(), "Failed to take screenshot.", e);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("screenname", simpleName);
                        jSONObject.put("screenshot", str);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(nk20.d(viewX));
                        jSONObject.put("view", jSONArray);
                    } catch (JSONException unused) {
                        Log.e(pk20.a(), "Failed to create JSONObject");
                    }
                    String string = jSONObject.toString();
                    string.getClass();
                    Set set = qp6.a;
                    if (set.contains(pk20.class)) {
                        return;
                    }
                    try {
                        if (set.contains(pk20Var)) {
                            return;
                        }
                        try {
                            y8c.c().execute(new w0v(string, pk20Var, (byte) 18));
                        } catch (Throwable th4) {
                            qp6.a(pk20Var, th4);
                        }
                    } catch (Throwable th5) {
                        qp6.a(pk20.class, th5);
                    }
                }
            }
        } catch (Exception e2) {
            Log.e(pk20.a(), "UI Component tree indexing failure!", e2);
        }
    }
}
