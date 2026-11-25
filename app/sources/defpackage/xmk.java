package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xmk extends qmk {
    public final /* synthetic */ byte b;
    public final ddw c;
    public final Object d;

    public /* synthetic */ xmk(ddw ddwVar, Object obj, byte b) {
        this.b = b;
        this.c = ddwVar;
        this.d = obj;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        byte b = this.b;
        Object obj = this.d;
        ddw ddwVar = this.c;
        switch (b) {
            case 0:
                ((bfw) ddwVar).j(new umk(hnkVar, (lgk) obj, (byte) 1));
                break;
            default:
                ddwVar.j(new ae5(hnkVar, (x3e) obj, (byte) 5));
                break;
        }
    }
}
