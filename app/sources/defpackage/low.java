package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class low implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ how c;

    public /* synthetic */ low(how howVar, byte b) {
        this.b = b;
        this.c = howVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        how howVar = this.c;
        switch (b) {
            case 0:
                ((now) howVar).a();
                return Boolean.TRUE;
            default:
                d74 d74Var = ((now) howVar).d;
                if (d74Var.p() instanceof q6n) {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(wow.ActionPerformed);
                }
                return Unit.a;
        }
    }
}
