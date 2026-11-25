package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nrr implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d74 c;

    public /* synthetic */ nrr(d74 d74Var, byte b) {
        this.b = b;
        this.c = d74Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        d74 d74Var = this.c;
        switch (b) {
            case 0:
                psr psrVar = (psr) obj;
                psrVar.getClass();
                if (d74Var.p() instanceof q6n) {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(psrVar);
                }
                return Unit.a;
            default:
                ect ectVar2 = gct.c;
                Unit unit = Unit.a;
                d74Var.resumeWith(unit);
                return unit;
        }
    }
}
