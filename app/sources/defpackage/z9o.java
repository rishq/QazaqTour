package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z9o extends oao {
    public static final z9o d = new z9o(0, 1, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        f6s f6sVar = (f6s) m13Var.d(0);
        Set set = (Set) i60Var.b;
        if (set == null) {
            return;
        }
        bsp bspVar = new bsp(set);
        nhl nhlVar = (nhl) i60Var.j;
        if (nhlVar == null) {
            long[] jArr = juu.a;
            nhlVar = new nhl();
            i60Var.j = nhlVar;
        }
        nhlVar.l(f6sVar, bspVar);
        ((cil) i60Var.g).c(new ade(bspVar, -1));
    }
}
