package defpackage;

import com.google.android.gms.internal.ads.zzbmu;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hi40 implements xf40 {
    public final uh40 a;
    public final sp40 b;
    public final /* synthetic */ ii40 c;

    public hi40(ii40 ii40Var, uh40 uh40Var, sp40 sp40Var) {
        this.c = ii40Var;
        this.a = uh40Var;
        this.b = sp40Var;
    }

    @Override // defpackage.xf40
    public final void a(JSONObject jSONObject) {
        uh40 uh40Var = this.a;
        sp40 sp40Var = this.b;
        try {
            try {
                sp40Var.a(((zh40) this.c.c).e(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e) {
                sp40Var.b(e);
            }
        } finally {
            uh40Var.E();
        }
    }

    @Override // defpackage.xf40
    public final void l(String str) {
        uh40 uh40Var = this.a;
        sp40 sp40Var = this.b;
        try {
            if (str == null) {
                sp40Var.b(new zzbmu());
            } else {
                sp40Var.b(new zzbmu(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            uh40Var.E();
        }
    }
}
