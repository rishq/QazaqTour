package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class per extends qer {
    public final long a;
    public final boolean b;

    public per(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    @Override // defpackage.qer
    public final Fragment a() {
        if (this.b) {
            return new FirstPartyReviewsFragment();
        }
        ThirdPartyReviewsFragment.t.getClass();
        Bundle bundle = new Bundle();
        bundle.putLong("user remote id key", this.a);
        ThirdPartyReviewsFragment thirdPartyReviewsFragment = new ThirdPartyReviewsFragment();
        thirdPartyReviewsFragment.setArguments(bundle);
        return thirdPartyReviewsFragment;
    }

    @Override // defpackage.qer
    public final int b() {
        return R.string.user_reviews;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof per)) {
            return false;
        }
        per perVar = (per) obj;
        return this.a == perVar.a && this.b == perVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("Reviews(userRemoteId=", this.a, ", isFirstParty=", this.b);
        sbV.append(")");
        return sbV.toString();
    }
}
