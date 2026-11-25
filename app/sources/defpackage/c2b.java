package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c2b implements vpi, t3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ c2b(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        return Integer.valueOf(this.c);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        byte b = this.b;
        int i = this.c;
        xhq xhqVar = (xhq) obj;
        switch (b) {
            case 0:
                xhqVar.H(i);
                break;
            default:
                xhqVar.f(i);
                break;
        }
    }
}
