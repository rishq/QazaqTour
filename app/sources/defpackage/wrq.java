package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wrq implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsq b;
    public final /* synthetic */ yrq c;

    public /* synthetic */ wrq(byte b, yrq yrqVar, bsq bsqVar) {
        this.a = b;
        this.b = bsqVar;
        this.c = yrqVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        yrq yrqVar = this.c;
        bsq bsqVar = this.b;
        switch (b) {
            case 0:
                bsqVar.s.remove(yrqVar.a);
                break;
            case 1:
                bsqVar.t.remove(yrqVar.b);
                break;
            default:
                bsqVar.r.remove(yrqVar.c);
                break;
        }
    }
}
