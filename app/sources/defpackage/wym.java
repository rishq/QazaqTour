package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wym extends z5x implements exm {
    @Override // defpackage.exm
    public final void b(k66 k66Var) {
        uwu uwuVar;
        k66Var.getClass();
        if (k66Var.equals(f66.b)) {
            uwuVar = uwu.NOT_REACHABLE;
        } else if (k66Var.equals(h66.b)) {
            uwuVar = uwu.UNVERIFIED;
        } else if (k66Var instanceof g66) {
            uwuVar = ((g66) k66Var).b ? uwu.UNKNOWN : uwu.UNKNOWN_CONNECTING;
        } else if (k66Var instanceof i66) {
            uwuVar = ((i66) k66Var).b ? uwu.WAN : uwu.WAN_CONNECTING;
        } else {
            if (!(k66Var instanceof j66)) {
                k530.a();
                return;
            }
            uwuVar = ((j66) k66Var).b ? uwu.WIFI : uwu.WIFI_CONNECTING;
        }
        z5x.j(this, uwuVar, this.d.d());
    }
}
