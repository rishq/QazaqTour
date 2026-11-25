package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ux40 implements sl60 {
    public final /* synthetic */ byte a;
    public final lz40 b;

    public /* synthetic */ ux40(lz40 lz40Var, byte b) {
        this.a = b;
        this.b = lz40Var;
    }

    @Override // defpackage.wl60
    public final /* bridge */ /* synthetic */ Object g() {
        byte b = this.a;
        lz40 lz40Var = this.b;
        switch (b) {
            case 0:
                try {
                    return new JSONObject(lz40Var.a().z);
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return new d650(lz40Var.a());
        }
    }
}
