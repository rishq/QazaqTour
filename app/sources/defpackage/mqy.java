package defpackage;

import com.alltrails.alltrails.ui.user.reviews.ThirdPartyReviewsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mqy implements eor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ThirdPartyReviewsFragment b;

    public /* synthetic */ mqy(ThirdPartyReviewsFragment thirdPartyReviewsFragment, byte b) {
        this.a = b;
        this.b = thirdPartyReviewsFragment;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        ThirdPartyReviewsFragment thirdPartyReviewsFragment = this.b;
        switch (b) {
            case 0:
                return thirdPartyReviewsFragment.getViewLifecycleOwner();
            default:
                return thirdPartyReviewsFragment.getContext();
        }
    }
}
