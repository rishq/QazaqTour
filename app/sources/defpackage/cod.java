package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.followlists.FollowListsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cod extends zyd {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ Fragment l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cod(FollowListsFragment followListsFragment, y yVar, m7i m7iVar) {
        super(yVar, m7iVar);
        this.l = followListsFragment;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        byte b = this.k;
        Fragment fragment = this.l;
        switch (b) {
            case 0:
                ga6 ga6Var = FollowListsFragment.o;
                return ((FollowListsFragment) fragment).b0().b.d();
            default:
                return ((UserDetailsFragment) fragment).v.size();
        }
    }

    @Override // defpackage.zyd
    public final Fragment i(int i) {
        g46 e46Var;
        byte b = this.k;
        Fragment fragment = this.l;
        switch (b) {
            case 0:
                FollowListsFragment followListsFragment = (FollowListsFragment) fragment;
                v2y v2yVar = followListsFragment.l;
                ga6 ga6Var = FollowListsFragment.o;
                int i2 = bod.a[((iod) followListsFragment.b0().b.get(i)).ordinal()];
                if (i2 == 1) {
                    e46Var = new e46(followListsFragment.c0());
                } else if (i2 == 2) {
                    e46Var = new a46(followListsFragment.c0(), ((Boolean) v2yVar.getValue()).booleanValue());
                } else {
                    if (i2 != 3) {
                        k530.a();
                        return null;
                    }
                    e46Var = new b46(followListsFragment.c0(), ((Boolean) v2yVar.getValue()).booleanValue());
                }
                ConnectionsListFragment.o.getClass();
                return fv5.d(e46Var);
            default:
                return ((qer) ((UserDetailsFragment) fragment).v.get(i)).a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cod(UserDetailsFragment userDetailsFragment) {
        super(userDetailsFragment);
        this.l = userDetailsFragment;
    }
}
