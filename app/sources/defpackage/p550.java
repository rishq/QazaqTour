package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p550 implements sl60 {
    public final /* synthetic */ byte a;
    public final g620 b;

    public /* synthetic */ p550(g620 g620Var, byte b) {
        this.a = b;
        this.b = g620Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        g620 g620Var = this.b;
        switch (b) {
            case 0:
                JSONObject jSONObject = (JSONObject) g620Var.c;
                av50.b(jSONObject);
                return jSONObject;
            default:
                t850 t850Var = (t850) g620Var.d;
                av50.b(t850Var);
                return t850Var;
        }
    }
}
