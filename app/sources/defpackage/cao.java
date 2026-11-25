package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cao extends oao {
    public static final cao d = new cao(0, 0, 3);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        if (ekwVar.n != 0) {
            wk5.a("Cannot reset when inserting");
        }
        ekwVar.N();
        ekwVar.t = 0;
        ekwVar.u = ekwVar.n() - ekwVar.h;
        ekwVar.i = 0;
        ekwVar.j = 0;
        ekwVar.o = 0;
    }
}
