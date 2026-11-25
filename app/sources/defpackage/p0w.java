package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0w extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0w(boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                p0w p0wVar = new p0w(2, continuation, (byte) 0);
                p0wVar.j = obj;
                return p0wVar;
            case 1:
                p0w p0wVar2 = new p0w(2, continuation, (byte) 1);
                p0wVar2.j = obj;
                return p0wVar2;
            case 2:
                p0w p0wVar3 = new p0w(this.i, continuation);
                p0wVar3.j = obj;
                return p0wVar3;
            default:
                p0w p0wVar4 = new p0w(2, continuation, (byte) 3);
                p0wVar4.j = obj;
                return p0wVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((p0w) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((p0w) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((p0w) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((p0w) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                add addVar = (add) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(ixk.a, this) == vo6Var) {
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
                add addVar2 = (add) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    y9a y9aVar = y9a.b;
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(y9aVar, this) == vo6Var2) {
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
            case 2:
                ghl ghlVar = (ghl) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar.e(m8y.d, Boolean.valueOf(this.i));
                return Unit.a;
            default:
                add addVar3 = (add) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    Boolean bool = Boolean.FALSE;
                    this.j = null;
                    this.i = true;
                    if (addVar3.emit(bool, this) == vo6Var4) {
                        return vo6Var4;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0w(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
