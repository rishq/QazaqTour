package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rno extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ipo j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rno(byte b, ipo ipoVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = ipoVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ipo ipoVar = this.j;
        switch (b) {
            case 0:
                return new rno((byte) 0, ipoVar, continuation);
            case 1:
                return new rno((byte) 1, ipoVar, continuation);
            case 2:
                return new rno((byte) 2, ipoVar, continuation);
            case 3:
                return new rno((byte) 3, ipoVar, continuation);
            case 4:
                return new rno((byte) 4, ipoVar, continuation);
            default:
                return new rno((byte) 5, ipoVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((rno) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        zjo zjoVarH6;
        byte b = this.h;
        ipo ipoVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    m4w m4wVar = ipoVar.E;
                    this.i = true;
                    if (m4wVar.emit(lho.a, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    fa00 fa00Var = (fa00) ipoVar.S.b.getValue();
                    this.i = true;
                    if (ipoVar.C6(fa00Var, this) == vo6Var2) {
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    List list = (List) ipoVar.N.b.getValue();
                    fa00 fa00Var2 = (fa00) ipoVar.S.b.getValue();
                    this.i = true;
                    if (ipoVar.F6(list, fa00Var2, this) == vo6Var3) {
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    List list2 = (List) ipoVar.N.b.getValue();
                    fa00 fa00Var3 = (fa00) ipoVar.S.b.getValue();
                    this.i = true;
                    if (ipoVar.F6(list2, fa00Var3, this) == vo6Var4) {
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5 && !z5) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                do {
                    List list3 = ipo.E1;
                    ipoVar.getClass();
                    e6x e6xVar = ipoVar.K;
                    do {
                        value = e6xVar.getValue();
                        zjoVarH6 = ipoVar.H6();
                        zjoVarH6.getClass();
                    } while (!e6xVar.k(value, jpo.a((jpo) value, zjo.a(zjoVarH6, null, null, null, (ipoVar.H6().d + 1) % zjoVarH6.c.b.size(), false, 119), false, false, 6)));
                    ipoVar.D6();
                    this.i = true;
                } while (cn1.I(333L, this) != vo6Var5);
                return vo6Var5;
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    fa00 fa00Var4 = (fa00) ipoVar.S.b.getValue();
                    this.i = true;
                    if (ipoVar.C6(fa00Var4, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
