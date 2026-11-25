package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class olj implements wlj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylj b;
    public final /* synthetic */ String c;

    public /* synthetic */ olj(ylj yljVar, String str, byte b) {
        this.a = b;
        this.b = yljVar;
        this.c = str;
    }

    @Override // defpackage.wlj
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.t(this.c);
                break;
            case 1:
                this.b.s(this.c);
                break;
            default:
                this.b.v(this.c);
                break;
        }
    }
}
