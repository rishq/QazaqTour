package defpackage;

import com.alltrails.model.rpc.response.SyncStatusResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u220 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ p320 k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u220(p320 p320Var, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = p320Var;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                u220 u220Var = new u220(this.k, this.l, continuation, (byte) 0);
                u220Var.j = obj;
                return u220Var;
            case 1:
                u220 u220Var2 = new u220(this.k, this.l, continuation, (byte) 1);
                u220Var2.j = obj;
                return u220Var2;
            case 2:
                u220 u220Var3 = new u220(this.k, this.l, continuation, (byte) 2);
                u220Var3.j = obj;
                return u220Var3;
            default:
                u220 u220Var4 = new u220(this.k, this.l, continuation, (byte) 3);
                u220Var4.j = obj;
                return u220Var4;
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
        }
        return ((u220) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        Object fctVar4;
        byte b = this.h;
        byte b2 = 2;
        long j = this.l;
        p320 p320Var = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        long j2 = this.l;
                        ect ectVar = gct.c;
                        khg.x0(p320Var.d.a, false, true, new ny10(j2, b2));
                        o120 o120Var = p320Var.b;
                        this.j = null;
                        this.i = true;
                        Object objK0 = ln1.K0(o120Var.c, new lv8(o120Var, j2, null, (byte) 14), this);
                        if (objK0 != obj2) {
                            objK0 = Unit.a;
                        }
                        if (objK0 == obj2) {
                            return obj2;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
            case 1:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        ect ectVar4 = gct.c;
                        qhn qhnVarF0 = p320Var.a.f0(j);
                        this.j = null;
                        this.i = true;
                        obj = p45.o(qhnVarF0, k6l.FIRST_OR_DEFAULT, this);
                        if (obj == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    obj.getClass();
                    fctVar2 = i220.c((fy10) obj);
                    ect ectVar5 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
            case 2:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                try {
                    if (!z3) {
                        hzg.W(obj);
                        ect ectVar7 = gct.c;
                        nvy nvyVarA = p320Var.g.a(j);
                        long j3 = p320.l;
                        qs00 qs00Var = new qs00((Object) p320Var, (Object) nvyVarA, continuation, (byte) 23);
                        this.j = null;
                        this.i = true;
                        obj = isi.Y(cn1.n0(j3), qs00Var, this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z3) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    SyncStatusResponse syncStatusResponse = (SyncStatusResponse) obj;
                    syncStatusResponse.getClass();
                    fctVar3 = f9j.H(syncStatusResponse);
                    ect ectVar8 = gct.c;
                    break;
                } catch (Throwable th3) {
                    ect ectVar9 = gct.c;
                    fctVar3 = new fct(th3);
                }
                Throwable thB = gct.b(fctVar3);
                return thB == null ? new n220((r320) fctVar3) : new m220(thB);
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                try {
                    if (!z4) {
                        hzg.W(obj);
                        ect ectVar10 = gct.c;
                        de5 de5Var = new de5(new toi(p320Var.a, j, b2), (byte) 1);
                        this.j = null;
                        this.i = true;
                        if (p45.m(de5Var, this) == vo6Var3) {
                            return vo6Var3;
                        }
                    } else {
                        if (!z4) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar4 = Unit.a;
                    ect ectVar11 = gct.c;
                    break;
                } catch (Throwable th4) {
                    ect ectVar12 = gct.c;
                    fctVar4 = new fct(th4);
                }
                if (!(fctVar4 instanceof fct)) {
                    p320Var.k.c(p2y.ListItemRemoved);
                }
                return new gct(fctVar4);
        }
    }
}
