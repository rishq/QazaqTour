package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v07 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ w07 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v07(w07 w07Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = w07Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        w07 w07Var = this.j;
        switch (b) {
            case 0:
                v07 v07Var = new v07(w07Var, continuation, (byte) 0);
                v07Var.i = ((Boolean) obj).booleanValue();
                return v07Var;
            default:
                return new v07(w07Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((v07) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((v07) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w07 w07Var = this.j;
        switch (b) {
            case 0:
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                w07Var.l = Boolean.valueOf(z);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                Continuation continuation = null;
                if (!z2) {
                    hzg.W(obj);
                    oh4 oh4VarA = ((zif) ((yif) w07Var.h)).a(lfe.b);
                    v07 v07Var = new v07(w07Var, continuation, (byte) 0);
                    this.i = true;
                    if (uq50.r(oh4VarA, v07Var, this) == vo6Var2) {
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
