package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b4a implements paz {
    public final paz a;
    public final y8o b;
    public final l44 c;
    public final xp30 d;

    public b4a(paz pazVar, y8o y8oVar, l44 l44Var, xp30 xp30Var) {
        pazVar.getClass();
        y8oVar.getClass();
        xp30Var.getClass();
        this.a = pazVar;
        this.b = y8oVar;
        this.c = l44Var;
        this.d = xp30Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    @Override // defpackage.paz
    public final wtw a(String str, qi6 qi6Var, suw suwVar, Long l) {
        qi6 qi6VarT;
        s7a z7aVar;
        suwVar.getClass();
        d4a d4aVar = d4a.c;
        paz pazVar = this.a;
        if (qi6Var == null) {
            y8o y8oVar = this.b;
            y8oVar.getClass();
            qi6 qi6VarD = y8oVar.getContext().d();
            qi6VarD.getClass();
            s7a s7aVar = (s7a) qi6VarD.a(khg.q0(y8oVar));
            qi6VarT = s7aVar != null ? khg.t(s7aVar, y8oVar) : null;
        } else {
            qi6VarT = qi6Var;
        }
        cf7 cf7Var = new cf7(str, d4aVar, false, false, pazVar, null, qi6VarT, l != null ? Long.valueOf(l.longValue() / 1000000) : null, suwVar, this.b, 32);
        l44 l44Var = this.c;
        dgn dgnVar = (dgn) l44Var.k;
        if (dgnVar == null || StringsKt.T((String) cf7Var.i)) {
            z7aVar = s5n.a;
        } else {
            q31 q31Var = (q31) l44Var.d;
            qi6 qi6Var2 = (qi6) cf7Var.h;
            y8o y8oVar2 = (y8o) dgnVar.d;
            qi6Var2.getClass();
            y8oVar2.getClass();
            if (((Boolean) q31Var.invoke((s7a) qi6Var2.a(khg.q0(y8oVar2)), Boolean.FALSE, d4aVar)).booleanValue()) {
                z7aVar = new z7a(cf7Var, (k3l) ((ox50) l44Var.f).c);
            } else {
                z7aVar = s5n.a;
            }
        }
        z3a z3aVar = z7aVar.k(null) ? new z3a(z7aVar, this.d, this.b) : null;
        return z3aVar == null ? new x3a(this.b) : z3aVar;
    }
}
