package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.alltrails.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.alltrails.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.alltrails.invalid.localmunity.feedpages.tabs.a;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f65 extends zyd {
    public final List k;
    public final a l;
    public final long m;
    public final lnc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f65(List list, a aVar, y yVar, m7i m7iVar, long j, lnc lncVar) {
        super(yVar, m7iVar);
        list.getClass();
        aVar.getClass();
        yVar.getClass();
        m7iVar.getClass();
        lncVar.getClass();
        this.k = list;
        this.l = aVar;
        this.m = j;
        this.n = lncVar;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // defpackage.zyd
    public final Fragment i(int i) {
        Object local;
        List list = this.k;
        if (list.get(i) instanceof CommunityTab.You) {
            yyi yyiVar = new yyi(this.m, true, true);
            ((b55) this.n).getClass();
            return pw5.q(ContentListFragment.i1, yyiVar, null, 2);
        }
        vs5 vs5Var = PagedCommunityFeedFragment.A;
        CommunityTab communityTab = (CommunityTab) list.get(i);
        this.l.getClass();
        communityTab.getClass();
        if (communityTab instanceof CommunityTab.CommunityFeed) {
            CommunityTab.CommunityFeed communityFeed = (CommunityTab.CommunityFeed) communityTab;
            local = new CommunityFeedConfiguration.Local(communityFeed.b, communityFeed.c, 4);
        } else if (communityTab instanceof CommunityTab.MyPosts) {
            local = CommunityFeedConfiguration.MyFeed.b;
        } else {
            if (!(communityTab instanceof CommunityTab.FollowingFeed)) {
                if (communityTab instanceof CommunityTab.You) {
                    k530.f("You tab is not a feed");
                    return null;
                }
                k530.a();
                return null;
            }
            local = CommunityFeedConfiguration.Timeline.b;
        }
        vs5Var.getClass();
        PagedCommunityFeedFragment pagedCommunityFeedFragment = new PagedCommunityFeedFragment();
        pagedCommunityFeedFragment.setArguments(ut3.X(new Pair("CommunityFeedConfigurationKey", local)));
        return pagedCommunityFeedFragment;
    }
}
