package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tew extends ddw {
    public final /* synthetic */ byte b;
    public final ddw c;
    public final r96 d;

    public /* synthetic */ tew(ddw ddwVar, r96 r96Var, byte b) {
        this.b = b;
        this.c = ddwVar;
        this.d = r96Var;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        r96 r96Var = this.d;
        byte b2 = 20;
        ddw ddwVar = this.c;
        switch (b) {
            case 0:
                ddwVar.j(new qe5(hfwVar, r96Var, (byte) 4));
                break;
            case 1:
                ddwVar.j(new k930((ddw) this, hfwVar, b2));
                break;
            case 2:
                ddwVar.j(new dyg(hfwVar, r96Var, (byte) 2));
                break;
            default:
                ddwVar.j(new z930(this, hfwVar, false, b2));
                break;
        }
    }
}
