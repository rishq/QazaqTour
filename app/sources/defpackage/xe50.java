package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xe50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ je50 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xe50(je50 je50Var, Object obj, byte b) {
        super(je50Var, true);
        this.f = b;
        this.g = obj;
        this.h = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.h.i;
                cn1.x(h750Var);
                h750Var.setConditionalUserProperty((Bundle) this.g, this.b);
                break;
            case 1:
                h750 h750Var2 = this.h.i;
                cn1.x(h750Var2);
                h750Var2.setConsent((Bundle) this.g, this.b);
                break;
            default:
                h750 h750Var3 = this.h.i;
                cn1.x(h750Var3);
                h750Var3.beginAdUnitExposure((String) this.g, this.c);
                break;
        }
    }
}
