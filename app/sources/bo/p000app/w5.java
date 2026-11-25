package bo.p000app;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w5 implements r2 {
    private static final String c = BrazeLogger.getBrazeLogTag((Class<?>) w5.class);
    c b;

    public w5(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("property_filters");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                arrayList2.add(new y3(jSONArray2.getJSONObject(i2)));
            }
            arrayList.add(new u3(arrayList2));
        }
        this.b = new c(arrayList);
    }

    @Override // bo.p000app.r2, bo.p000app.b2
    public boolean a(s2 s2Var) {
        return this.b.a(s2Var);
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("property_filters", this.b.getKey());
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.e(c, "Caught exception creating Json.", e);
            return jSONObject;
        }
    }
}
