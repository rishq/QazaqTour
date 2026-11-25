package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cct {
    public static boolean b;
    public static final cct a = new cct();
    public static final ArrayList c = new ArrayList();
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();

    public static final void a() {
        if (qp6.a.contains(cct.class)) {
            return;
        }
        try {
            b = true;
            a.c();
        } catch (Throwable th) {
            qp6.a(cct.class, th);
        }
    }

    public final String b(String str, String str2) {
        try {
            if (!qp6.a.contains(this)) {
                try {
                    for (bct bctVar : new ArrayList(c)) {
                        if (bctVar != null && Intrinsics.f(str, bctVar.a)) {
                            for (String str3 : bctVar.b.keySet()) {
                                if (Intrinsics.f(str2, str3)) {
                                    return (String) bctVar.b.get(str3);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    Log.w("cct", "getMatchedRuleType failed", e);
                }
            }
            return null;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final void c() {
        String str;
        CopyOnWriteArraySet copyOnWriteArraySet = d;
        ArrayList arrayList = c;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            avc avcVar = avc.a;
            xuc xucVarF = avc.f(y8c.b(), false);
            if (xucVarF != null && (str = xucVarF.l) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                arrayList.clear();
                copyOnWriteArraySet.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        next.getClass();
                        HashMap map = new HashMap();
                        bct bctVar = new bct();
                        bctVar.a = next;
                        bctVar.b = map;
                        if (jSONObjectOptJSONObject != null) {
                            bctVar.b = bb20.y(jSONObjectOptJSONObject);
                            arrayList.add(bctVar);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(next);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
