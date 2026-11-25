package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pew {
    public final qyi a;

    public pew() {
        this(new nyi());
    }

    public final Long a() {
        wq10 user;
        qyi qyiVar = this.a;
        if (!(qyiVar instanceof kyi)) {
            return null;
        }
        a aVar = (a) ((kyi) qyiVar).a;
        if (!(aVar instanceof a.b) || (user = ((a.b) aVar).getFeedItemData().getUser()) == null) {
            return null;
        }
        return Long.valueOf(user.getRemoteId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pew) && Intrinsics.f(this.a, ((pew) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SingleCommunityFeedPostViewState(load=" + this.a + ")";
    }

    public pew(qyi qyiVar) {
        this.a = qyiVar;
    }
}
