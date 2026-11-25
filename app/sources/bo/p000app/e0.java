package bo.p000app;

import com.braze.support.StringUtils;
import io.ktor.http.LinkHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements r2 {
    private String b;

    public e0(JSONObject jSONObject) {
        this.b = jSONObject.getJSONObject("data").getString("event_name");
    }

    @Override // bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        if (!(s2Var instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) s2Var;
        return !StringUtils.isNullOrBlank(f0Var.f()) && f0Var.f().equals(this.b);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getJsonKey() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LinkHeader.Parameters.Type, "custom_event");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event_name", this.b);
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
