package defpackage;

import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oco implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OtherUserReviewsFragment c;

    public /* synthetic */ oco(OtherUserReviewsFragment otherUserReviewsFragment, byte b) {
        this.b = b;
        this.c = otherUserReviewsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        OtherUserReviewsFragment otherUserReviewsFragment = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                dgh[] dghVarArr = OtherUserReviewsFragment.u;
                th.getClass();
                if (th instanceof l520) {
                    return (ien) otherUserReviewsFragment.r.getValue();
                }
                return th instanceof IOException ? (ien) otherUserReviewsFragment.t.getValue() : (ien) otherUserReviewsFragment.s.getValue();
            default:
                dgh[] dghVarArr2 = OtherUserReviewsFragment.u;
                if (((e1p) obj) instanceof c1p) {
                    otherUserReviewsFragment.a0().t.setExpanded(false);
                }
                return Unit.a;
        }
    }
}
