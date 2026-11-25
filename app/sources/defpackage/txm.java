package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class txm extends n76 {
    static {
        tgj.f("NetworkNotRoamingCtrlr");
    }

    @Override // defpackage.n76
    public final int a() {
        return 7;
    }

    @Override // defpackage.n76
    public final boolean b(t930 t930Var) {
        return t930Var.j.a == l0n.NOT_ROAMING;
    }

    @Override // defpackage.n76
    public final boolean c(Object obj) {
        uym uymVar = (uym) obj;
        uymVar.getClass();
        return (uymVar.a && uymVar.d) ? false : true;
    }
}
