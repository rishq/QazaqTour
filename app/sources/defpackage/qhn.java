package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qhn extends z4 {
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qhn(qgn qgnVar, Object obj, byte b) {
        super(qgnVar);
        this.c = b;
        this.d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        njn njnVar = this.b;
        boolean z = false;
        Object[] objArr = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                njnVar.b(new qe5(mznVar, (r96) obj, (byte) 1));
                break;
            case 1:
                njnVar.b(new xhn(mznVar, (nyq) obj, objArr == true ? 1 : 0));
                break;
            default:
                yd5 yd5Var = new yd5(mznVar);
                mznVar.c(yd5Var);
                jj9.setOnce(yd5Var, ((qvu) obj).c(new g050(this, yd5Var, z, (byte) 3)));
                break;
        }
    }
}
