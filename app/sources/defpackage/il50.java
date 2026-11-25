package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class il50 extends ge50 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ t750 g;
    public final /* synthetic */ je50 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il50(je50 je50Var, t750 t750Var, byte b) {
        super(je50Var, true);
        this.f = b;
        this.g = t750Var;
        this.h = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.h.i;
                cn1.x(h750Var);
                h750Var.getCachedAppInstanceId(this.g);
                break;
            case 1:
                h750 h750Var2 = this.h.i;
                cn1.x(h750Var2);
                h750Var2.getGmpAppId(this.g);
                break;
            case 2:
                h750 h750Var3 = this.h.i;
                cn1.x(h750Var3);
                h750Var3.getCurrentScreenName(this.g);
                break;
            case 3:
                h750 h750Var4 = this.h.i;
                cn1.x(h750Var4);
                h750Var4.generateEventId(this.g);
                break;
            default:
                h750 h750Var5 = this.h.i;
                cn1.x(h750Var5);
                h750Var5.getCurrentScreenClass(this.g);
                break;
        }
    }

    @Override // defpackage.ge50
    public final void b() {
        byte b = this.f;
        t750 t750Var = this.g;
        switch (b) {
            case 0:
                t750Var.j0(null);
                break;
            case 1:
                t750Var.j0(null);
                break;
            case 2:
                t750Var.j0(null);
                break;
            case 3:
                t750Var.j0(null);
                break;
            default:
                t750Var.j0(null);
                break;
        }
    }
}
