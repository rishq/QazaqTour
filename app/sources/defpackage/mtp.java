package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mtp extends x0 {
    public final String d;

    public mtp(JSONObject jSONObject) {
        super(h5g.PAYLOAD_TOO_LARGE, (byte) 3);
        this.d = cn1.S(jSONObject);
    }

    public final String V1() {
        return this.d;
    }
}
