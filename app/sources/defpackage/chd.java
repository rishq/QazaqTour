package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class chd extends n2 {
    public final r96 d;
    public final r96 e;
    public final wb f;

    public chd(egd egdVar, r96 r96Var, r96 r96Var2, wb wbVar) {
        super(egdVar);
        this.d = r96Var;
        this.e = r96Var2;
        this.f = wbVar;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        boolean z = xhxVar instanceof xo5;
        wb wbVar = this.f;
        r96 r96Var = this.e;
        egd egdVar = this.c;
        r96 r96Var2 = this.d;
        if (z) {
            egdVar.o(new ahd((xo5) xhxVar, r96Var2, r96Var, wbVar));
        } else {
            egdVar.o(new bhd(xhxVar, r96Var2, r96Var, wbVar));
        }
    }
}
