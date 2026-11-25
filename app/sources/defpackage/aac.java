package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aac implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ iac c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ aac(iac iacVar, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = iacVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        iac iacVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cac.c(iacVar, function1, rk5Var, p45.i0(1));
                break;
            default:
                wac.c(iacVar, function1, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
