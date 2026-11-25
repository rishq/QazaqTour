package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ig8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ pg8 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ig8(pg8 pg8Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = pg8Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        pg8 pg8Var = this.k;
        switch (b) {
            case 0:
                ig8 ig8Var = new ig8(pg8Var, continuation, (byte) 0);
                ig8Var.j = obj;
                return ig8Var;
            default:
                ig8 ig8Var2 = new ig8(pg8Var, continuation, (byte) 1);
                ig8Var2.j = obj;
                return ig8Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ig8) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        pg8 pg8Var = this.k;
        switch (b) {
            case 0:
                add addVar = (add) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Object value = pg8Var.b.b.getValue();
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(value, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar2 = (add) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Boolean boolValueOf = Boolean.valueOf(((lxm) pg8Var.b.b.getValue()).c());
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(boolValueOf, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
