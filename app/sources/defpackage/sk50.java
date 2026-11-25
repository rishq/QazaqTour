package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final String b;
    public final int c;

    public /* synthetic */ sk50(String str, int i, byte b) {
        this.a = b;
        this.b = str;
        this.c = i;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 1:
                ((k050) obj).b.putString("request_id", this.b);
                break;
        }
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        byte b = this.a;
        String str = this.b;
        int i = this.c;
        switch (b) {
            case 0:
                Bundle bundle = ((k050) obj).a;
                if (!TextUtils.isEmpty(str) && i != -1) {
                    Bundle bundleA = iq50.a(bundle, "pii");
                    bundle.putBundle("pii", bundleA);
                    bundleA.putString("pvid", str);
                    bundleA.putInt("pvid_s", i);
                    break;
                }
                break;
            case 1:
                Bundle bundle2 = ((k050) obj).a;
                bundle2.putString("request_id", str);
                if (i == 2) {
                    bundle2.putInt("sod", 1);
                }
                break;
            case 2:
                Bundle bundle3 = ((k050) obj).a;
                if (((Boolean) qb40.d.c.a(xa40.aa)).booleanValue()) {
                    if (!TextUtils.isEmpty(str)) {
                        bundle3.putString("topics", str);
                    }
                    if (i != -1) {
                        bundle3.putInt("atps", i);
                    }
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                if (!TextUtils.isEmpty(str) && i != -1) {
                    try {
                        JSONObject jSONObjectH = al40.h("pii", jSONObject);
                        jSONObjectH.put("pvid", str);
                        jSONObjectH.put("pvid_s", i);
                    } catch (JSONException e) {
                        zvz.O("Failed putting gms core app set ID info.", e);
                    }
                    break;
                }
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }

    private final /* synthetic */ void e(Object obj) {
    }
}
