package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class thm {
    public final ks a;
    public final uwl b;

    public thm(ks ksVar, bim bimVar) {
        ksVar.getClass();
        this.a = ksVar;
        this.b = new uwl(new wom(bimVar, null));
    }

    public final void a(f7w f7wVar) {
        ks ksVar = this.a;
        if (f7wVar != ksVar.g()) {
            ksVar.b(f7wVar);
        }
    }

    public final wom b() {
        kol kolVarA = this.b.a();
        kolVarA.getClass();
        return (wom) kolVarA;
    }

    public final iim c() {
        iim iimVar = b().a;
        if (iimVar instanceof bim) {
            return null;
        }
        return iimVar;
    }
}
