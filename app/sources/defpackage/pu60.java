package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pu60 extends g440 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ou60 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu60(ou60 ou60Var, sp60 sp60Var, byte b) {
        super(sp60Var);
        this.e = b;
        this.f = ou60Var;
    }

    @Override // defpackage.g440
    public final void c() {
        byte b = this.e;
        ou60 ou60Var = this.f;
        switch (b) {
            case 0:
                ou60Var.S1();
                if (ou60Var.i2()) {
                    ou60Var.j().p.b("Inactivity, disconnecting from the service");
                    ou60Var.h2();
                }
                break;
            default:
                ou60Var.j().k.b("Tasks have been queued for a long time");
                break;
        }
    }
}
