package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fip extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ov9 j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fip(byte b, long j, ov9 ov9Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = ov9Var;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new fip((byte) 0, this.k, this.j, continuation);
            default:
                return new fip((byte) 1, this.k, this.j, continuation);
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
        return ((fip) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objC;
        byte b = this.h;
        of10 of10Var = of10.a;
        pf10 pf10Var = pf10.a;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                long j = this.k;
                ov9 ov9Var = this.j;
                if (!z) {
                    hzg.W(obj);
                    yza yzaVar = (yza) ov9Var.c;
                    eip eipVar = new eip((byte) 0, j, ov9Var, null);
                    lpn lpnVar = new lpn(2, null, (byte) 6);
                    this.i = true;
                    objA = yzaVar.a(eipVar, lpnVar, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                Throwable thB = gct.b(objA);
                if (thB == null) {
                    return pf10Var;
                }
                tfj.k(((ofy) ov9Var.g).a(), "ParkPassportRepositoryImpl", d6e.i(j, "failed to collect stamp item for areaId: "), thB, null, null, 24);
                return of10Var;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                long j2 = this.k;
                ov9 ov9Var2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    yza yzaVar2 = (yza) ov9Var2.c;
                    eip eipVar2 = new eip((byte) 1, j2, ov9Var2, null);
                    this.i = true;
                    objC = yzaVar2.c(eipVar2, this);
                    if (objC == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(objC);
                if (thB2 == null) {
                    return pf10Var;
                }
                tfj.k(((ofy) ov9Var2.g).a(), "ParkPassportRepositoryImpl", d6e.i(j2, "failed to remove stamp item for areaId: "), thB2, null, null, 24);
                return of10Var;
        }
    }
}
