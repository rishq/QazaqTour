package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ayx extends qrh {
    public final String e;

    public ayx(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.e = str;
        this.a = str2;
    }

    @Override // defpackage.qrh
    public final String e() {
        return this.e;
    }

    @Override // defpackage.qrh
    public final String f() {
        return "symbol";
    }

    public final void h(b5c b5cVar) {
        fbu.t(b5cVar, this, "filter");
    }

    public final void i(boolean z) {
        g(new skr("icon-allow-overlap", Boolean.valueOf(z)));
    }

    public final void j(r7g r7gVar) {
        g(new skr("icon-anchor", r7gVar));
    }

    public final void k() {
        g(new skr("icon-ignore-placement", Boolean.TRUE));
    }

    public final void l(String str) {
        str.getClass();
        g(new skr("icon-image", str));
    }

    public final void m(int i) {
        q05 q05Var = new q05(((double) ((i >> 24) & 255)) / 255.0d, i);
        y4c y4cVar = new y4c("rgba");
        q05Var.invoke(y4cVar);
        g(new skr("text-color", y4cVar.c()));
    }

    public final void n(b5c b5cVar) {
        fbu.t(b5cVar, this, "text-field");
    }
}
