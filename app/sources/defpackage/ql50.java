package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ql50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ql50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        byte b = this.a;
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                Integer num = (Integer) this.b;
                k050 k050Var = (k050) obj;
                if (num != null) {
                    k050Var.a.putInt("dspct", Math.min(num.intValue(), 20));
                    return;
                }
                return;
            case 1:
                k050 k050Var2 = (k050) obj;
                if (((ep50) this.b) != null) {
                    if (((Boolean) qb40.d.c.a(xa40.Bb)).booleanValue()) {
                        return;
                    }
                    Bundle bundle = k050Var2.a;
                    ep50 ep50Var = (ep50) this.b;
                    synchronized (ep50Var.c) {
                        ep50Var.b();
                        z = ep50Var.e == 2;
                        break;
                    }
                    bundle.putBoolean("render_in_browser", z);
                    Bundle bundle2 = k050Var2.a;
                    ep50 ep50Var2 = (ep50) this.b;
                    synchronized (ep50Var2.c) {
                        ep50Var2.b();
                        z2 = ep50Var2.e == 3;
                        break;
                    }
                    bundle2.putBoolean("disable_ml", z2);
                    return;
                }
                return;
            case 2:
                try {
                    ((JSONObject) obj).put("cache_state", (JSONObject) this.b);
                    return;
                } catch (JSONException unused) {
                    zvz.N("Unable to get cache_state");
                    return;
                }
            case 3:
                try {
                    ((JSONObject) obj).put("gms_sdk_env", ((dn50) this.b).a);
                    return;
                } catch (JSONException unused2) {
                    zvz.N("Failed putting version constants.");
                    return;
                }
            case 4:
                try {
                    ((JSONObject) obj).put("eid", TextUtils.join(",", (List) this.b));
                    return;
                } catch (JSONException unused3) {
                    zvz.N("Failed putting experiment ids.");
                    return;
                }
            default:
                try {
                    ((JSONObject) obj).put("video_decoders", ua40.f.a.i((HashMap) this.b));
                    return;
                } catch (JSONException e) {
                    zvz.N("Could not encode video decoder properties: ".concat(String.valueOf(e.getMessage())));
                    return;
                }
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
