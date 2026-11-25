package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jgs extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ mgs l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jgs(byte b, mgs mgsVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = mgsVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                jgs jgsVar = new jgs((byte) 0, this.l, continuation);
                jgsVar.j = addVar;
                jgsVar.k = obj2;
                return jgsVar.invokeSuspend(Unit.a);
            case 1:
                jgs jgsVar2 = new jgs((byte) 1, this.l, continuation);
                jgsVar2.j = addVar;
                jgsVar2.k = obj2;
                return jgsVar2.invokeSuspend(Unit.a);
            default:
                jgs jgsVar3 = new jgs((byte) 2, this.l, continuation);
                jgsVar3.j = addVar;
                jgsVar3.k = obj2;
                return jgsVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        mgs mgsVar = this.l;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    b40 b40Var = (b40) obj2;
                    sfk sfkVar = mgsVar.d;
                    b40Var.getClass();
                    nw3 nw3VarI = cn1.i(sfkVar.n0(b40Var));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, nw3VarI, this) == vo6Var) {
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
                    cgu cguVar = new cgu(new tqg(mgsVar, (b40) obj3, null, (byte) 22));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, cguVar, this) == vo6Var2) {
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
                    b40 b40Var2 = (b40) obj4;
                    sfk sfkVar2 = mgsVar.d;
                    b40Var2.getClass();
                    nw3 nw3VarI2 = cn1.i(new qin(sfk.r0(sfkVar2, b40Var2), new j5e(b40Var2), (byte) 2));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, nw3VarI2, this) == vo6Var3) {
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
