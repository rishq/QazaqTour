package defpackage;

import android.app.Activity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class apx {
    public static final apx a = new apx();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final LinkedHashSet c = new LinkedHashSet();
    public static final LinkedHashSet d = new LinkedHashSet();

    public static final synchronized void a() {
        if (qp6.a.contains(apx.class)) {
            return;
        }
        try {
            y8c.c().execute(new n((byte) 18));
        } catch (Throwable th) {
            qp6.a(apx.class, th);
        }
    }

    public static final void d(Activity activity) {
        Set set = qp6.a;
        if (set.contains(apx.class)) {
            return;
        }
        try {
            if (b.get()) {
                boolean z = false;
                if (!set.contains(egc.class)) {
                    try {
                        z = egc.g;
                    } catch (Throwable th) {
                        qp6.a(egc.class, th);
                    }
                }
                if (z) {
                    if (c.isEmpty()) {
                        if (!d.isEmpty()) {
                        }
                    }
                    HashMap map = ql20.e;
                    mbj.n0(activity);
                    return;
                }
            }
            HashMap map2 = ql20.e;
            mbj.o0(activity);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            qp6.a(apx.class, th2);
        }
    }

    public final void b() {
        String str;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            avc avcVar = avc.a;
            xuc xucVarF = avc.f(y8c.b(), false);
            if (xucVarF != null && (str = xucVarF.k) != null) {
                c(str);
                if (c.isEmpty() && d.isEmpty()) {
                    return;
                }
                b7l b7lVar = b7l.a;
                File fileE = b7l.e(y6l.MTML_APP_EVENT_PREDICTION);
                if (fileE == null) {
                    return;
                }
                egc.J(fileE);
                WeakReference weakReference = oi.k;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void c(String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    LinkedHashSet linkedHashSet = c;
                    String string = jSONArray2.getString(i2);
                    string.getClass();
                    linkedHashSet.add(string);
                    if (i3 >= length2) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i4 = i + 1;
                LinkedHashSet linkedHashSet2 = d;
                String string2 = jSONArray.getString(i);
                string2.getClass();
                linkedHashSet2.add(string2);
                if (i4 >= length) {
                    return;
                } else {
                    i = i4;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
