package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eq {
    public final zzv a;
    public final uc50 b;

    public eq(zzv zzvVar) {
        this.a = zzvVar;
        zze zzeVar = zzvVar.d;
        this.b = zzeVar == null ? null : zzeVar.Z();
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        zzv zzvVar = this.a;
        jSONObject.put("Adapter", zzvVar.b);
        jSONObject.put("Latency", zzvVar.c);
        String str = zzvVar.f;
        if (str == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", str);
        }
        String str2 = zzvVar.g;
        if (str2 == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", str2);
        }
        String str3 = zzvVar.h;
        if (str3 == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", str3);
        }
        String str4 = zzvVar.i;
        if (str4 == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", str4);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str5 : zzvVar.e.keySet()) {
            jSONObject2.put(str5, zzvVar.e.get(str5));
        }
        jSONObject.put("Credentials", jSONObject2);
        uc50 uc50Var = this.b;
        if (uc50Var == null) {
            jSONObject.put("Ad Error", "null");
            return jSONObject;
        }
        jSONObject.put("Ad Error", uc50Var.r());
        return jSONObject;
    }

    public final String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
