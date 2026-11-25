package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t7z extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ a8z l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7z(byte b, a8z a8zVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = a8zVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        a8z a8zVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                t7z t7zVar = new t7z((byte) 0, a8zVar, continuation);
                t7zVar.j = addVar;
                t7zVar.k = obj2;
                return t7zVar.invokeSuspend(Unit.a);
            default:
                t7z t7zVar2 = new t7z((byte) 1, a8zVar, continuation);
                t7zVar2.j = addVar;
                t7zVar2.k = obj2;
                return t7zVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    a8z a8zVar = this.l;
                    qm qmVar = new qm(a8zVar.k, a8zVar, (List) obj2, (byte) 21);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, qmVar, this) == vo6Var) {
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
                add addVar2 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    long jLongValue = ((Number) obj3).longValue();
                    a8z a8zVar2 = this.l;
                    rj4 rj4Var = new rj4(a8zVar2.k, a8zVar2, jLongValue, (byte) 6);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, rj4Var, this) == vo6Var2) {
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
