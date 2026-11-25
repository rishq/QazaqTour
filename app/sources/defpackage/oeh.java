package defpackage;

import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class oeh extends z66 {
    public oeh(jn4 jn4Var, int i) {
        super(new meh(new mn4(jn4Var, i)));
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        vmh vmhVarC;
        z9lVar.getClass();
        t210.c.getClass();
        t210 t210Var = t210.d;
        zkh zkhVarD = z9lVar.d();
        zkhVarD.getClass();
        x9l x9lVarJ = zkhVarD.j(j2x.Q.i());
        if (x9lVarJ == null) {
            zkh.a(21);
            throw null;
        }
        Object obj = this.a;
        neh nehVar = (neh) obj;
        if (nehVar instanceof leh) {
            vmhVarC = ((leh) obj).a;
        } else {
            if (!(nehVar instanceof meh)) {
                k530.a();
                return null;
            }
            mn4 mn4Var = ((meh) obj).a;
            jn4 jn4Var = mn4Var.a;
            int i = mn4Var.b;
            x9l x9lVarT = vbh.t(z9lVar, jn4Var);
            if (x9lVarT == null) {
                vmhVarC = oua.c(mua.UNRESOLVED_KCLASS_CONSTANT_VALUE, jn4Var.toString(), String.valueOf(i));
            } else {
                vcw vcwVarH = x9lVarT.H();
                vcwVarH.getClass();
                vmh vmhVarU = z7j.U(vcwVarH);
                for (int i2 = 0; i2 < i; i2++) {
                    vmhVarU = z9lVar.d().h(vmhVarU, sc20.INVARIANT);
                }
                vmhVarC = vmhVarU;
            }
        }
        return isg.Y(t210Var, x9lVarJ, a.c(new d410(vmhVarC)));
    }
}
