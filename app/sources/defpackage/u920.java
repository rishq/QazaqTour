package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u920 implements uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ba20 c;

    public /* synthetic */ u920(ba20 ba20Var, byte b) {
        this.b = b;
        this.c = ba20Var;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        byte b = this.b;
        ba20 ba20Var = this.c;
        switch (b) {
            case 0:
                hm2 hm2Var = ba20Var.u;
                ws10 ws10Var = hm2Var.k;
                ws10 ws10Var2 = hm2Var.k;
                if (ws10Var.t() && ws10Var2.p() > 0) {
                    ba20Var.c0(ws10Var2.p()).b(new vnh(new qbz(new t920(ihnVar, ba20Var), (byte) 15), cn1.g, cn1.e));
                } else {
                    y.c("UserWorker", "Unable to update user subscription", true);
                    ihnVar.a();
                }
                break;
            default:
                if (!ba20Var.u.k.t()) {
                    y.e("UserWorker", "Attempting to set facebook token when not logged in to QazaqTour");
                    ihnVar.a();
                } else {
                    ba20Var.t.removeFacebookAuthorizationToken().E(tvu.b).w(tvu.c).b(new vnh(new qbz(new t920(ba20Var, ihnVar, (byte) 0), (byte) 16), new qbz(new pni(ihnVar, (byte) 14), (byte) 19), cn1.e));
                }
                break;
        }
    }
}
