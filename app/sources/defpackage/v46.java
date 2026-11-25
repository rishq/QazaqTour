package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v46 extends efu {
    public final h46 b;

    public v46(h46 h46Var) {
        this.b = h46Var;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        return p46.a;
    }

    @Override // defpackage.efu
    public final ddw e(r1p r1pVar) {
        Pair pair;
        r1pVar.getClass();
        t46 t46Var = (t46) r1pVar.a();
        h46 h46Var = this.b;
        if (t46Var == null) {
            pair = new Pair(h46Var.z(false), Boolean.TRUE);
        } else if (t46Var instanceof p46) {
            pair = new Pair(h46Var.z(true), Boolean.TRUE);
        } else {
            if (!(t46Var instanceof s46)) {
                k530.a();
                return null;
            }
            pair = new Pair(h46Var.x(((s46) t46Var).getUrl()), Boolean.FALSE);
        }
        ddw ddwVar = (ddw) pair.b;
        p36 p36Var = new p36(new vj2(((Boolean) pair.c).booleanValue(), this), (byte) 6);
        ddwVar.getClass();
        return new xe5(new bfw(ddwVar, p36Var, (byte) 1), new gz3((byte) 19), null, (byte) 1);
    }
}
