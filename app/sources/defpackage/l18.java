package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dor b;

    public /* synthetic */ l18(dor dorVar, byte b) {
        this.a = b;
        this.b = dorVar;
    }

    public final pae a(doj dojVar, zae zaeVar, String str) {
        byte b = this.a;
        dor dorVar = this.b;
        switch (b) {
            case 0:
                m18 m18Var = (m18) ((e08) dorVar).d;
                kae kaeVar = (kae) m18Var.F.get();
                l9e l9eVar = (l9e) m18Var.G.get();
                z9v z9vVar = (z9v) m18Var.J.get();
                ofy ofyVar = (ofy) m18Var.g.c3.get();
                l9eVar.getClass();
                z9vVar.getClass();
                ofyVar.getClass();
                return new pae(dojVar, zaeVar, str, kaeVar, new xme(l9eVar, z9vVar, ofyVar));
            default:
                xz7 xz7Var = (xz7) ((kx7) dorVar).e;
                return new pae(dojVar, zaeVar, str, (kae) xz7Var.s.get(), xz7Var.d());
        }
    }
}
