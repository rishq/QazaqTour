package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mz6 implements mp00 {
    public final wcg a;
    public final int b;

    public mz6(bq00 bq00Var, wcg wcgVar, int i) {
        this.a = wcgVar;
        this.b = i;
        if (i > 0) {
            return;
        }
        k530.l("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.mp00
    public final void a() {
        wcg wcgVar = this.a;
        boolean z = wcgVar instanceof rox;
        new gz6(wcgVar.a(), wcgVar.b().x, this.b, (z && ((rox) wcgVar).g) ? false : true);
        if (z || (wcgVar instanceof eua)) {
            return;
        }
        k530.a();
    }
}
