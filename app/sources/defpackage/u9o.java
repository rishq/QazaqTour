package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u9o extends oao {
    public static final u9o d = new u9o(0, 3, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        zxm zxmVar;
        bkw bkwVar = (bkw) m13Var.d(1);
        rce rceVar = (rce) m13Var.d(0);
        o5d o5dVar = (o5d) m13Var.d(2);
        ekw ekwVarX = bkwVar.x();
        if (paoVar != null) {
            try {
                zxmVar = new zxm(paoVar, ekwVar, (byte) 3);
            } catch (Throwable th) {
                ekwVarX.e(false);
                throw th;
            }
        } else {
            zxmVar = null;
        }
        if (!o5dVar.c.v0()) {
            wk5.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        o5dVar.b.u0(dr1Var, ekwVarX, i60Var, zxmVar);
        Unit unit = Unit.a;
        ekwVarX.e(true);
        ekwVar.d();
        rceVar.getClass();
        ekwVar.E(bkwVar, bkwVar.d(rceVar));
        ekwVar.j();
    }
}
