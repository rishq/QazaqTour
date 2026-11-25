package defpackage;

import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r0z extends x0 {
    public final Set d;
    public final Set e;
    public final Set f;
    public final Set g;
    public final String h;
    public final Set i;

    public r0z(JSONObject jSONObject) throws JSONException {
        super(h5g.TOO_MANY_REQUESTS, (byte) 3);
        this.h = cn1.S(jSONObject);
        if (jSONObject.has("exceeded_daily_quota_users")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("exceeded_daily_quota_users");
            jSONObject2.getClass();
            this.d = cn1.r0(jSONObject2);
        }
        if (jSONObject.has("exceeded_daily_quota_devices")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("exceeded_daily_quota_devices");
            jSONObject3.getClass();
            this.e = cn1.r0(jSONObject3);
        }
        if (jSONObject.has("throttled_events")) {
            JSONArray jSONArray = jSONObject.getJSONArray("throttled_events");
            jSONArray.getClass();
            this.i = w52.Z(cn1.p0(jSONArray));
        }
        if (jSONObject.has("throttled_users")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("throttled_users");
            jSONObject4.getClass();
            this.g = cn1.r0(jSONObject4);
        }
        if (jSONObject.has("throttled_devices")) {
            JSONObject jSONObject5 = jSONObject.getJSONObject("throttled_devices");
            jSONObject5.getClass();
            this.f = cn1.r0(jSONObject5);
        }
    }

    public final String V1() {
        return this.h;
    }
}
