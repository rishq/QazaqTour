package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ga5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ la5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ga5(la5 la5Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = la5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        la5 la5Var = this.j;
        switch (b) {
            case 0:
                ga5 ga5Var = new ga5(la5Var, continuation, (byte) 0);
                ga5Var.i = obj;
                return ga5Var;
            default:
                ga5 ga5Var2 = new ga5(la5Var, continuation, (byte) 1);
                ga5Var2.i = obj;
                return ga5Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ga5) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ga5) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        f45 f45VarB6;
        boolean z;
        Object value2;
        f45 f45VarB7;
        byte b = this.h;
        la5 la5Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                String str = (String) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b6x b6xVar = la5Var.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    chg chgVar = la5Var.e;
                    f45VarB6 = la5Var.U4();
                    z = str != null;
                    chgVar.getClass();
                    f45VarB6.getClass();
                } while (!e6xVar.k(value, f45.c(f45VarB6, z, false, false, false, 14)));
                break;
            default:
                Pair pair = (Pair) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.c).booleanValue();
                b6x b6xVar2 = la5Var.c;
                b6xVar2.getClass();
                e6x e6xVar2 = b6xVar2.c;
                do {
                    value2 = e6xVar2.getValue();
                    chg chgVar2 = la5Var.e;
                    f45VarB7 = la5Var.U4();
                    chgVar2.getClass();
                    f45VarB7.getClass();
                } while (!e6xVar2.k(value2, f45.c(f45VarB7, false, false, !zBooleanValue2, zBooleanValue, 3)));
                break;
        }
        return Unit.a;
    }
}
