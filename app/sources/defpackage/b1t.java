package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1t extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ c1t j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1t(c1t c1tVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = c1tVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        c1t c1tVar = this.j;
        switch (b) {
            case 0:
                return new b1t(c1tVar, continuation, (byte) 0);
            default:
                return new b1t(c1tVar, continuation, (byte) 1);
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
        return ((b1t) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        d1t d1tVarU4;
        Object value2;
        d1t d1tVarU5;
        Object value3;
        d1t d1tVarU6;
        Object objF;
        Object value4;
        d1t d1tVarU7;
        Object value5;
        d1t d1tVar;
        byte b = this.h;
        c1t c1tVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                cv5 cv5Var = c1tVar.f;
                b6x b6xVar = c1tVar.d;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        d1tVarU4 = c1tVar.U4();
                        cv5Var.getClass();
                        d1tVarU4.getClass();
                    } while (!e6xVar.k(value, d1t.c(d1tVarU4, null, false, true, 3)));
                    o16 o16Var = c1tVar.g;
                    o16Var.getClass();
                    ycd ycdVarG = p45.G(a930.p(new ia((Object) o16Var, continuation, (byte) 9)), o16Var.e);
                    this.i = true;
                    obj = cn3.M(ycdVarG, this);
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
                boolean z2 = ((z36) obj).b instanceof g16;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value2 = e6xVar2.getValue();
                    d1tVarU5 = c1tVar.U4();
                    cv5Var.getClass();
                    d1tVarU5.getClass();
                } while (!e6xVar2.k(value2, d1t.c(d1tVarU5, null, z2, false, 1)));
                return Unit.a;
            default:
                a1t a1tVar = a1t.c;
                cv5 cv5Var2 = c1tVar.f;
                b6x b6xVar2 = c1tVar.d;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    b6xVar2.getClass();
                    e6x e6xVar3 = b6xVar2.c;
                    do {
                        value3 = e6xVar3.getValue();
                        d1tVarU6 = c1tVar.U4();
                        cv5Var2.getClass();
                        d1tVarU6.getClass();
                    } while (!e6xVar3.k(value3, d1t.c(d1tVarU6, null, false, true, 3)));
                    o16 o16Var2 = c1tVar.g;
                    long jP = c1tVar.h.k.p();
                    this.i = true;
                    objF = o16Var2.f(jP, this);
                    if (objF == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objF = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (objF instanceof fct) {
                    y.i("RemoveContactsViewModel", "Problem removing contacts", gct.b(objF));
                    b6xVar2.getClass();
                    e6x e6xVar4 = b6xVar2.c;
                    do {
                        value4 = e6xVar4.getValue();
                        d1tVarU7 = c1tVar.U4();
                        cv5Var2.getClass();
                    } while (!e6xVar4.k(value4, cv5.h(d1tVarU7, true)));
                } else {
                    y.a("RemoveContactsViewModel", "Contacts removed");
                    d0e d0eVar = c1tVar.c;
                    d0eVar.getClass();
                    cl20 cl20Var = d0eVar.d;
                    c1tVar.e.getClass();
                    cl20Var.b(a1tVar);
                    b6xVar2.getClass();
                    e6x e6xVar5 = b6xVar2.c;
                    do {
                        value5 = e6xVar5.getValue();
                        d1tVar = (d1t) b6xVar2.d.b.getValue();
                        cv5Var2.getClass();
                        d1tVar.getClass();
                    } while (!e6xVar5.k(value5, d1t.c(d1tVar, null, false, false, 1)));
                }
                return Unit.a;
        }
    }
}
