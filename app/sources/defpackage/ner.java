package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.ui.user.profile.feed.UserProfileFeedFragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ner extends qer {
    public final long a;
    public final boolean b;

    public ner(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    @Override // defpackage.qer
    public final Fragment a() {
        i420 i420Var = UserProfileFeedFragment.o;
        CommunityFeedConfiguration.ProfileFeed profileFeed = new CommunityFeedConfiguration.ProfileFeed(this.a, this.b);
        i420Var.getClass();
        UserProfileFeedFragment userProfileFeedFragment = new UserProfileFeedFragment();
        userProfileFeedFragment.setArguments(ut3.X(new Pair("UserCommunityFeedFragment.Key.Config", profileFeed)));
        return userProfileFeedFragment;
    }

    @Override // defpackage.qer
    public final int b() {
        return R.string.feed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ner)) {
            return false;
        }
        ner nerVar = (ner) obj;
        return this.a == nerVar.a && this.b == nerVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("Feed(userRemoteId=", this.a, ", isFirstParty=", this.b);
        sbV.append(")");
        return sbV.toString();
    }
}
