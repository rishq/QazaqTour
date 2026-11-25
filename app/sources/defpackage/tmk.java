package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tmk extends qmk {
    public final ink b;

    public tmk(ink inkVar) {
        this.b = inkVar;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        smk smkVar = new smk(hnkVar);
        hnkVar.c(smkVar);
        try {
            this.b.e(smkVar);
        } catch (Throwable th) {
            hvo.K(th);
            if (smkVar.c(th)) {
                return;
            }
            eo1.E(th);
        }
    }
}
