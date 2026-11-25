package defpackage;

import com.alltrails.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ajc {
    public final CommunityFeedConfiguration a;

    public ajc(CommunityFeedConfiguration communityFeedConfiguration) {
        communityFeedConfiguration.getClass();
        this.a = communityFeedConfiguration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ajc) && Intrinsics.f(this.a, ((ajc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Config(feedConfiguration=" + this.a + ")";
    }
}
