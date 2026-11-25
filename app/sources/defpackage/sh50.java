package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sh50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ String g;
    public final /* synthetic */ je50 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh50(je50 je50Var, String str, byte b) {
        super(je50Var);
        this.f = b;
        this.g = str;
        this.h = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.h.i;
                cn1.x(h750Var);
                h750Var.setUserId(this.g, this.b);
                break;
            default:
                h750 h750Var2 = this.h.i;
                cn1.x(h750Var2);
                h750Var2.endAdUnitExposure(this.g, this.c);
                break;
        }
    }
}
