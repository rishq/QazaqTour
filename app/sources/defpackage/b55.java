package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment;
import com.alltrails.alltrails.community.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.community.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.community.feedpages.tabs.CommunityTab;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.community.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListOverflowFragment;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b55 implements f56, lnc {
    public final z13 a;
    public final hm2 b;
    public final a8e c;
    public final u8h d;
    public final sl e;

    public b55(z13 z13Var, hm2 hm2Var, a8e a8eVar, u8h u8hVar, sl slVar) {
        z13Var.getClass();
        hm2Var.getClass();
        a8eVar.getClass();
        u8hVar.getClass();
        this.a = z13Var;
        this.b = hm2Var;
        this.c = a8eVar;
        this.d = u8hVar;
        this.e = slVar;
    }

    @Override // defpackage.f56
    public final void a() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("ConnectionRequestsFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("ConnectionRequestsFragment");
            aVarD.n(R.id.full_screen_layout, new ConnectionRequestsFragment(), "ConnectionRequestsFragment");
            aVarD.g();
        }
    }

    @Override // defpackage.f56
    public final void b() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("ConnectionsListOverflowFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("ConnectionsListOverflowFragment");
            c46 c46Var = new c46(this.b.k.p());
            Bundle bundle = new Bundle();
            bundle.putInt("connections_list_overflow_title_key", R.string.people_you_may_know);
            bundle.putSerializable("connections_list_config_key", c46Var);
            ConnectionsListOverflowFragment connectionsListOverflowFragment = new ConnectionsListOverflowFragment();
            connectionsListOverflowFragment.setArguments(bundle);
            aVarD.n(R.id.full_screen_layout, connectionsListOverflowFragment, "ConnectionsListOverflowFragment");
            aVarD.g();
        }
    }

    @Override // defpackage.f56
    public final void c() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("FriendSuggestionsFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("FriendSuggestionsFragment");
            aVarD.n(R.id.full_screen_layout, new FriendSuggestionsFragment(), "FriendSuggestionsFragment");
            aVarD.g();
        }
    }

    public final void d(CommunityTab communityTab) {
        Fragment communityFeedPagesFragment;
        al alVar;
        Bundle bundleX;
        sl slVar = this.e;
        z13 z13Var = slVar.a;
        y supportFragmentManager = z13Var.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.F("CommunityFeedPagesFragment") == null) {
            a aVar = new a(supportFragmentManager);
            boolean zBooleanValue = ((Boolean) slVar.c.getValue()).booleanValue();
            byte b = 1;
            Continuation continuation = null;
            if (zBooleanValue) {
                if (communityTab == null) {
                    alVar = null;
                } else if (communityTab instanceof CommunityTab.CommunityFeed) {
                    alVar = al.Community;
                } else if (communityTab.equals(CommunityTab.FollowingFeed.b)) {
                    alVar = al.Following;
                } else {
                    if (!communityTab.equals(CommunityTab.MyPosts.b) && !communityTab.equals(CommunityTab.You.b)) {
                        k530.a();
                        return;
                    }
                    alVar = al.Activities;
                }
                if (communityTab instanceof CommunityTab.CommunityFeed) {
                    CommunityTab.CommunityFeed communityFeed = (CommunityTab.CommunityFeed) communityTab;
                    String str = communityFeed.b;
                    boolean z = communityFeed.c;
                    if (str == null) {
                        str = null;
                    }
                    bundleX = ut3.X(new Pair("community_feed_tab_feed_location_id", str), new Pair("community_feed_tab_show_search", Boolean.valueOf(z)));
                } else {
                    bundleX = Bundle.EMPTY;
                    bundleX.getClass();
                }
                communityFeedPagesFragment = new ActivityTabsFragment();
                communityFeedPagesFragment.setArguments(ut3.X(new Pair("activity_tabs_initial_tab_id", alVar != null ? alVar.name() : null), new Pair("activity_tabs_initial_tab_arguments", bundleX)));
            } else {
                if (zBooleanValue) {
                    k530.a();
                    return;
                }
                s2l s2lVar = CommunityFeedPagesFragment.B;
                if (communityTab == null) {
                    communityTab = CommunityTab.You.b;
                }
                s2lVar.getClass();
                communityFeedPagesFragment = new CommunityFeedPagesFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("tab_selected", communityTab);
                communityFeedPagesFragment.setArguments(bundle);
            }
            aVar.n(R.id.full_screen_layout, communityFeedPagesFragment, "CommunityFeedPagesFragment");
            aVar.g();
            ln1.f0(vbh.B(z13Var.getLifecycle()), null, null, new rl(slVar, continuation, b), 3);
        }
    }

    public final void e() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("ConnectionsFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("ConnectionsFragment");
            ConnectionsFragment.r.getClass();
            aVarD.n(R.id.full_screen_layout, vs5.h(false), "ConnectionsFragment");
            aVarD.g();
        }
    }

    public final void f() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("LocalFeedSearchFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("LocalFeedSearchFragment");
            LocalFeedSearchFragment.k.getClass();
            LocalFeedSearchFragment localFeedSearchFragment = new LocalFeedSearchFragment();
            localFeedSearchFragment.setArguments(ut3.X(new Pair("LocalFeedSearchFragment.Args.ShowKeyboardOnStart", Boolean.TRUE)));
            aVarD.n(R.id.full_screen_layout, localFeedSearchFragment, "LocalFeedSearchFragment");
            aVarD.g();
        }
    }

    public final void g() {
        z13 z13Var = this.a;
        if (z13Var.getSupportFragmentManager().F("NotificationsFragment") == null) {
            y supportFragmentManager = z13Var.getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVarD.d("NotificationsFragment");
            aVarD.n(R.id.full_screen_layout, new NotificationsInboxFragment(), "NotificationsFragment");
            aVarD.g();
        }
    }

    public final void h(ydw ydwVar) {
        y.a("CommunityActivityNavigator", "Navigating to single feed post ".concat("by URL " + ydwVar.e));
        int i = SingleCommunityFeedPostActivity.s;
        u8h u8hVar = this.d;
        z13 z13Var = this.a;
        z13Var.startActivity(ghj.J(z13Var, u8hVar, ydwVar));
    }

    public final void i(drl drlVar, CommunityTab communityTab) {
        CommunityTab communityFeed;
        if (drlVar == null) {
            d(communityTab);
            return;
        }
        tb5 tb5Var = drlVar.b;
        if (Intrinsics.f(tb5Var, nb5.INSTANCE)) {
            communityFeed = CommunityTab.FollowingFeed.b;
        } else if (tb5Var instanceof qb5) {
            qb5 qb5Var = (qb5) tb5Var;
            String str = qb5Var.b;
            if (str == null) {
                str = null;
            }
            communityFeed = new CommunityTab.CommunityFeed(str, qb5Var.c);
        } else if (Intrinsics.f(tb5Var, rb5.INSTANCE)) {
            communityFeed = CommunityTab.MyPosts.b;
        } else {
            if (!Intrinsics.f(tb5Var, sb5.INSTANCE)) {
                k530.a();
                return;
            }
            communityFeed = CommunityTab.You.b;
        }
        d(communityFeed);
        n85 n85Var = drlVar.c;
        int i = n85Var == null ? -1 : a55.a[n85Var.ordinal()];
        if (i != -1) {
            if (i == 1) {
                e();
            } else if (i == 2) {
                g();
            } else {
                k530.a();
            }
        }
    }

    public final void j() {
        d(null);
    }
}
