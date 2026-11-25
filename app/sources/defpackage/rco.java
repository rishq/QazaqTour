package defpackage;

import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rco extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ un8 j;
    public final /* synthetic */ k7i k;
    public final /* synthetic */ ycd l;
    public final /* synthetic */ OtherUserReviewsFragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rco(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, OtherUserReviewsFragment otherUserReviewsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = otherUserReviewsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new rco(this.j, this.k, this.l, continuation, this.m, (byte) 0);
            default:
                return new rco(this.j, this.k, this.l, continuation, this.m, (byte) 1);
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
        return ((rco) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        OtherUserReviewsFragment otherUserReviewsFragment = this.m;
        ycd ycdVar = this.l;
        k7i k7iVar = this.k;
        un8 un8Var = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) un8Var.c;
                    qco qcoVar = new qco(ycdVar, continuation, otherUserReviewsFragment, (byte) 0);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, qcoVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) un8Var.c;
                    qco qcoVar2 = new qco(ycdVar, continuation, otherUserReviewsFragment, b2);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar, qcoVar2, this) == vo6Var2) {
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
        }
    }
}
