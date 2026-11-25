package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s4b extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ v4b j;
    public final /* synthetic */ x3b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4b(v4b v4bVar, x3b x3bVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = v4bVar;
        this.k = x3bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        x3b x3bVar = this.k;
        v4b v4bVar = this.j;
        switch (b) {
            case 0:
                return new s4b(v4bVar, x3bVar, continuation, (byte) 0);
            case 1:
                return new s4b(v4bVar, x3bVar, continuation, (byte) 1);
            default:
                return new s4b(v4bVar, x3bVar, continuation, (byte) 2);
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
        }
        return ((s4b) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objX;
        Object value;
        Object objA;
        Object value2;
        Object objA2;
        byte b = this.h;
        x3b x3bVar = this.k;
        v4b v4bVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    z340 z340Var = v4bVar.h;
                    this.i = true;
                    objX = z340Var.x(x3bVar, this);
                    if (objX == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objX = ((gct) obj).b;
                }
                return new gct(objX);
            case 1:
                e6x e6xVar = v4bVar.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    io6 io6Var = v4bVar.g;
                    s4b s4bVar = new s4b(v4bVar, x3bVar, continuation, (byte) 0);
                    this.i = true;
                    obj = ln1.K0(io6Var, s4bVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Object obj2 = ((gct) obj).b;
                if (gct.b(obj2) == null) {
                    d4b d4bVar = (d4b) obj2;
                    do {
                        value2 = e6xVar.getValue();
                        objA2 = (n4b) value2;
                        if (objA2 instanceof l4b) {
                            objA2 = l4b.a((l4b) objA2, null, new i4b(d4bVar.d, d4bVar.b, d4bVar.c, d4bVar.f, d4bVar.e), null, null, 25);
                        }
                    } while (!e6xVar.k(value2, objA2));
                } else {
                    do {
                        value = e6xVar.getValue();
                        objA = (n4b) value;
                        if (objA instanceof l4b) {
                            objA = l4b.a((l4b) objA, null, null, null, null, 27);
                        }
                    } while (!e6xVar.k(value, objA));
                }
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    boolean z4 = v4bVar.m;
                    thc thcVar = v4bVar.d;
                    ycd ycdVarC = z4 ? thcVar.c((isp) x3bVar) : thcVar.a(x3bVar);
                    z8 z8Var = new z8(v4bVar, x3bVar, (byte) 29);
                    this.i = true;
                    if (ycdVarC.collect(z8Var, this) == vo6Var3) {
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
