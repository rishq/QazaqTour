package defpackage;

import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sco extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ OtherUserReviewsFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sco(OtherUserReviewsFragment otherUserReviewsFragment, byte b) {
        super(0);
        this.h = b;
        this.i = otherUserReviewsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        return this.i;
    }
}
