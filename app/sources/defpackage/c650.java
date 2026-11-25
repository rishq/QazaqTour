package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c650 extends d650 {
    public final JSONObject b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final JSONObject h;

    public c650(fp50 fp50Var, JSONObject jSONObject) {
        super(fp50Var);
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject jSONObjectM = al40.m(jSONObject, strArr);
        this.b = jSONObjectM == null ? null : jSONObjectM.optJSONObject(strArr[1]);
        String[] strArr2 = {"allow_pub_owned_ad_view"};
        JSONObject jSONObjectM2 = al40.m(jSONObject, strArr2);
        this.c = jSONObjectM2 == null ? false : jSONObjectM2.optBoolean(strArr2[0], false);
        String[] strArr3 = {"attribution", "allow_pub_rendering"};
        JSONObject jSONObjectM3 = al40.m(jSONObject, strArr3);
        this.d = jSONObjectM3 == null ? false : jSONObjectM3.optBoolean(strArr3[1], false);
        String[] strArr4 = {"enable_omid"};
        JSONObject jSONObjectM4 = al40.m(jSONObject, strArr4);
        this.e = jSONObjectM4 == null ? false : jSONObjectM4.optBoolean(strArr4[0], false);
        String[] strArr5 = {"watermark_overlay_png_base64"};
        JSONObject jSONObjectM5 = al40.m(jSONObject, strArr5);
        this.g = jSONObjectM5 != null ? jSONObjectM5.optString(strArr5[0], "") : "";
        this.f = jSONObject.optJSONObject("overlay") != null;
        this.h = jSONObject.optJSONObject("omid_settings");
    }

    @Override // defpackage.d650
    public final sk40 a() {
        JSONObject jSONObject = this.h;
        return jSONObject != null ? new sk40(jSONObject) : this.a.V;
    }

    @Override // defpackage.d650
    public final String b() {
        return this.g;
    }

    @Override // defpackage.d650
    public final boolean c() {
        return this.e;
    }

    @Override // defpackage.d650
    public final boolean d() {
        return this.c;
    }

    @Override // defpackage.d650
    public final boolean e() {
        return this.d;
    }

    @Override // defpackage.d650
    public final boolean f() {
        return this.f;
    }
}
