package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y320 implements b5o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ laz c;

    public /* synthetic */ y320(laz lazVar, byte b) {
        this.b = b;
        this.c = lazVar;
    }

    @Override // defpackage.b5o
    public final void p(Exception exc) {
        byte b = this.b;
        laz lazVar = this.c;
        switch (b) {
            case 0:
                exc.getClass();
                tfj.k(lazVar.d, "UserMotionMonitorImpl", "Failed to remove for user motion monitoring", exc, null, null, 24);
                break;
            default:
                exc.getClass();
                tfj.h(lazVar.d, "UserMotionMonitorImpl", "Failed to register for user motion monitoring", exc, null, null, 24);
                break;
        }
    }
}
