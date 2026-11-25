package defpackage;

import android.os.Bundle;
import com.facebook.FacebookException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zm1 implements Serializable {
    public static final HashSet g = new HashSet();
    public final JSONObject b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;

    public zm1(String str, String str2, Double d, Bundle bundle, boolean z, boolean z2, UUID uuid) throws JSONException {
        str.getClass();
        str2.getClass();
        this.c = z;
        this.d = z2;
        this.e = str2;
        cb60.L(str2);
        JSONObject jSONObject = new JSONObject();
        cct cctVar = cct.a;
        Set set = qp6.a;
        String str3 = null;
        if (!set.contains(cct.class)) {
            try {
                if (cct.b) {
                    cct cctVar2 = cct.a;
                    boolean zContains = false;
                    if (!set.contains(cctVar2)) {
                        try {
                            zContains = cct.d.contains(str2);
                        } catch (Throwable th) {
                            qp6.a(cctVar2, th);
                        }
                    }
                    if (zContains) {
                        str2 = "_removed_";
                    }
                }
                str3 = str2;
            } catch (Throwable th2) {
                qp6.a(cct.class, th2);
            }
        }
        jSONObject.put("_eventName", str3);
        jSONObject.put("_eventName_md5", cb60.F(str3));
        jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            String str4 = this.e;
            HashMap map = new HashMap();
            for (String str5 : bundle.keySet()) {
                str5.getClass();
                cb60.L(str5);
                Object obj = bundle.get(str5);
                if (!(obj instanceof String) && !(obj instanceof Number)) {
                    throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str5}, 2)));
                }
                map.put(str5, obj.toString());
            }
            if (!qp6.a.contains(evg.class)) {
                try {
                    if (evg.c && !map.isEmpty()) {
                        try {
                            List<String> listM0 = CollectionsKt.M0(map.keySet());
                            JSONObject jSONObject2 = new JSONObject();
                            for (String str6 : listM0) {
                                Object obj2 = map.get(str6);
                                if (obj2 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                String str7 = (String) obj2;
                                evg evgVar = evg.b;
                                if (evgVar.T(str6) || evgVar.T(str7)) {
                                    map.remove(str6);
                                    if (!evg.d) {
                                        str7 = "";
                                    }
                                    jSONObject2.put(str6, str7);
                                }
                            }
                            if (jSONObject2.length() != 0) {
                                String string = jSONObject2.toString();
                                string.getClass();
                                map.put("_onDeviceParams", string);
                            }
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th3) {
                    qp6.a(evg.class, th3);
                }
            }
            cct cctVar3 = cct.a;
            if (!qp6.a.contains(cct.class)) {
                try {
                    str4.getClass();
                    if (cct.b) {
                        HashMap map2 = new HashMap();
                        for (String str8 : new ArrayList(map.keySet())) {
                            String strB = cct.a.b(str4, str8);
                            if (strB != null) {
                                map2.put(str8, strB);
                                map.remove(str8);
                            }
                        }
                        if (!map2.isEmpty()) {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                for (Map.Entry entry : map2.entrySet()) {
                                    jSONObject3.put((String) entry.getKey(), (String) entry.getValue());
                                }
                                map.put("_restrictedParams", jSONObject3.toString());
                            } catch (JSONException unused2) {
                            }
                        }
                    }
                } catch (Throwable th4) {
                    qp6.a(cct.class, th4);
                }
            }
            gxa gxaVar = gxa.a;
            if (!qp6.a.contains(gxa.class)) {
                try {
                    str4.getClass();
                    if (gxa.b) {
                        ArrayList<String> arrayList = new ArrayList(map.keySet());
                        for (fxa fxaVar : new ArrayList(gxa.c)) {
                            if (Intrinsics.f(fxaVar.a, str4)) {
                                for (String str9 : arrayList) {
                                    if (fxaVar.b.contains(str9)) {
                                        map.remove(str9);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    qp6.a(gxa.class, th5);
                }
            }
            for (String str10 : map.keySet()) {
                jSONObject.put(str10, map.get(str10));
            }
        }
        if (d != null) {
            jSONObject.put("_valueToSum", d.doubleValue());
        }
        if (this.d) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.c) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            ug5 ug5Var = ahj.d;
            ohj ohjVar = ohj.APP_EVENTS;
            String string2 = jSONObject.toString();
            string2.getClass();
            ug5.q(ohjVar, "AppEvents", "Created app event '%s'", string2);
        }
        this.b = jSONObject;
        String string3 = jSONObject.toString();
        string3.getClass();
        this.f = cb60.F(string3);
    }

    private final Object writeReplace() throws ObjectStreamException {
        String string = this.b.toString();
        string.getClass();
        return new ym1(string, this.f, this.c, this.d);
    }

    public final boolean a() {
        return this.c;
    }

    public final String getName() {
        return this.e;
    }

    public final String toString() {
        JSONObject jSONObject = this.b;
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.c), jSONObject.toString()}, 3));
    }

    public zm1(String str, String str2, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        this.c = z;
        String strOptString = jSONObject.optString("_eventName");
        strOptString.getClass();
        this.e = strOptString;
        this.f = str2;
        this.d = z2;
    }
}
