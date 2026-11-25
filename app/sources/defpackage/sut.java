package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sut {
    public static final un8 a;

    static {
        g9h g9hVar = new g9h();
        bq2 bq2Var = bq2.a;
        g9hVar.a(sut.class, bq2Var);
        g9hVar.a(ru2.class, bq2Var);
        a = new un8((Object) g9hVar, (byte) 26);
    }

    public static ru2 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static ru2 b(String str, String str2, String str3, String str4, long j) {
        if (str3.length() > 256) {
            str3 = str3.substring(0, 256);
        }
        return new ru2(str, str2, str3, str4, j);
    }

    public final ms2 c() {
        ls2 ls2Var = new ls2();
        ru2 ru2Var = (ru2) this;
        String str = ru2Var.e;
        if (str == null) {
            k530.j("Null variantId");
            return null;
        }
        String str2 = ru2Var.b;
        if (str2 == null) {
            k530.j("Null rolloutId");
            return null;
        }
        ls2Var.a = new ns2(str2, str);
        ls2Var.b(ru2Var.c);
        ls2Var.c = ru2Var.d;
        ls2Var.c(ru2Var.f);
        return ls2Var.a();
    }
}
