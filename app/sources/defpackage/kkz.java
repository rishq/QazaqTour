package defpackage;

import java.time.ZonedDateTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kkz extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ qkz l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kkz(byte b, qkz qkzVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = qkzVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        qkz qkzVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                kkz kkzVar = new kkz((byte) 0, qkzVar, continuation);
                kkzVar.j = addVar;
                kkzVar.k = obj2;
                return kkzVar.invokeSuspend(Unit.a);
            case 1:
                kkz kkzVar2 = new kkz((byte) 1, qkzVar, continuation);
                kkzVar2.j = addVar;
                kkzVar2.k = obj2;
                return kkzVar2.invokeSuspend(Unit.a);
            default:
                kkz kkzVar3 = new kkz((byte) 2, qkzVar, continuation);
                kkzVar3.j = addVar;
                kkzVar3.k = obj2;
                return kkzVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        qkz qkzVar = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    oh4 oh4VarC = ued.c(qkzVar.n, new pkz(((Number) obj2).intValue(), qkzVar, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, oh4VarC, this) == vo6Var) {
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
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    int iIntValue = ((Number) obj3).intValue();
                    e6x e6xVar = qkzVar.m;
                    gkz gkzVar = iIntValue == 0 ? new gkz(e6xVar, qkzVar, iIntValue, (byte) 0) : new gkz(new w8b(e6xVar, (byte) 3), qkzVar, iIntValue, (byte) 1);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, gkzVar, this) == vo6Var2) {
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
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    oh4 oh4VarC2 = ued.c(qkzVar.n, new jz(continuation, qkzVar, (ZonedDateTime) obj4, (byte) 19));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, oh4VarC2, this) == vo6Var3) {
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
