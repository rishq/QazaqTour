package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kwj extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwj(Continuation continuation, Object obj, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                kwj kwjVar = new kwj(continuation, (gxj) obj4, (byte) 0);
                kwjVar.j = addVar;
                kwjVar.k = obj2;
                return kwjVar.invokeSuspend(Unit.a);
            case 1:
                kwj kwjVar2 = new kwj(continuation, (Function0) obj4, (byte) 1);
                kwjVar2.j = addVar;
                kwjVar2.k = obj2;
                return kwjVar2.invokeSuspend(Unit.a);
            default:
                kwj kwjVar3 = new kwj(continuation, (tr10) obj4, (byte) 2);
                kwjVar3.j = addVar;
                kwjVar3.k = obj2;
                return kwjVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                gxj gxjVar = (gxj) obj2;
                add addVar = this.j;
                Object obj3 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Pair pair = (Pair) obj3;
                    i43 i43Var = (i43) pair.b;
                    String str = (String) pair.c;
                    y.a("MapDisplayFragmentViewModel", "base layer style: " + i43Var + ", styleIdOverride: " + str);
                    ycd ycdVarG = p45.G(cn1.i(gxjVar.g.c(i43Var, str)), gxjVar.m);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, ycdVarG, this) == vo6Var) {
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
            case 1:
                add addVar2 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) ((Function0) obj2).invoke();
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, ycdVar, this) == vo6Var2) {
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
            default:
                add addVar3 = this.j;
                Object obj5 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVarI = ((Boolean) obj5).booleanValue() ? cn1.i(((tr10) obj2).a.h()) : w9a.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, ycdVarI, this) == vo6Var3) {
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
