package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xbi extends qrh {
    public final String e;

    public xbi(String str, String str2) {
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
        return "line";
    }

    public final xbi h(s9i s9iVar) {
        g(new skr("line-cap", s9iVar));
        return this;
    }

    public final xbi i(int i) {
        q05 q05Var = new q05(((double) ((i >> 24) & 255)) / 255.0d, i);
        y4c y4cVar = new y4c("rgba");
        q05Var.invoke(y4cVar);
        g(new skr("line-color", y4cVar.c()));
        return this;
    }

    public final xbi j(String str) {
        str.getClass();
        g(new skr("line-color", str));
        return this;
    }

    public final xbi k(vbi vbiVar) {
        g(new skr("line-join", vbiVar));
        return this;
    }

    public final xbi l(double d) {
        g(new skr("line-opacity", Double.valueOf(d)));
        return this;
    }

    public final xbi m(double d) {
        g(new skr("line-width", Double.valueOf(d)));
        return this;
    }
}
