package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nhv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SelfReviewsFragment c;

    public /* synthetic */ nhv(SelfReviewsFragment selfReviewsFragment, byte b) {
        this.b = b;
        this.c = selfReviewsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        SelfReviewsFragment selfReviewsFragment = this.c;
        switch (b) {
            case 0:
                el20 el20Var = selfReviewsFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                q activity = selfReviewsFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.w();
                }
                return Unit.a;
            case 2:
                el20 el20Var2 = selfReviewsFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                l8i viewLifecycleOwner = selfReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Context contextRequireContext = selfReviewsFragment.requireContext();
                contextRequireContext.getClass();
                z85 z85Var = selfReviewsFragment.i;
                if (z85Var != null) {
                    return new qst(viewLifecycleOwner, contextRequireContext, z85Var, true, 0.0f).b(new nhv(selfReviewsFragment, (byte) 1));
                }
                Intrinsics.l("nullStateAnalyticsLogger");
                throw null;
        }
    }
}
