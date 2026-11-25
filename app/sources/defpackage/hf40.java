package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hf40 implements c660, au40 {
    public final /* synthetic */ gt40 b;

    public /* synthetic */ hf40(gt40 gt40Var) {
        this.b = gt40Var;
    }

    @Override // defpackage.au40
    /* JADX INFO: renamed from: b */
    public void mo667b() {
        this.b.k0();
    }

    @Override // defpackage.c660
    public /* bridge */ /* synthetic */ void c(Object obj) {
        String str = (String) obj;
        gt40 gt40Var = this.b;
        new xn40(gt40Var.getContext(), gt40Var.o().b, str, gt40Var.V() != null ? gt40Var.V().x0 : null).B1();
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        g470.A.g.h("DefaultGmsgHandlers.attributionReportingManager", th);
    }
}
