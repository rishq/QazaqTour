package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fao extends oao {
    public static final fao d = new fao(0, 1, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        f6s f6sVar = (f6s) m13Var.d(0);
        nhl nhlVar = (nhl) i60Var.j;
        bsp bspVar = nhlVar != null ? (bsp) nhlVar.g(f6sVar) : null;
        if (bspVar != null) {
            ArrayList arrayList = (ArrayList) i60Var.k;
            if (arrayList == null) {
                arrayList = new ArrayList();
                i60Var.k = arrayList;
            }
            arrayList.add((cil) i60Var.g);
            i60Var.g = bspVar.c;
        }
    }
}
