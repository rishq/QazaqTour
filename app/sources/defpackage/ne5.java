package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ne5 extends xd5 {
    public final /* synthetic */ byte b;
    public final xd5 c;
    public final qvu d;

    public /* synthetic */ ne5(xd5 xd5Var, qvu qvuVar, byte b) {
        this.b = b;
        this.c = xd5Var;
        this.d = qvuVar;
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        byte b = this.b;
        qvu qvuVar = this.d;
        xd5 xd5Var = this.c;
        switch (b) {
            case 0:
                xd5Var.i(new me5(oe5Var, qvuVar));
                break;
            default:
                me5 me5Var = new me5(oe5Var, xd5Var);
                oe5Var.c(me5Var);
                jj9.replace((e74) me5Var.d, qvuVar.c(me5Var));
                break;
        }
    }
}
