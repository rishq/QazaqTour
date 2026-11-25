package defpackage;

import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jnc {
    public static ol0 a(a.b bVar) {
        blc feedItemData = bVar.getFeedItemData();
        if (feedItemData != null) {
            if (feedItemData instanceof xkc) {
                return ol0.Trail;
            }
            if (feedItemData instanceof ykc) {
                return ol0.Trail;
            }
            if (feedItemData instanceof ukc) {
                return ol0.Activity;
            }
        }
        return ol0.Unknown;
    }

    public static of0 b(a.b bVar) {
        blc feedItemData = bVar.getFeedItemData();
        if (feedItemData != null) {
            if (feedItemData instanceof xkc) {
                return of0.Trail;
            }
            if (feedItemData instanceof vkc) {
                return of0.Photo;
            }
            if (feedItemData instanceof zkc) {
                return of0.Photo;
            }
            if (feedItemData instanceof ykc) {
                return of0.Trail;
            }
            if (feedItemData instanceof ukc) {
                return of0.Activity;
            }
            if (feedItemData instanceof wkc) {
                uos uosVar = tos.a;
                k530.l(u.j("This method doesn't support converting ", uosVar.b(a.b.class).A(), " to ", uosVar.b(of0.class).A()));
                return null;
            }
        }
        return of0.Unknown;
    }

    public static qf0 c(a.b bVar) {
        blc feedItemData = bVar.getFeedItemData();
        if (feedItemData != null) {
            if (feedItemData instanceof xkc) {
                return qf0.Review;
            }
            if (feedItemData instanceof zkc) {
                return qf0.Trail;
            }
            if (feedItemData instanceof vkc) {
                return qf0.Activity;
            }
            if (feedItemData instanceof ykc) {
                return qf0.Trail;
            }
            if (feedItemData instanceof ukc) {
                return qf0.Activity;
            }
            if (feedItemData instanceof wkc) {
                return qf0.List;
            }
        }
        return qf0.Unknown;
    }

    public static long d(blc blcVar) {
        Integer totalCount;
        ae3 commentSummary = blcVar.getCommentSummary();
        if (commentSummary == null || (totalCount = commentSummary.getTotalCount()) == null) {
            return 0L;
        }
        return totalCount.intValue();
    }

    public static long e(blc blcVar) {
        List<glc> reactions;
        olc reactionSummary = blcVar.getReactionSummary();
        if (reactionSummary == null || (reactions = reactionSummary.getReactions()) == null) {
            return 0L;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : reactions) {
            if (((glc) obj).getKind() == jlc.Like) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }
}
