package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nh50 implements pg50 {
    public final o950 a;

    public nh50(o950 o950Var) {
        this.a = o950Var;
    }

    @Override // defpackage.pg50
    public final qg50 a(String str, JSONObject jSONObject) {
        return new qg50(this.a.b(str, jSONObject), new jh50(), str);
    }
}
