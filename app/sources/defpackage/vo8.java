package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vo8 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ ap8 j;
    public final /* synthetic */ ycd k;
    public final /* synthetic */ b9j l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo8(ap8 ap8Var, ycd ycdVar, b9j b9jVar, Continuation continuation) {
        super(2, continuation);
        this.j = ap8Var;
        this.k = ycdVar;
        this.l = b9jVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b9j b9jVar = this.l;
        ycd ycdVar = this.k;
        ap8 ap8Var = this.j;
        switch (b) {
            case 0:
                return new vo8(ycdVar, b9jVar, ap8Var, continuation);
            default:
                return new vo8(ap8Var, ycdVar, b9jVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((vo8) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b9j b9jVar = this.l;
        ycd ycdVar = this.k;
        ap8 ap8Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    to8 to8Var = new to8(b9jVar, ap8Var);
                    this.i = true;
                    Object objCollect = ycdVar.collect(new cp7(to8Var, (byte) 18), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    oh4 oh4VarC = ued.c(ap8Var.d, new jz(continuation, ap8Var, ycdVar, (byte) 3));
                    to8 to8Var2 = new to8(b9jVar, (byte) 1);
                    this.i = true;
                    if (oh4VarC.collect(to8Var2, this) == vo6Var2) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo8(ycd ycdVar, b9j b9jVar, ap8 ap8Var, Continuation continuation) {
        super(2, continuation);
        this.k = ycdVar;
        this.l = b9jVar;
        this.j = ap8Var;
    }
}
