package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z1b implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z1b(boolean z, byte b) {
        this.b = b;
        this.c = z;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        boolean z = this.c;
        xhq xhqVar = (xhq) obj;
        switch (b) {
            case 0:
                xhqVar.i(z);
                break;
            default:
                xhqVar.p(z);
                break;
        }
    }
}
