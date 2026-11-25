package bo.p000app;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import io.ktor.http.LinkHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends w5 {
    private static final String e = BrazeLogger.getBrazeLogTag((Class<?>) g0.class);
    private String d;

    public g0(JSONObject jSONObject) {
        super(jSONObject);
        this.d = jSONObject.getJSONObject("data").getString("event_name");
    }

    @Override // bo.p000app.w5, bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        if (!(s2Var instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) s2Var;
        if (StringUtils.isNullOrBlank(f0Var.f()) || !f0Var.f().equals(this.d)) {
            return false;
        }
        return super.a(s2Var);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e */
    public JSONObject getKey() {
        JSONObject key = super.getKey();
        try {
            key.put(LinkHeader.Parameters.Type, "custom_event_property");
            JSONObject jSONObject = key.getJSONObject("data");
            jSONObject.put("event_name", this.d);
            key.put("data", jSONObject);
            return key;
        } catch (JSONException e2) {
            BrazeLogger.e(e, "Caught exception creating CustomEventWithPropertiesTriggerCondition Json.", e2);
            return key;
        }
    }
}
