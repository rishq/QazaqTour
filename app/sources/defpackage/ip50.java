package defpackage;

import android.util.JsonReader;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip50 {
    public final String a;
    public final String b;
    public final JSONObject c;
    public final JSONObject d;

    public ip50(JsonReader jsonReader) {
        JSONObject jSONObjectI = al40.i(jsonReader);
        this.d = jSONObjectI;
        this.a = jSONObjectI.optString("ad_html", null);
        this.b = jSONObjectI.optString("ad_base_url", null);
        this.c = jSONObjectI.optJSONObject("ad_json");
    }
}
