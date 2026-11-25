package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gp7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ fcv k;
    public final /* synthetic */ int l;
    public final /* synthetic */ br7 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp7(yq7 yq7Var, fcv fcvVar, int i, br7 br7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = fcvVar;
        this.l = i;
        this.m = br7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new gp7(this.j, this.k, this.l, this.m, continuation, (byte) 0);
            default:
                return new gp7(this.j, this.k, this.l, this.m, continuation, (byte) 1);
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
        return ((gp7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                yq7 yq7Var = this.j;
                if (!z) {
                    hzg.W(obj);
                    at7 at7Var = yq7Var.N;
                    pau pauVarI = yq7Var.d.i();
                    this.i = true;
                    obj = at7Var.e(this.k, this.l, pauVarI, this.m, this);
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
                    yq7.l7(yq7Var, yq7Var.Y6(), eg0.SegmentLinked, null, false, 12);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                yq7 yq7Var2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    dl dlVar = yq7Var2.R;
                    this.i = true;
                    obj = dlVar.B(this.k, this.l, this.m, this);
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
                    yq7.l7(yq7Var2, yq7Var2.Y6(), eg0.SegmentUnlinked, null, false, 12);
                }
                return Unit.a;
        }
    }
}
