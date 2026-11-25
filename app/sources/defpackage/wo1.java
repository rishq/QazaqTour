package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wo1 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ double j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo1(boolean z, uo1 uo1Var, uo1 uo1Var2, xo1 xo1Var, double d, Continuation continuation) {
        super(2, continuation);
        this.i = z;
        this.k = uo1Var;
        this.l = uo1Var2;
        this.m = xo1Var;
        this.j = d;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                return new wo1(this.i, (uo1) obj4, (uo1) obj3, (xo1) obj2, this.j, continuation);
            default:
                return new wo1((kxi) obj4, (jri) obj3, (ArrayList) obj2, this.j, continuation);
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
        return ((wo1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        uo1 uo1Var;
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                uo1 uo1Var2 = (uo1) obj3;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!this.i && (uo1Var = (uo1) obj4) != uo1Var2) {
                    hz0 hz0Var = ((xo1) obj2).b;
                    wd0 analyticsId = uo1Var.getAnalyticsId();
                    if (analyticsId == null) {
                        analyticsId = wd0.Unknown;
                    }
                    wd0 analyticsId2 = uo1Var2.getAnalyticsId();
                    if (analyticsId2 == null) {
                        analyticsId2 = wd0.Unknown;
                    }
                    hz0Var.b(new bh3(analyticsId, analyticsId2, this.j));
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (((kxi) obj4).d((jri) obj3, (ArrayList) obj2, this.j, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    Object obj5 = ((gct) obj).b;
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo1(kxi kxiVar, jri jriVar, ArrayList arrayList, double d, Continuation continuation) {
        super(2, continuation);
        this.k = kxiVar;
        this.l = jriVar;
        this.m = arrayList;
        this.j = d;
    }
}
