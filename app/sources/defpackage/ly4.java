package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ly4 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ly4(Object obj, long j, long j2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.l = obj;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.l;
        switch (b) {
            case 0:
                return new ly4((mq50) obj, this.j, this.k, continuation, (byte) 0);
            default:
                return new ly4((g89) obj, this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ly4) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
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
                ow4 ow4Var = (ow4) ((mq50) obj2).c;
                String strValueOf = String.valueOf(this.j);
                String strValueOf2 = String.valueOf(this.k);
                this.i = true;
                Object objA = ow4Var.a(strValueOf, strValueOf2, this);
                return objA == vo6Var ? vo6Var : objA;
            default:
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
                tpv tpvVar = ((g89) obj2).a;
                this.i = true;
                Object objA2 = tpvVar.a(this.j, this.k, this);
                return objA2 == vo6Var2 ? vo6Var2 : objA2;
        }
    }
}
