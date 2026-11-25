package defpackage;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Bundle b;

    public /* synthetic */ kk50(Bundle bundle, byte b) {
        this.a = b;
        this.b = bundle;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        byte b = this.a;
        Bundle bundle = this.b;
        switch (b) {
            case 2:
                k050 k050Var = (k050) obj;
                if (bundle != null) {
                    k050Var.b.putAll(bundle);
                }
                break;
            case 3:
                k050 k050Var2 = (k050) obj;
                if (!bundle.isEmpty()) {
                    k050Var2.b.putBundle("shared_pref", bundle);
                }
                break;
        }
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        byte b = this.a;
        Bundle bundle = this.b;
        switch (b) {
            case 0:
                k050 k050Var = (k050) obj;
                if (!bundle.isEmpty()) {
                    k050Var.a.putBundle("installed_adapter_data", bundle);
                }
                break;
            case 1:
                Bundle bundle2 = ((k050) obj).a;
                Bundle bundleA = iq50.a(bundle2, "device");
                bundleA.putBundle("android_mem_info", bundle);
                bundle2.putBundle("device", bundleA);
                break;
            case 2:
                k050 k050Var2 = (k050) obj;
                if (bundle != null) {
                    k050Var2.a.putAll(bundle);
                }
                break;
            case 3:
                k050 k050Var3 = (k050) obj;
                if (!bundle.isEmpty()) {
                    k050Var3.a.putBundle("shared_pref", bundle);
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                if (bundle != null) {
                    try {
                        al40.h("play_store", al40.h("device", jSONObject)).put("parental_controls", ua40.f.a.h(bundle));
                    } catch (JSONException unused) {
                        zvz.N("Failed putting parental controls bundle.");
                    }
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
