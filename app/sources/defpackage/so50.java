package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class so50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ je50 g;
    public final /* synthetic */ no40 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so50(je50 je50Var, no40 no40Var, byte b) {
        super(je50Var);
        this.f = b;
        this.h = no40Var;
        this.g = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.g.i;
                cn1.x(h750Var);
                h750Var.getAppInstanceId((t750) this.h);
                break;
            default:
                h750 h750Var2 = this.g.i;
                cn1.x(h750Var2);
                h750Var2.registerOnMeasurementEventListener((he50) this.h);
                break;
        }
    }

    @Override // defpackage.ge50
    public void b() {
        switch (this.f) {
            case 0:
                ((t750) this.h).j0(null);
                break;
        }
    }
}
