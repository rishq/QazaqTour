package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jg50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ je50 i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg50(je50 je50Var, Activity activity, String str, String str2) {
        super(je50Var, true);
        this.f = (byte) 2;
        this.j = activity;
        this.g = str;
        this.h = str2;
        this.i = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.i.i;
                cn1.x(h750Var);
                h750Var.getConditionalUserProperties(this.g, this.h, (t750) this.j);
                break;
            case 1:
                h750 h750Var2 = this.i.i;
                cn1.x(h750Var2);
                h750Var2.clearConditionalUserProperty(this.g, this.h, (Bundle) this.j);
                break;
            default:
                h750 h750Var3 = this.i.i;
                cn1.x(h750Var3);
                h750Var3.setCurrentScreen(new ngn((Activity) this.j), this.g, this.h, this.b);
                break;
        }
    }

    @Override // defpackage.ge50
    public void b() {
        switch (this.f) {
            case 0:
                ((t750) this.j).j0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jg50(je50 je50Var, String str, String str2, Object obj, byte b) {
        super(je50Var, true);
        this.f = b;
        this.g = str;
        this.h = str2;
        this.j = obj;
        this.i = je50Var;
    }
}
