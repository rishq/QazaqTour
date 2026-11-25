package bo.p000app;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import io.ktor.http.LinkHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c4 extends w5 {
    private static final String e = BrazeLogger.getBrazeLogTag((Class<?>) c4.class);
    private String d;

    public c4(JSONObject jSONObject) {
        super(jSONObject);
        this.d = jSONObject.getJSONObject("data").getString("product_id");
    }

    @Override // bo.p000app.w5, bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        if (!(s2Var instanceof b4) || StringUtils.isNullOrBlank(this.d)) {
            return false;
        }
        b4 b4Var = (b4) s2Var;
        if (!StringUtils.isNullOrBlank(b4Var.f()) && b4Var.f().equals(this.d)) {
            return super.a(s2Var);
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getKey() {
        JSONObject key = super.getKey();
        try {
            key.put(LinkHeader.Parameters.Type, "purchase_property");
            JSONObject jSONObject = key.getJSONObject("data");
            jSONObject.put("product_id", this.d);
            key.put("data", jSONObject);
            return key;
        } catch (JSONException e2) {
            BrazeLogger.e(e, "Caught exception creating Json.", e2);
            return key;
        }
    }
}
