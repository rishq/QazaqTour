package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class plj implements wlj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylj b;
    public final /* synthetic */ int c;

    public /* synthetic */ plj(ylj yljVar, int i, byte b) {
        this.a = b;
        this.b = yljVar;
        this.c = i;
    }

    @Override // defpackage.wlj
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ylj yljVar = this.b;
        switch (b) {
            case 0:
                yljVar.r(i);
                break;
            case 1:
                yljVar.u(i);
                break;
            default:
                yljVar.q(i);
                break;
        }
    }
}
