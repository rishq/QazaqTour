package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.community.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListOverflowFragment;
import com.alltrails.alltrails.ui.user.followlists.FollowListsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ldr implements f56, l46 {
    public final ComponentActivity a;
    public final y b;
    public final s9 c;
    public final u8h d;

    public ldr(ComponentActivity componentActivity, y yVar, s9 s9Var, u8h u8hVar) {
        yVar.getClass();
        this.a = componentActivity;
        this.b = yVar;
        this.c = s9Var;
        this.d = u8hVar;
    }

    @Override // defpackage.f56
    public final void a() {
        y yVar = this.b;
        a aVarD = rr4.d(yVar, yVar);
        aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVarD.d("ConnectionRequestsFragment");
        aVarD.j(R.id.full_screen_layout, new ConnectionRequestsFragment(), "ConnectionRequestsFragment", 1);
        aVarD.g();
    }

    @Override // defpackage.f56
    public final void b() {
        y yVar = this.b;
        a aVarD = rr4.d(yVar, yVar);
        aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVarD.d("ConnectionsListOverflowFragment");
        ws10 ws10Var = this.c.a.k;
        ws10Var.getClass();
        c46 c46Var = new c46(ws10Var.p());
        Bundle bundle = new Bundle();
        bundle.putInt("connections_list_overflow_title_key", R.string.people_you_may_know);
        bundle.putSerializable("connections_list_config_key", c46Var);
        ConnectionsListOverflowFragment connectionsListOverflowFragment = new ConnectionsListOverflowFragment();
        connectionsListOverflowFragment.setArguments(bundle);
        aVarD.j(R.id.full_screen_layout, connectionsListOverflowFragment, "ConnectionsListOverflowFragment", 1);
        aVarD.g();
    }

    @Override // defpackage.f56
    public final void c() {
        y yVar = this.b;
        a aVarD = rr4.d(yVar, yVar);
        aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVarD.d("FriendSuggestionsFragment");
        aVarD.j(R.id.full_screen_layout, new FriendSuggestionsFragment(), "FriendSuggestionsFragment", 1);
        aVarD.g();
    }

    @Override // defpackage.l46
    public final void d(boolean z) {
        ConnectionsFragment.r.getClass();
        ConnectionsFragment connectionsFragmentH = vs5.h(z);
        y yVar = this.b;
        yVar.getClass();
        a aVar = new a(yVar);
        aVar.d("ConnectionsFragment");
        aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVar.n(R.id.full_screen_layout, connectionsFragmentH, "ConnectionsFragment");
        aVar.g();
    }

    public final void e(iod iodVar, long j, boolean z) {
        if (z) {
            return;
        }
        y.a("ProfileNavigator", "Navigating to " + iodVar + ": Is logged in and followers/following not private to current user.");
        ws10 ws10Var = this.c.a.k;
        ws10Var.getClass();
        boolean zR = ws10Var.r(j);
        FollowListsFragment.o.getClass();
        iodVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putLong("user remote id key", j);
        bundle.putString("starting page type key", iodVar.name());
        bundle.putBoolean("FollowListsFragment.IsFirstPartyKey", zR);
        FollowListsFragment followListsFragment = new FollowListsFragment();
        followListsFragment.setArguments(bundle);
        y yVar = this.b;
        yVar.getClass();
        a aVar = new a(yVar);
        aVar.d("FollowListsFragment");
        aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVar.n(R.id.full_screen_layout, followListsFragment, "FollowListsFragment");
        aVar.g();
    }
}
