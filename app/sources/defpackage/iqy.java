package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iqy extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ThirdPartyReviewsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iqy(Continuation continuation, ThirdPartyReviewsFragment thirdPartyReviewsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = thirdPartyReviewsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ThirdPartyReviewsFragment thirdPartyReviewsFragment = this.j;
        switch (b) {
            case 0:
                iqy iqyVar = new iqy(continuation, thirdPartyReviewsFragment, (byte) 0);
                iqyVar.i = obj;
                return iqyVar;
            case 1:
                iqy iqyVar2 = new iqy(continuation, thirdPartyReviewsFragment, (byte) 1);
                iqyVar2.i = obj;
                return iqyVar2;
            default:
                iqy iqyVar3 = new iqy(continuation, thirdPartyReviewsFragment, (byte) 2);
                iqyVar3.i = obj;
                return iqyVar3;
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
        return ((iqy) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ThirdPartyReviewsFragment thirdPartyReviewsFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                w5u w5uVar = ThirdPartyReviewsFragment.t;
                qyi qyiVar = ((ggt) obj2).b;
                if (qyiVar instanceof nyi) {
                    thirdPartyReviewsFragment.a0().w(new b36(ThirdPartyReviewsFragment.w, (byte) 3));
                } else if (qyiVar instanceof myi) {
                    thirdPartyReviewsFragment.a0().v();
                } else {
                    if (!(qyiVar instanceof kyi)) {
                        k530.a();
                        return null;
                    }
                    oyr oyrVar = (oyr) ((kyi) qyiVar).a;
                    if (oyrVar.isEmpty()) {
                        thirdPartyReviewsFragment.a0().v();
                    } else {
                        long j = ThirdPartyReviewsFragment.v;
                        l8i viewLifecycleOwner = thirdPartyReviewsFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        thirdPartyReviewsFragment.a0().w(new pyr(j, viewLifecycleOwner, oyrVar));
                    }
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p0p p0pVar = (p0p) obj2;
                w5u w5uVar2 = ThirdPartyReviewsFragment.t;
                tmt tmtVar = (tmt) thirdPartyReviewsFragment.k.getValue();
                omt omtVar = omt.ThirdPartyReviews;
                Context contextRequireContext = thirdPartyReviewsFragment.requireContext();
                contextRequireContext.getClass();
                p0pVar.getClass();
                omtVar.getClass();
                ((a5) thirdPartyReviewsFragment.o.getValue(thirdPartyReviewsFragment, ThirdPartyReviewsFragment.u[3])).A(bti.b0(p0pVar, new zx5((Object) tmtVar, (Object) omtVar, (Object) contextRequireContext, (Continuation) null, (byte) 21)));
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj2).a(thirdPartyReviewsFragment);
                return Unit.a;
        }
    }
}
