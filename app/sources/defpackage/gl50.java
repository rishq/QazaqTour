package defpackage;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gl50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ gl50(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.c;
                k050 k050Var = (k050) obj;
                if (jSONObject != null) {
                    k050Var.b.putString("fwd_common_cld", jSONObject.toString());
                }
                break;
        }
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Bundle bundle = ((k050) obj).a;
                JSONObject jSONObject = (JSONObject) obj3;
                if (jSONObject != null) {
                    bundle.putString("fwd_cld", jSONObject.toString());
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject2 != null) {
                    bundle.putString("fwd_common_cld", jSONObject2.toString());
                }
                break;
            case 1:
                Bundle bundle2 = ((k050) obj).a;
                bundle2.putString("rtb", (String) obj3);
                Bundle bundle3 = (Bundle) obj2;
                if (!bundle3.isEmpty()) {
                    bundle2.putBundle("adapter_initialization_status", bundle3);
                }
                break;
            default:
                try {
                    JSONObject jSONObjectH = al40.h("pii", (JSONObject) obj);
                    jSONObjectH.put("doritos", (String) obj3);
                    jSONObjectH.put("doritos_v2", (String) obj2);
                } catch (JSONException unused) {
                    zvz.N("Failed putting doritos string.");
                }
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }
}
