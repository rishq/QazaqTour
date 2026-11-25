package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k9l implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s9l c;

    public /* synthetic */ k9l(s9l s9lVar, byte b) {
        this.b = b;
        this.c = s9lVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        nnx nnxVarC;
        byte b = this.b;
        s9l s9lVar = this.c;
        switch (b) {
            case 0:
                ws10 ws10Var = s9lVar.m.a.k;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 1:
                ws10 ws10Var2 = s9lVar.m.a.k;
                ws10Var2.getClass();
                return ws10Var2.i().a;
            default:
                tfj.b(s9lVar.g, "ModularUpsellViewModel", "Web checkout purchase success", null, 12);
                y20 y20Var = s9lVar.t;
                if (y20Var != null) {
                    y20.Companion.getClass();
                    nnxVarC = b20.c(y20Var.a());
                    if (nnxVarC == null) {
                        nnxVarC = mnx.INSTANCE;
                    }
                } else {
                    nnxVarC = mnx.INSTANCE;
                }
                return new c9l(nnxVarC);
        }
    }
}
