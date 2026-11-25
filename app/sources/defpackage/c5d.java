package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c5d implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lhx c;

    public /* synthetic */ c5d(lhx lhxVar, byte b) {
        this.b = b;
        this.c = lhxVar;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        byte b = this.b;
        lhx lhxVar = this.c;
        switch (b) {
            case 0:
                y.a("loadDebug", "refresh from worker received");
                lhxVar.g(Boolean.TRUE);
                break;
            default:
                y.a("loadDebug", "refresh from worker received");
                lhxVar.g(Boolean.TRUE);
                break;
        }
    }
}
