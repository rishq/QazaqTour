package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ryi extends uc50 {
    public final qbt h;

    public ryi(int i, String str, String str2, uc50 uc50Var, qbt qbtVar) {
        super(i, str, str2, uc50Var);
        this.h = qbtVar;
    }

    @Override // defpackage.uc50
    public final JSONObject r() throws JSONException {
        JSONObject jSONObjectR = super.r();
        qbt qbtVar = this.h;
        if (qbtVar == null) {
            jSONObjectR.put("Response Info", "null");
            return jSONObjectR;
        }
        jSONObjectR.put("Response Info", qbtVar.b());
        return jSONObjectR;
    }

    @Override // defpackage.uc50
    public final String toString() {
        try {
            return r().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
