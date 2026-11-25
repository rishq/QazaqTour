package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fms implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ums c;

    public /* synthetic */ fms(ums umsVar, byte b) {
        this.b = b;
        this.c = umsVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ums umsVar = this.c;
        switch (b) {
            case 0:
                String str = umsVar.B6().c;
                pms pmsVar = umsVar.e;
                fms fmsVar = new fms(umsVar, (byte) 3);
                pmsVar.getClass();
                umsVar.h.b(new mms(pmsVar.a, str, fmsVar));
                break;
            case 1:
                cl20 cl20Var = umsVar.h;
                umsVar.e.getClass();
                cl20Var.b(nms.c);
                break;
            case 2:
                cl20 cl20Var2 = umsVar.h;
                umsVar.e.getClass();
                cl20Var2.b(nms.d);
                break;
            default:
                e6x e6xVar = umsVar.g;
                rms rmsVar = umsVar.d;
                qms qmsVarB6 = umsVar.B6();
                mm6 mm6Var = mm6.COPIED;
                rmsVar.getClass();
                qmsVarB6.getClass();
                mm6Var.getClass();
                qms qmsVarC = qms.c(qmsVarB6, mm6Var, null, 2);
                e6xVar.getClass();
                e6xVar.m(null, qmsVarC);
                break;
        }
        return Unit.a;
    }
}
