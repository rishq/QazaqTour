package defpackage;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ gk50(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        byte b = this.a;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                k050 k050Var = (k050) obj;
                if (str != null) {
                    k050Var.a.putString("arek", str);
                }
                break;
            case 1:
                ((k050) obj).a.putString("ms", str);
                break;
            case 2:
                iq50.c("key_schema", str, ((k050) obj).a);
                break;
            case 3:
                iq50.c("omid_v", str, ((k050) obj).a);
                break;
            case 4:
                try {
                    ((JSONObject) obj).put("ms", str);
                } catch (JSONException e) {
                    zvz.O("Failed putting Ad ID.", e);
                    return;
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                try {
                    if (!TextUtils.isEmpty(str)) {
                        al40.h("pii", jSONObject).put("adsid", str);
                    }
                } catch (JSONException e2) {
                    zvz.X("Failed putting trustless token.", e2);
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

    private final /* synthetic */ void f(Object obj) {
    }

    private final /* synthetic */ void g(Object obj) {
    }

    private final /* synthetic */ void h(Object obj) {
    }
}
