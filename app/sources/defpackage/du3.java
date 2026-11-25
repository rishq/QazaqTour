package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class du3 implements au3 {
    public final mrc a;
    public final bbx b;
    public final io6 c;
    public final ofy d;

    public du3(mrc mrcVar, bbx bbxVar, io6 io6Var, ofy ofyVar) {
        io6Var.getClass();
        ofyVar.getClass();
        this.a = mrcVar;
        this.b = bbxVar;
        this.c = io6Var;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(z1e z1eVar, yk6 yk6Var) {
        cu3 cu3Var;
        if (yk6Var instanceof cu3) {
            cu3Var = (cu3) yk6Var;
            int i = cu3Var.k;
            if ((i & Level.ALL_INT) != 0) {
                cu3Var.k = i - Level.ALL_INT;
            } else {
                cu3Var = new cu3(this, yk6Var);
            }
        } else {
            cu3Var = new cu3(this, yk6Var);
        }
        Object objK0 = cu3Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cu3Var.k;
        if (i2 == 0) {
            hzg.W(objK0);
            cu3Var.h = z1eVar;
            cu3Var.k = 1;
            bbx bbxVar = this.b;
            objK0 = ln1.K0(bbxVar.c, new abx(bbxVar, z1eVar, null), cu3Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z1eVar = cu3Var.h;
            hzg.W(objK0);
        }
        zax zaxVar = (zax) objK0;
        if (zaxVar != null) {
            boolean z = zaxVar instanceof yax;
            ofy ofyVar = this.d;
            if (z) {
                tfj.b(ofyVar.a(), "CacheParkMetadataFromServerUseCaseImpl", d6e.j(z1eVar.a, "Fetching and caching park ", " was successful"), null, 12);
                return yt3.a;
            }
            if (zaxVar instanceof xax) {
                tfj.h(ofyVar.a(), "CacheParkMetadataFromServerUseCaseImpl", d6e.j(z1eVar.a, "Fetching and caching park $", " was a failure at the database caching step"), ((xax) zaxVar).a, null, null, 24);
                return vt3.a;
            }
        }
        k530.a();
        return null;
    }
}
