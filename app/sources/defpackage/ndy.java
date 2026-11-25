package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ndy extends act implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ to6 j;
    public final /* synthetic */ a4r k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ Function1 m;
    public final /* synthetic */ y3e n;
    public final /* synthetic */ Function1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndy(to6 to6Var, a4r a4rVar, Function1 function1, Function1 function2, y3e y3eVar, Function1 function3, Continuation continuation) {
        super(2, continuation);
        this.j = to6Var;
        this.k = a4rVar;
        this.l = function1;
        this.m = function2;
        this.n = y3eVar;
        this.o = function3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ndy ndyVar = new ndy(this.j, this.k, this.l, this.m, this.n, this.o, continuation);
        ndyVar.i = obj;
        return ndyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ndy) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            swx swxVar = (swx) this.i;
            this.h = true;
            if (sdy.h(swxVar, this.j, this.k, this.l, this.m, this.n, this.o, this) == vo6Var) {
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
    }
}
