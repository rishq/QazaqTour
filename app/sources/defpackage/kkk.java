package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kkk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ long j;
    public final /* synthetic */ vge k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kkk(vge vgeVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = vgeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                kkk kkkVar = new kkk(this.k, continuation, (byte) 0);
                kkkVar.j = ((Number) obj).longValue();
                return kkkVar;
            default:
                kkk kkkVar2 = new kkk(this.k, continuation, (byte) 1);
                kkkVar2.j = ((Number) obj).longValue();
                return kkkVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Number number = (Number) obj;
        switch (this.h) {
            case 0:
                return ((kkk) create(Long.valueOf(number.longValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((kkk) create(Long.valueOf(number.longValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        vge vgeVar = this.k;
        switch (b) {
            case 0:
                long j = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xst xstVar = (xst) vgeVar.c;
                this.j = j;
                this.i = true;
                gtt gttVar = (gtt) xstVar;
                gttVar.getClass();
                Object objK0 = ln1.K0(gttVar.i, new ftt(gttVar, new ctt(gttVar, j, null), j, null), this);
                return objK0 == vo6Var ? vo6Var : objK0;
            default:
                long j2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xst xstVar2 = (xst) vgeVar.c;
                this.j = j2;
                this.i = true;
                gtt gttVar2 = (gtt) xstVar2;
                gttVar2.getClass();
                Object objK1 = ln1.K0(gttVar2.i, new ftt(gttVar2, new ett(gttVar2, j2, null), j2, null), this);
                return objK1 == vo6Var2 ? vo6Var2 : objK1;
        }
    }
}
