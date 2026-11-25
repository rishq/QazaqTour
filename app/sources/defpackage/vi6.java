package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vi6 extends x0 implements f3s {
    public final /* synthetic */ byte d = 1;
    public final ckl e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi6(cw3 cw3Var, vmh vmhVar, ckl cklVar) {
        super(vmhVar);
        cw3Var.getClass();
        vmhVar.getClass();
        this.f = cw3Var;
        this.e = cklVar;
    }

    public final ckl V1() {
        switch (this.d) {
            case 0:
                break;
        }
        return this.e;
    }

    @Override // defpackage.x0
    public final String toString() {
        byte b = this.d;
        Object obj = this.f;
        switch (b) {
            case 0:
                return getType() + ": Ctx { " + ((x9l) obj) + " }";
            default:
                return "Cxt { " + ((cw3) obj) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi6(x9l x9lVar, vmh vmhVar, ckl cklVar) {
        super(vmhVar);
        vmhVar.getClass();
        this.f = x9lVar;
        this.e = cklVar;
    }
}
