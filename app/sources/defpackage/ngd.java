package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ngd extends egd {
    public final /* synthetic */ byte c;
    public final Object d;

    public /* synthetic */ ngd(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                mgd mgdVar = new mgd((ipr[]) obj, xhxVar);
                xhxVar.e(mgdVar);
                mgdVar.a();
                break;
            case 1:
                ((qgn) obj).b(new xhd(xhxVar));
                break;
            default:
                ((ddw) ((lgw) obj)).j(new ogw(xhxVar));
                break;
        }
    }
}
