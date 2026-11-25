package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wf50 extends ge50 {
    public final /* synthetic */ byte f = 0;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ je50 j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf50(je50 je50Var, String str, String str2, Object obj, boolean z) {
        super(je50Var, true);
        this.g = str;
        this.h = str2;
        this.k = obj;
        this.i = z;
        this.j = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        switch (this.f) {
            case 0:
                h750 h750Var = this.j.i;
                cn1.x(h750Var);
                h750Var.setUserProperty(this.g, this.h, new ngn(this.k), this.i, this.b);
                break;
            default:
                h750 h750Var2 = this.j.i;
                cn1.x(h750Var2);
                h750Var2.getUserProperties(this.g, this.h, this.i, (t750) this.k);
                break;
        }
    }

    @Override // defpackage.ge50
    public void b() {
        switch (this.f) {
            case 1:
                ((t750) this.k).j0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf50(je50 je50Var, String str, String str2, boolean z, t750 t750Var) {
        super(je50Var, true);
        this.g = str;
        this.h = str2;
        this.i = z;
        this.k = t750Var;
        this.j = je50Var;
    }
}
