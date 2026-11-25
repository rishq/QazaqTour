package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrr {
    public final /* synthetic */ zrr a;

    public xrr(zrr zrrVar) {
        this.a = zrrVar;
    }

    public final void a(pqr pqrVar) {
        pqrVar.getClass();
        zrr zrrVar = this.a;
        g3i g3iVar = zrrVar.e;
        oqr oqrVarI = x9j.I(pqrVar);
        tfj.j(g3iVar.a.a(), qfj.ERROR, "PurchasesManagerImpl", "purchase_error_play_store", null, sjk.e(new Pair("error_code", Integer.valueOf(oqrVarI.b)), new Pair("error_name", oqrVarI.a)), luv.b(pfj.a), 8);
        vrr vrrVar = zrrVar.h;
        if (vrrVar != null) {
            vrrVar.r(pqrVar);
        }
        zrrVar.b();
    }
}
