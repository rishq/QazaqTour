package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dwk extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dwk(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                dwk dwkVar = new dwk(3, continuation, (byte) 0);
                dwkVar.j = addVar;
                return dwkVar.invokeSuspend(Unit.a);
            case 1:
                dwk dwkVar2 = new dwk(3, continuation, (byte) 1);
                dwkVar2.j = addVar;
                return dwkVar2.invokeSuspend(Unit.a);
            case 2:
                dwk dwkVar3 = new dwk(3, continuation, (byte) 2);
                dwkVar3.j = addVar;
                return dwkVar3.invokeSuspend(Unit.a);
            case 3:
                dwk dwkVar4 = new dwk(3, continuation, (byte) 3);
                dwkVar4.j = addVar;
                return dwkVar4.invokeSuspend(Unit.a);
            default:
                dwk dwkVar5 = new dwk(3, continuation, (byte) 4);
                dwkVar5.j = addVar;
                return dwkVar5.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                add addVar = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(mwk.a, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Pair pair = yyn.a;
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(pair, this) == vo6Var2) {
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
                add addVar3 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    List listC = a.c(ece.Top);
                    this.j = null;
                    this.i = true;
                    if (addVar3.emit(listC, this) == vo6Var3) {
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
            case 3:
                add addVar4 = this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    y9a y9aVar = y9a.b;
                    this.j = null;
                    this.i = true;
                    if (addVar4.emit(y9aVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar5 = this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    this.j = null;
                    this.i = true;
                    if (addVar5.emit(aaaVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
