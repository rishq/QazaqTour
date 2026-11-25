package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dnk extends qmk {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ dnk(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xe5) obj).j(new cnk(hnkVar, (byte) 0));
                break;
            default:
                ((qgn) obj).b(new kjn(hnkVar));
                break;
        }
    }
}
