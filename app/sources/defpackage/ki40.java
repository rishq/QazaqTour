package defpackage;

import com.google.android.gms.internal.ads.zzbmu;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ki40 implements xf40 {
    public final sp40 a;

    public ki40(sp40 sp40Var) {
        this.a = sp40Var;
    }

    @Override // defpackage.xf40
    public final void a(JSONObject jSONObject) {
        sp40 sp40Var = this.a;
        try {
            sp40Var.a(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            sp40Var.b(e);
        }
    }

    @Override // defpackage.xf40
    public final void l(String str) {
        sp40 sp40Var = this.a;
        try {
            if (str == null) {
                sp40Var.b(new zzbmu());
            } else {
                sp40Var.b(new zzbmu(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
