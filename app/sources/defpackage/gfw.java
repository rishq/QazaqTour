package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gfw extends ddw {
    public final /* synthetic */ byte b;
    public final ddw c;
    public final qvu d;

    public /* synthetic */ gfw(ddw ddwVar, qvu qvuVar, byte b) {
        this.b = b;
        this.c = ddwVar;
        this.d = qvuVar;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        qvu qvuVar = this.d;
        ddw ddwVar = this.c;
        switch (b) {
            case 0:
                ddwVar.j(new ffw(hfwVar, qvuVar));
                break;
            default:
                me5 me5Var = new me5(hfwVar, ddwVar);
                hfwVar.c(me5Var);
                jj9.replace((e74) me5Var.d, qvuVar.c(me5Var));
                break;
        }
    }
}
