package defpackage;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gzq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Function2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gzq(Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function2 function2 = this.k;
        switch (b) {
            case 0:
                gzq gzqVar = new gzq(function2, continuation, (byte) 0);
                gzqVar.j = obj;
                return gzqVar;
            case 1:
                gzq gzqVar2 = new gzq(function2, continuation, (byte) 1);
                gzqVar2.j = obj;
                return gzqVar2;
            default:
                gzq gzqVar3 = new gzq(function2, continuation, (byte) 2);
                gzqVar3.j = obj;
                return gzqVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gzq) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((gzq) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gzq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function2 function2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ghl ghlVar = (ghl) this.j;
                    this.i = true;
                    obj = function2.invoke(ghlVar, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ghl ghlVar2 = (ghl) obj;
                ghlVar2.getClass();
                ghlVar2.b.z();
                return ghlVar2;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ghl ghlVar3 = new ghl(new LinkedHashMap(((ghl) this.j).a()), false);
                    this.j = ghlVar3;
                    this.i = true;
                    return function2.invoke(ghlVar3, this) == vo6Var2 ? vo6Var2 : ghlVar3;
                }
                if (!z2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ghl ghlVar4 = (ghl) this.j;
                hzg.W(obj);
                return ghlVar4;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    this.i = true;
                    if (function2.invoke(to6Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
