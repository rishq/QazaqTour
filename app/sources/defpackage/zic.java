package defpackage;

import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zic {
    public static final af0 a(CommunityFeedConfiguration communityFeedConfiguration) {
        communityFeedConfiguration.getClass();
        if (communityFeedConfiguration != null) {
            if (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) {
                return af0.MyPosts;
            }
            if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
                return af0.Feed;
            }
            if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) {
                return af0.LocationFeed;
            }
            if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Single) {
                return ((CommunityFeedConfiguration.Single) communityFeedConfiguration).c ? af0.IndividualFirstPartyPost : af0.IndividualThirdPartyPost;
            }
            if (communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed) {
                return ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration).c ? af0.MyPosts : af0.ThirdPartyProfilePosts;
            }
        }
        k530.a();
        return null;
    }
}
