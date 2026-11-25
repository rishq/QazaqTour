package bo.p000app;

import com.braze.support.StringUtils;
import io.ktor.http.LinkHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e4 implements r2 {
    private String b;

    public e4(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.isNull("campaign_id")) {
            return;
        }
        this.b = jSONObjectOptJSONObject.optString("campaign_id", null);
    }

    @Override // bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        if (!(s2Var instanceof f4)) {
            return false;
        }
        if (StringUtils.isNullOrBlank(this.b)) {
            return true;
        }
        f4 f4Var = (f4) s2Var;
        return !StringUtils.isNullOrBlank(f4Var.f()) && f4Var.f().equals(this.b);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getB() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LinkHeader.Parameters.Type, "push_click");
            if (this.b != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("campaign_id", this.b);
                jSONObject.putOpt("data", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
