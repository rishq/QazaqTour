package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ugd extends egd {
    public final vhd c;
    public final x3e d;
    public final tta e;

    public ugd(vhd vhdVar, efw efwVar, tta ttaVar) {
        this.c = vhdVar;
        this.d = efwVar;
        this.e = ttaVar;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        xhx qgdVar;
        vhd vhdVar = this.c;
        x3e x3eVar = this.d;
        if (al6.W0(vhdVar, xhxVar, x3eVar)) {
            return;
        }
        int i = ogd.a[this.e.ordinal()];
        if (i != 1) {
            qgdVar = i != 2 ? new rgd(xhxVar, x3eVar) : new qgd(xhxVar, x3eVar, true);
        } else {
            qgdVar = new qgd(xhxVar, x3eVar, false);
        }
        vhdVar.b(qgdVar);
    }
}
