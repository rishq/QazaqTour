package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class np7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ br7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np7(yq7 yq7Var, long j, br7 br7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = j;
        this.l = br7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new np7(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new np7(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((np7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        br7 br7Var = this.l;
        long j = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                yq7 yq7Var = this.j;
                if (!z) {
                    hzg.W(obj);
                    dl dlVar = yq7Var.R;
                    this.i = true;
                    obj = dlVar.f(j, br7Var, this);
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
                if (((Boolean) obj).booleanValue()) {
                    yq7.l7(yq7Var, yq7Var.Y6(), eg0.SegmentUnlinked, null, false, 12);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                yq7 yq7Var2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    dl dlVar2 = yq7Var2.R;
                    this.i = true;
                    obj = dlVar2.q(j, br7Var, this);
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
                if (((Boolean) obj).booleanValue()) {
                    yq7.l7(yq7Var2, yq7Var2.Y6(), eg0.SegmentLinked, null, false, 12);
                }
                return Unit.a;
        }
    }
}
