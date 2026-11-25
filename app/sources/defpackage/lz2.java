package defpackage;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lz2 extends x0 {
    public final String d;
    public final Set e;
    public final Set f;
    public final Set g;
    public final Set h;

    public lz2(JSONObject jSONObject) throws JSONException {
        super(h5g.BAD_REQUEST, (byte) 3);
        this.d = cn1.S(jSONObject);
        jaa jaaVar = jaa.b;
        this.e = jaaVar;
        this.f = jaaVar;
        this.g = jaaVar;
        this.h = jaaVar;
        if (jSONObject.has("events_with_invalid_fields")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("events_with_invalid_fields");
            jSONObject2.getClass();
            this.e = cn1.D(jSONObject2);
        }
        if (jSONObject.has("events_with_missing_fields")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("events_with_missing_fields");
            jSONObject3.getClass();
            this.f = cn1.D(jSONObject3);
        }
        if (jSONObject.has("silenced_devices")) {
            Object jSONArray = jSONObject.getJSONArray("silenced_devices");
            jSONArray.getClass();
            Set setQ0 = CollectionsKt.Q0((Iterable) jSONArray);
            setQ0.getClass();
            this.h = setQ0;
        }
        if (jSONObject.has("silenced_events")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("silenced_events");
            jSONArray2.getClass();
            this.g = w52.Z(cn1.p0(jSONArray2));
        }
    }

    public final String V1() {
        return this.d;
    }

    public final LinkedHashSet W1() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.e);
        linkedHashSet.addAll(this.f);
        linkedHashSet.addAll(this.g);
        return linkedHashSet;
    }

    public final boolean X1(d33 d33Var) {
        d33Var.getClass();
        String str = d33Var.b;
        if (str != null) {
            return this.h.contains(str);
        }
        return false;
    }

    public final boolean Y1() {
        String lowerCase = this.d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return StringsKt.L(lowerCase, "invalid api key", false);
    }
}
