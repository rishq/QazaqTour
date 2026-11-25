package defpackage;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ihj implements vgj {
    public final xp30 a;
    public final afj b;
    public final ttg c;
    public final hat d;
    public final ad2 e;
    public final kvf f;
    public final pl40 g;
    public final qi6 h;
    public final auw i;

    public ihj(xp30 xp30Var, afj afjVar, pl40 pl40Var, euw euwVar, ttg ttgVar, hat hatVar, ad2 ad2Var, fv5 fv5Var, kvf kvfVar) {
        xp30Var.getClass();
        hatVar.getClass();
        this.a = xp30Var;
        this.b = afjVar;
        this.c = ttgVar;
        this.d = hatVar;
        this.e = ad2Var;
        this.f = kvfVar;
        this.g = pl40Var;
        this.h = pl40Var.root();
        this.i = euwVar.a();
    }

    @Override // defpackage.vgj
    public final void a(String str, Long l, Long l2, yvv yvvVar, String str2, le2 le2Var) {
        Unit unit = Unit.a;
        qi6 qi6VarI = ((ugg) this.g.d).i();
        auw auwVarA = Intrinsics.f(qi6VarI, this.h) ? this.i : qi6VarI.d().a();
        if (yvvVar == yvv.UNKNOWN || yvvVar.getSeverityNumber() >= ((yvv) this.f.b).getSeverityNumber()) {
            if (auwVarA.isValid()) {
                auwVarA.c().a();
            }
            this.a.E();
            yej yejVar = new yej(this.d, this.c, l.longValue(), str, str2, yvvVar, auwVarA, this.e);
            le2Var.invoke(yejVar);
            afj afjVar = this.b;
            if (afjVar != null) {
                afjVar.a(new u0s(yejVar, (byte) 1), qi6VarI);
            }
        }
    }
}
