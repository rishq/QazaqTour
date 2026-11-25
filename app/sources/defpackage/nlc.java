package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nlc {
    public static final int $stable = 8;
    private final String feedItemId;
    private final mlc feedItemReactionLoad;

    public nlc(String str, mlc mlcVar) {
        str.getClass();
        mlcVar.getClass();
        this.feedItemId = str;
        this.feedItemReactionLoad = mlcVar;
    }

    public static /* synthetic */ nlc copy$default(nlc nlcVar, String str, mlc mlcVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nlcVar.feedItemId;
        }
        if ((i & 2) != 0) {
            mlcVar = nlcVar.feedItemReactionLoad;
        }
        return nlcVar.copy(str, mlcVar);
    }

    public final String component1() {
        return this.feedItemId;
    }

    public final mlc component2() {
        return this.feedItemReactionLoad;
    }

    public final nlc copy(String str, mlc mlcVar) {
        str.getClass();
        mlcVar.getClass();
        return new nlc(str, mlcVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlc)) {
            return false;
        }
        nlc nlcVar = (nlc) obj;
        return Intrinsics.f(this.feedItemId, nlcVar.feedItemId) && Intrinsics.f(this.feedItemReactionLoad, nlcVar.feedItemReactionLoad);
    }

    public final String getFeedItemId() {
        return this.feedItemId;
    }

    public final mlc getFeedItemReactionLoad() {
        return this.feedItemReactionLoad;
    }

    public int hashCode() {
        return this.feedItemReactionLoad.hashCode() + (this.feedItemId.hashCode() * 31);
    }

    public String toString() {
        return "FeedItemReactionLoadUpdate(feedItemId=" + this.feedItemId + ", feedItemReactionLoad=" + this.feedItemReactionLoad + ")";
    }
}
