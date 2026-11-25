package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kpn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ wpn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kpn(wpn wpnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wpnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        wpn wpnVar = this.j;
        switch (b) {
            case 0:
                return new kpn(wpnVar, continuation, (byte) 0);
            case 1:
                return new kpn(wpnVar, continuation, (byte) 1);
            case 2:
                return new kpn(wpnVar, continuation, (byte) 2);
            case 3:
                return new kpn(wpnVar, continuation, (byte) 3);
            default:
                return new kpn(wpnVar, continuation, (byte) 4);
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
        }
        return ((kpn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        wpn wpnVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                Continuation continuation = null;
                if (!z) {
                    hzg.W(obj);
                    Long l = (Long) wpnVar.r.getValue();
                    if (l != null) {
                        long jLongValue = l.longValue();
                        dsn dsnVar = wpnVar.e;
                        this.i = true;
                        jnn jnnVar = (jnn) dsnVar;
                        obj = ln1.K0(jnnVar.d, new q1(jnnVar, jLongValue, continuation, (byte) 8), this);
                        if (obj == vo6Var) {
                            return vo6Var;
                        }
                    }
                    e6x e6xVar = wpnVar.t;
                    Boolean bool = Boolean.FALSE;
                    e6xVar.getClass();
                    e6xVar.m(null, bool);
                    wpnVar.r.l(null);
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                e6x e6xVar2 = wpnVar.t;
                Boolean bool2 = Boolean.FALSE;
                e6xVar2.getClass();
                e6xVar2.m(null, bool2);
                wpnVar.r.l(null);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    zct zctVar = wpnVar.j;
                    this.i = true;
                    if (zctVar.invoke(ko0.Unknown, this) == vo6Var2) {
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
                    Object value = wpnVar.n.getValue();
                    zpn zpnVar = value instanceof zpn ? (zpn) value : null;
                    if (zpnVar == null) {
                        return Unit.a;
                    }
                    o7 o7Var = zpnVar.a;
                    if (o7Var != null) {
                        if (!(o7Var instanceof ggj) && !(o7Var instanceof igj)) {
                            if (o7Var instanceof hgj) {
                                m4w m4wVar = wpnVar.p;
                                this.i = true;
                                if (m4wVar.emit(fxn.a, this) == vo6Var3) {
                                    return vo6Var3;
                                }
                            }
                        }
                    }
                    k530.a();
                    return null;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    tuc tucVar = wpnVar.h;
                    this.i = true;
                    Object objS = ((jnn) ((dsn) tucVar.b)).s(this);
                    if (objS != vo6Var4) {
                        objS = Unit.a;
                    }
                    if (objS == vo6Var4) {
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
                e6x e6xVar3 = wpnVar.s;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    Boolean bool3 = Boolean.TRUE;
                    e6xVar3.getClass();
                    e6xVar3.m(null, bool3);
                    long j = wpn.x;
                    this.i = true;
                    if (cn1.J(j, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Boolean bool4 = Boolean.FALSE;
                e6xVar3.getClass();
                e6xVar3.m(null, bool4);
                return Unit.a;
        }
    }
}
