package defpackage;

import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uz0 implements vfy {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ofy c;

    public /* synthetic */ uz0(ofy ofyVar, byte b) {
        this.b = b;
        this.c = ofyVar;
    }

    @Override // defpackage.vfy
    public final void g(eaz eazVar, ruw ruwVar, ivw ivwVar) {
        byte b = this.b;
        ofy ofyVar = this.c;
        switch (b) {
            case 0:
                vz0 vz0Var = (vz0) ofyVar;
                eazVar.getClass();
                ruwVar.getClass();
                if (ivwVar instanceof tz0) {
                    tz0 tz0Var = (tz0) ivwVar;
                    tfj.c(vz0Var.b, "AnalyticsPerformanceLogger", u.j("(", eazVar.getId(), ") ", tz0Var.a), null, 12);
                    if (!(tz0Var instanceof tz0)) {
                        k530.a();
                    } else {
                        vz0Var.c.b(((tz0) ivwVar).b);
                    }
                }
                break;
            default:
                eazVar.getClass();
                ruwVar.getClass();
                if (ivwVar instanceof jvw) {
                    tfj tfjVar = ((vfj) ofyVar).b;
                    jvw jvwVar = (jvw) ivwVar;
                    qfj qfjVar = jvwVar.a;
                    String str = jvwVar.b;
                    str.getClass();
                    tfjVar.m(qfjVar, c.t(str, "NoFile-", false) ? "NoFile-".concat("TEL-".concat(StringsKt.Y("NoFile-", str))) : "TEL-".concat(str), u.j("(", ruwVar.a(), ") ", jvwVar.c), jvwVar.d, jvwVar.e, jvwVar.f);
                }
                break;
        }
    }
}
