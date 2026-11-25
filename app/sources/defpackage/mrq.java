package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mrq implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsq b;
    public final /* synthetic */ rrq c;

    public /* synthetic */ mrq(byte b, rrq rrqVar, bsq bsqVar) {
        this.a = b;
        this.b = bsqVar;
        this.c = rrqVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        rrq rrqVar = this.c;
        bsq bsqVar = this.b;
        switch (b) {
            case 0:
                bsqVar.s.remove(rrqVar.a);
                break;
            case 1:
                bsqVar.t.remove(rrqVar.b);
                break;
            case 2:
                bsqVar.r.remove(rrqVar.e);
                break;
            case 3:
                bsqVar.w.remove(rrqVar.c);
                break;
            default:
                bsqVar.x.remove(rrqVar.d);
                break;
        }
    }
}
