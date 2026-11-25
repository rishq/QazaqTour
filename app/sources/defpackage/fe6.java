package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fe6 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ re6 c;

    public /* synthetic */ fe6(re6 re6Var, byte b) {
        this.b = b;
        this.c = re6Var;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        re6 re6Var = this.c;
        switch (b) {
            case 0:
                long j = ((j220) obj).a;
                ky10 ky10Var = re6Var.r;
                Object objK0 = ln1.K0(ky10Var.a, new c4t(ky10Var, j, (Continuation) null), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                return objK0 == vo6Var ? objK0 : Unit.a;
            default:
                g220 g220Var = (g220) obj;
                if ((re6Var.h instanceof kzi) && (g220Var instanceof e220)) {
                    hpr hprVar = re6Var.W;
                    re6Var.j.getClass();
                    hprVar.g(new v4o((byte) 1));
                }
                return Unit.a;
        }
    }
}
