package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zhd extends n2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zhd(egd egdVar, byte b) {
        super(egdVar);
        this.d = b;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        byte b = this.d;
        egd egdVar = this.c;
        switch (b) {
            case 0:
                egdVar.o(new yhd(xhxVar));
                break;
            default:
                egdVar.o(new pid(xhxVar));
                break;
        }
    }
}
