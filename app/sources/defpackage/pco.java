package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pco extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ OtherUserReviewsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pco(Continuation continuation, OtherUserReviewsFragment otherUserReviewsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = otherUserReviewsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        OtherUserReviewsFragment otherUserReviewsFragment = this.j;
        switch (b) {
            case 0:
                pco pcoVar = new pco(continuation, otherUserReviewsFragment, (byte) 0);
                pcoVar.i = obj;
                return pcoVar;
            case 1:
                pco pcoVar2 = new pco(continuation, otherUserReviewsFragment, (byte) 1);
                pcoVar2.i = obj;
                return pcoVar2;
            default:
                pco pcoVar3 = new pco(continuation, otherUserReviewsFragment, (byte) 2);
                pcoVar3.i = obj;
                return pcoVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((pco) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        OtherUserReviewsFragment otherUserReviewsFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr = OtherUserReviewsFragment.u;
                qyi qyiVar = ((ggt) obj2).b;
                if (qyiVar instanceof nyi) {
                    otherUserReviewsFragment.c0().w(new b36(OtherUserReviewsFragment.w, (byte) 3));
                } else if (qyiVar instanceof myi) {
                    otherUserReviewsFragment.c0().v();
                } else {
                    if (!(qyiVar instanceof kyi)) {
                        k530.a();
                        return null;
                    }
                    oyr oyrVar = (oyr) ((kyi) qyiVar).a;
                    if (oyrVar.isEmpty()) {
                        otherUserReviewsFragment.c0().v();
                    } else {
                        long j = OtherUserReviewsFragment.v;
                        l8i viewLifecycleOwner = otherUserReviewsFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        otherUserReviewsFragment.c0().w(new pyr(j, viewLifecycleOwner, oyrVar));
                    }
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p0p p0pVar = (p0p) obj2;
                dgh[] dghVarArr2 = OtherUserReviewsFragment.u;
                tmt tmtVar = (tmt) otherUserReviewsFragment.l.getValue();
                omt omtVar = omt.OtherUserReviews;
                Context contextRequireContext = otherUserReviewsFragment.requireContext();
                contextRequireContext.getClass();
                p0pVar.getClass();
                omtVar.getClass();
                otherUserReviewsFragment.b0().A(bti.b0(p0pVar, new zx5((Object) tmtVar, (Object) omtVar, (Object) contextRequireContext, (Continuation) null, (byte) 21)));
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj2).a(otherUserReviewsFragment);
                return Unit.a;
        }
    }
}
