package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vmk extends q4 {
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vmk(qmk qmkVar, Object obj, byte b) {
        super(qmkVar);
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        byte b = this.c;
        Object obj = this.d;
        qmk qmkVar = this.b;
        switch (b) {
            case 0:
                qmkVar.c(new umk(hnkVar, (bis) obj, (byte) 0));
                break;
            case 1:
                qmkVar.c(new umk(hnkVar, (lgk) obj, (byte) 3));
                break;
            default:
                qmkVar.c(new umk(hnkVar, this, (byte) 4));
                break;
        }
    }
}
