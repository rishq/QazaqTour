package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gxa {
    public static boolean b;
    public static final gxa a = new gxa();
    public static final ArrayList c = new ArrayList();
    public static final HashSet d = new HashSet();

    public static final void a() {
        if (qp6.a.contains(gxa.class)) {
            return;
        }
        try {
            b = true;
            a.b();
        } catch (Throwable th) {
            qp6.a(gxa.class, th);
        }
    }

    public static final void c(ArrayList arrayList) {
        if (qp6.a.contains(gxa.class)) {
            return;
        }
        try {
            if (b) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (d.contains(((zm1) it.next()).e)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            qp6.a(gxa.class, th);
        }
    }

    public final synchronized void b() {
        try {
            if (qp6.a.contains(this)) {
                return;
            }
            try {
                avc avcVar = avc.a;
                xuc xucVarF = avc.f(y8c.b(), false);
                if (xucVarF == null) {
                    return;
                }
                String str = xucVarF.l;
                if (str != null && str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    c.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            if (jSONObject2.optBoolean("is_deprecated_event")) {
                                HashSet hashSet = d;
                                next.getClass();
                                hashSet.add(next);
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                                next.getClass();
                                ArrayList arrayList = new ArrayList();
                                fxa fxaVar = new fxa();
                                fxaVar.a = next;
                                fxaVar.b = arrayList;
                                if (jSONArrayOptJSONArray != null) {
                                    fxaVar.b = bb20.w(jSONArrayOptJSONArray);
                                }
                                c.add(fxaVar);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
