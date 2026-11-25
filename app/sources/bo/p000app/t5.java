package bo.p000app;

import io.ktor.http.LinkHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t5 implements r2 {
    @Override // bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        return s2Var instanceof u5;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject getJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LinkHeader.Parameters.Type, "test");
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
