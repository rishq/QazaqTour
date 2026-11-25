package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ank extends q4 {
    public final /* synthetic */ byte c;
    public final x3e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ank(qmk qmkVar, x3e x3eVar, byte b) {
        super(qmkVar);
        this.c = b;
        this.d = x3eVar;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        byte b = this.c;
        x3e x3eVar = this.d;
        qmk qmkVar = this.b;
        switch (b) {
            case 0:
                qmkVar.c(new rmk(hnkVar, x3eVar));
                break;
            default:
                qmkVar.c(new umk(hnkVar, x3eVar, (byte) 2));
                break;
        }
    }
}
