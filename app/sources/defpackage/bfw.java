package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bfw extends ddw {
    public final /* synthetic */ byte b;
    public final ddw c;
    public final x3e d;

    public /* synthetic */ bfw(ddw ddwVar, x3e x3eVar, byte b) {
        this.b = b;
        this.d = x3eVar;
        this.c = ddwVar;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        x3e x3eVar = this.d;
        ddw ddwVar = this.c;
        switch (b) {
            case 0:
                ddwVar.j(new yd5(hfwVar, x3eVar, (byte) 3));
                break;
            default:
                ddwVar.j(new fzq(hfwVar, x3eVar, (byte) 21));
                break;
        }
    }
}
