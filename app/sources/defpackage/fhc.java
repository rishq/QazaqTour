package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fhc implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ijc c;

    public /* synthetic */ fhc(ijc ijcVar, byte b) {
        this.b = b;
        this.c = ijcVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ijc ijcVar = this.c;
        switch (b) {
            case 0:
                g98 g98Var = new g98(new fhc(ijcVar, (byte) 2), new b97((byte) 21));
                ((stg) ijcVar.b).c.add(g98Var);
                e98 e98Var = g98Var.a;
                if (e98Var != null) {
                    e98Var.f();
                }
                return g98Var;
            case 1:
                return new kwg((qtg) ijcVar.c, new t040(new alg((byte) 5)), "internal_error_data_source");
            default:
                qtg qtgVar = (qtg) ijcVar.c;
                return new bl3(qtgVar, new t040(new jg2(0, ((zs5) qtgVar.a).k, al3.class, "getCustomBreadcrumbLimit", "getCustomBreadcrumbLimit()I", 0, (byte) 5)), "breadcrumb_data_source");
        }
    }
}
