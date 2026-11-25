package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uc6 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ uc6(RecyclerView recyclerView, byte b) {
        this.b = b;
        this.c = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        RecyclerView recyclerView = this.c;
        switch (b) {
            case 0:
                pw5 pw5Var = ContentListFragment.i1;
                recyclerView.m0(0);
                break;
            case 1:
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                recyclerView.m0(0);
                break;
            case 2:
                w5u w5uVar = ThirdPartyReviewsFragment.t;
                recyclerView.m0(0);
                break;
            case 3:
                i420 i420Var = UserProfileFeedFragment.o;
                recyclerView.m0(0);
                break;
            default:
                u4u u4uVar = UserProfilePhotoFragment.k;
                recyclerView.m0(0);
                break;
        }
    }
}
