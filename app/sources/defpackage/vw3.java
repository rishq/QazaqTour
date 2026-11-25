package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vw3 extends q5 {
    public final /* synthetic */ ww3 i;

    public vw3(ww3 ww3Var) {
        this.i = ww3Var;
    }

    @Override // defpackage.q5
    public final String g() {
        tw3 tw3Var = (tw3) this.i.b.get();
        return tw3Var == null ? "Completer object has been garbage collected, future will fail soon" : cy3.n(new StringBuilder("tag=["), "]", tw3Var.a);
    }
}
