package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tvj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ gxj k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvj(gxj gxjVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = gxjVar;
        this.j = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        gxj gxjVar = this.k;
        switch (b) {
            case 0:
                tvj tvjVar = new tvj(gxjVar, continuation, (byte) 0);
                tvjVar.j = ((Boolean) obj).booleanValue();
                return tvjVar;
            case 1:
                tvj tvjVar2 = new tvj(gxjVar, continuation, (byte) 1);
                tvjVar2.j = ((Boolean) obj).booleanValue();
                return tvjVar2;
            default:
                return new tvj(gxjVar, this.j, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((tvj) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((tvj) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tvj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object value;
        Object value2;
        byte b = this.h;
        gxj gxjVar = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                boolean z = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.j = z;
                    this.i = true;
                    dgh[] dghVarArr = gxj.M1;
                    Object objEmit = gxjVar.L.emit(z ? mxj.a : wxj.a, this);
                    if (objEmit != vo6Var) {
                        objEmit = Unit.a;
                    }
                    if (objEmit == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                boolean z3 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    if (z3) {
                        dgh[] dghVarArr2 = gxj.M1;
                        i43.Companion.getClass();
                        i43 i43VarA = g43.a("qazaqtour_offline_base");
                        if (i43VarA != null) {
                            e6x e6xVar = gxjVar.I;
                            do {
                                value = e6xVar.getValue();
                            } while (!e6xVar.k(value, hxj.a((hxj) value, false, i43VarA, null, null, null, null, false, false, null, 2045)));
                            ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, continuation, (byte) 9), 3);
                        }
                    } else {
                        this.j = z3;
                        this.i = true;
                        dgh[] dghVarArr3 = gxj.M1;
                        if (gxjVar.D6(this) == vo6Var2) {
                            return vo6Var2;
                        }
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
                boolean z5 = this.j;
                m4w m4wVar = gxjVar.L;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    e6x e6xVar2 = gxjVar.I;
                    do {
                        value2 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value2, hxj.a((hxj) value2, false, null, z5 ? n4k.STARTED : n4k.NOT_STARTED, null, null, null, false, false, null, 2043)));
                    if (z5) {
                        m4wVar.c();
                        qxj qxjVar = new qxj(gxjVar.C, null);
                        this.i = true;
                        if (m4wVar.emit(qxjVar, this) == vo6Var3) {
                            return vo6Var3;
                        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tvj(gxj gxjVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = gxjVar;
    }
}
