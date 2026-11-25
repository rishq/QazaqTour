package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o820 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ v820 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o820(byte b, v820 v820Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = v820Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        v820 v820Var = this.i;
        switch (b) {
            case 0:
                return new o820((byte) 0, v820Var, continuation);
            case 1:
                return new o820((byte) 1, v820Var, continuation);
            default:
                return new o820((byte) 2, v820Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((o820) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((o820) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((o820) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        v820 v820Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v820Var.c.I4(new g820(v820Var, (byte) 2));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v820Var.c.I4(new g820(v820Var, (byte) 3));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = v820Var.s;
                Boolean bool = Boolean.FALSE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                break;
        }
        return Unit.a;
    }
}
