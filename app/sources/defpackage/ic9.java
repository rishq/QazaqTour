package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ic9 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final List d;

    public ic9(Map map, Map map2, LinkedHashMap linkedHashMap, List list) {
        this.a = map;
        this.b = map2;
        this.c = linkedHashMap;
        this.d = list;
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map map = this.a;
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
            }
            Unit unit = Unit.a;
            jSONObject.put("tags", jSONObject2);
        }
        Map map2 = this.b;
        if (map2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject3.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
            }
            Unit unit2 = Unit.a;
            jSONObject.put("counters", jSONObject3);
        }
        Map map3 = this.c;
        if (map3 != null) {
            JSONObject jSONObject4 = new JSONObject();
            for (Map.Entry entry3 : map3.entrySet()) {
                String str = (String) entry3.getKey();
                ruf rufVar = (ruf) entry3.getValue();
                rufVar.getClass();
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("count", rufVar.a);
                jSONObject5.put("min", rufVar.b);
                jSONObject5.put("max", rufVar.c);
                jSONObject5.put("avg", rufVar.d);
                jSONObject4.put(str, jSONObject5);
            }
            Unit unit3 = Unit.a;
            jSONObject.put("histogram", jSONObject4);
        }
        List list = this.d;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((hc9) it.next()).a());
            }
            Unit unit4 = Unit.a;
            jSONObject.put("events", jSONArray);
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic9)) {
            return false;
        }
        ic9 ic9Var = (ic9) obj;
        return Intrinsics.f(this.a, ic9Var.a) && Intrinsics.f(this.b, ic9Var.b) && Intrinsics.f(this.c, ic9Var.c) && Intrinsics.f(this.d, ic9Var.d);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.c;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticsPayload(tags=");
        sb.append(this.a);
        sb.append(", counters=");
        sb.append(this.b);
        sb.append(", histograms=");
        sb.append(this.c);
        sb.append(", events=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.d, sb);
    }
}
