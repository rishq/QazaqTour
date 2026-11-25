package com.alltrails.invalid.localmunity.connections.connectpage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.a01;
import defpackage.ai;
import defpackage.apw;
import defpackage.b06;
import defpackage.cg20;
import defpackage.cn1;
import defpackage.cx1;
import defpackage.dgh;
import defpackage.e30;
import defpackage.e78;
import defpackage.egd;
import defpackage.eh4;
import defpackage.ehn;
import defpackage.el20;
import defpackage.eor;
import defpackage.f2i;
import defpackage.f56;
import defpackage.f84;
import defpackage.ft4;
import defpackage.g7;
import defpackage.gif;
import defpackage.hn;
import defpackage.hw;
import defpackage.hz0;
import defpackage.isg;
import defpackage.iw;
import defpackage.jv1;
import defpackage.k7i;
import defpackage.khl;
import defpackage.knc;
import defpackage.ko40;
import defpackage.l8i;
import defpackage.lls;
import defpackage.ln1;
import defpackage.myh;
import defpackage.n36;
import defpackage.nb4;
import defpackage.nhn;
import defpackage.nj5;
import defpackage.nw3;
import defpackage.o36;
import defpackage.oi5;
import defpackage.oy5;
import defpackage.p36;
import defpackage.pl40;
import defpackage.q36;
import defpackage.qgn;
import defpackage.qin;
import defpackage.r36;
import defpackage.s36;
import defpackage.s7j;
import defpackage.tos;
import defpackage.tuc;
import defpackage.tvu;
import defpackage.u;
import defpackage.u36;
import defpackage.u55;
import defpackage.un8;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v23;
import defpackage.v2y;
import defpackage.v55;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vhi;
import defpackage.vnh;
import defpackage.vs5;
import defpackage.w;
import defpackage.w56;
import defpackage.wic;
import defpackage.wuk;
import defpackage.x16;
import defpackage.x36;
import defpackage.xb;
import defpackage.xs4;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.yqh;
import defpackage.z13;
import defpackage.z68;
import defpackage.z85;
import defpackage.zn2;
import defpackage.zz5;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/community/connections/connectpage/ConnectionsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "vs5", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectionsFragment extends BaseFragment {
    public el20 f;
    public f56 g;
    public gif h;
    public xs4 i;
    public knc j;
    public yqh k;
    public final g7 l;
    public final g7 m;
    public final g7 n;
    public final v2y o;
    public final zn2 p;
    public ko40 q;
    public static final /* synthetic */ dgh[] s = {new khl(ConnectionsFragment.class, "binding", "getBinding()Lcom/alltrails/cmty/general/databinding/CommunityConnectsFragmentBinding;", 0)};
    public static final vs5 r = new vs5();

    public ConnectionsFragment() {
        q36 q36Var = new q36(this, (byte) 0);
        u36 u36Var = new u36(this, (byte) 1);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new hw(u36Var, (byte) 23));
        uos uosVar = tos.a;
        this.l = new g7(uosVar.b(w56.class), new iw(xvhVarA, (byte) 16), q36Var, new iw(xvhVarA, (byte) 17));
        q36 q36Var2 = new q36(this, (byte) 1);
        xvh xvhVarA2 = myh.a(f2iVar, new hw(new u36(this, (byte) 2), (byte) 24));
        this.m = new g7(uosVar.b(wuk.class), new iw(xvhVarA2, (byte) 18), q36Var2, new iw(xvhVarA2, (byte) 19));
        q36 q36Var3 = new q36(this, (byte) 2);
        xvh xvhVarA3 = myh.a(f2iVar, new hw(new u36(this, (byte) 0), (byte) 22));
        this.n = new g7(uosVar.b(lls.class), new iw(xvhVarA3, (byte) 14), q36Var3, new iw(xvhVarA3, (byte) 15));
        this.o = myh.b(new q36(this, (byte) 3));
        this.p = e78.h(this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final u55 a0() {
        return (u55) this.p.getValue(this, s[0]);
    }

    public final w56 b0() {
        return (w56) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        menu.clear();
        menuInflater.inflate(R.menu.basic_search_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = u55.y;
        u55 u55Var = (u55) z68.c(layoutInflater, R.layout.community_connects_fragment, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(u55Var, viewLifecycleOwner);
        zn2 zn2Var = this.p;
        dgh dghVar = s[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = u55Var;
        v55 v55Var = (v55) a0();
        v55Var.x = new pl40((byte) 11);
        synchronized (v55Var) {
            v55Var.z |= 8;
        }
        v55Var.m(3);
        v55Var.p();
        a0().v.setItemAnimator(null);
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        y supportFragmentManager;
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.menu_search_button) {
                return super.onOptionsItemSelected(menuItem);
            }
            b0().r.g(Boolean.TRUE);
            return true;
        }
        q activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.X();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        nw3 nw3Var;
        nw3 nw3Var2;
        menu.getClass();
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_search_button);
        if (menuItemFindItem != null) {
            View actionView = menuItemFindItem.getActionView();
            SearchView searchView = actionView instanceof SearchView ? (SearchView) actionView : null;
            if (searchView != null) {
                searchView.setQueryHint(searchView.getContext().getResources().getString(R.string.community_connect_search_placeholder_text));
            }
            this.q = new ko40(menuItemFindItem);
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
            ko40 ko40Var = this.q;
            if (ko40Var != null && (nw3Var2 = (nw3) ko40Var.e) != null) {
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7i.STARTED, (ycd) nw3Var2, (Continuation) null, (Object) b0(), (byte) 1), 3);
            }
            ko40 ko40Var2 = this.q;
            if (ko40Var2 != null && (nw3Var = (nw3) ko40Var2.d) != null) {
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7i.STARTED, (ycd) nw3Var, (Continuation) null, this.m.getValue(), (byte) 2), 3);
            }
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean("showSearchOnStart", false)) {
                return;
            }
            b0().r.g(Boolean.TRUE);
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("showSearchOnStart");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        zz5 zz5Var = b0().f;
        zz5Var.b.b(new w((byte) 2));
        zz5Var.c.c("community_connect_time", new cx1((Object) zz5Var, (Continuation) (0 == true ? 1 : 0), (byte) 1));
        q activity = getActivity();
        v23 v23Var = activity instanceof v23 ? (v23) activity : null;
        if (v23Var != null) {
            v23Var.U(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        b0().f.c.b("community_connect_time", false);
        super.onStop();
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = b0().n;
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 0), 3);
        final pl40 pl40Var = a0().x;
        if (pl40Var != null) {
            Toolbar toolbar = a0().w;
            toolbar.getClass();
            toolbar.setTitle(getString(R.string.connect));
            q activity = getActivity();
            z13 z13Var = activity instanceof z13 ? (z13) activity : null;
            if (z13Var != null) {
                z13Var.setSupportActionBar(toolbar);
            }
            xb xbVarV = V();
            final byte b = 1;
            if (xbVarV != null) {
                xbVarV.q(true);
            }
            registerForContextMenu(toolbar);
            l8i viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            Class<ConnectionsFragment> cls = ConnectionsFragment.class;
            tuc tucVar = new tuc(viewLifecycleOwner2, new jv1(2, this, cls, "onMemberSearchClick", "onMemberSearchClick(JI)V", 0, (byte) 10), new q36(this, (byte) 4));
            l8i viewLifecycleOwner3 = getViewLifecycleOwner();
            ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new a01(u.c(viewLifecycleOwner3, viewLifecycleOwner3), k7iVar, (ycd) ((wuk) this.m.getValue()).i, (Continuation) null, (Object) pl40Var, (Object) tucVar, (byte) 7), 3);
            ehn ehnVar = b0().l;
            p36 p36Var = new p36(new r36((byte) 2), (byte) 5);
            ehnVar.getClass();
            byte b2 = 0;
            vnh vnhVarD0 = ln1.D0(new nhn(new qin(ehnVar, p36Var, (byte) 0), (byte) 0), "ConnectionsFragment", null, null, new Function1(this) { // from class: m36
                public final /* synthetic */ ConnectionsFragment c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b3 = b;
                    pl40 pl40Var2 = pl40Var;
                    ConnectionsFragment connectionsFragment = this.c;
                    switch (b3) {
                        case 0:
                            vs5 vs5Var = ConnectionsFragment.r;
                            connectionsFragment.a0().t.setRefreshing(false);
                            ((i5n) pl40Var2.c).k((List) obj);
                            break;
                        default:
                            Boolean bool = (Boolean) obj;
                            vs5 vs5Var2 = ConnectionsFragment.r;
                            if (bool.booleanValue()) {
                                ((wuk) connectionsFragment.m.getValue()).d.a.b(new w((byte) 22));
                                ko40 ko40Var = connectionsFragment.q;
                                if (ko40Var != null) {
                                    ((MenuItem) ko40Var.c).expandActionView();
                                }
                            }
                            ((mgl) pl40Var2.e).k(bool);
                            break;
                    }
                    return Unit.a;
                }
            }, 6);
            l8i viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            ut3.l0(vnhVarD0, viewLifecycleOwner4);
            xs4 xs4Var = this.i;
            if (xs4Var == null) {
                Intrinsics.l("groupieItemFactoryCreator");
                throw null;
            }
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            w56 w56VarB0 = b0();
            l8i viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            ft4 ft4Var = new ft4(1, this, cls, "onUserClicked", "onUserClicked(J)V", 0, HttpConstants.CR);
            oy5 oy5Var = new oy5(0, this, ConnectionsFragment.class, "retryButtonClicked", "retryButtonClicked()V", 0, (byte) 12);
            Object obj = ((eor) xs4Var.d).get();
            obj.getClass();
            wic wicVar = (wic) obj;
            Object obj2 = ((eor) xs4Var.e).get();
            obj2.getClass();
            Object obj3 = ((eor) xs4Var.f).get();
            obj3.getClass();
            vhi vhiVar = new vhi(contextRequireContext, w56VarB0, viewLifecycleOwner5, ft4Var, wicVar, (hz0) obj2, (b06) obj3, oy5Var, (z85) xs4Var.g, (hn) xs4Var.c);
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            cg20 cg20Var = new cg20(contextRequireContext2, R.dimen.space_16);
            Context contextRequireContext3 = requireContext();
            contextRequireContext3.getClass();
            cg20 cg20Var2 = new cg20(contextRequireContext3, R.dimen.list_trailing_spacing);
            vf3 vf3VarJ = cn1.j(((lls) this.n.getValue()).c.d, vbh.B(getLifecycle()).c);
            gif gifVar = this.h;
            if (gifVar == null) {
                Intrinsics.l("uiScheduler");
                throw null;
            }
            qin qinVar = new qin(ln1.I(b0().l, vf3VarJ.w(gifVar)), new p36(new n36(vhiVar, this, b), (byte) 3), (byte) 0);
            ehn ehnVar2 = b0().l;
            p36 p36Var2 = new p36(new r36(b2), (byte) 1);
            ehnVar2.getClass();
            qin qinVar2 = new qin(ehnVar2, p36Var2, (byte) 0);
            String string = requireContext().getString(R.string.new_followers);
            string.getClass();
            qin qinVar3 = new qin(qinVar2, new p36(new ai((Object) vhiVar, (Object) new x36(103L, string), (Object) new nj5((byte) 6), (Object) x16.NewFollowersContactList, (byte) 6), (byte) 4), (byte) 0);
            ehn ehnVar3 = b0().l;
            f84 f84Var = new f84(new oi5((byte) 29), (byte) 28);
            ehnVar3.getClass();
            qin qinVar4 = new qin(new qin(ehnVar3, f84Var, (byte) 0), new f84(new n36(vhiVar, this, b2), (byte) 29), (byte) 0);
            ehn ehnVar4 = b0().l;
            f84 f84Var2 = new f84(new oi5((byte) 28), (byte) 27);
            ehnVar4.getClass();
            qin qinVar5 = new qin(ehnVar4, f84Var2, (byte) 0);
            String string2 = requireContext().getString(R.string.suggested_members);
            string2.getClass();
            x36 x36Var = new x36(100L, string2);
            f56 f56Var = this.g;
            if (f56Var == null) {
                Intrinsics.l("connectionsParentNavigator");
                throw null;
            }
            qin qinVar6 = new qin(qinVar5, new p36(new ai((Object) vhiVar, (Object) x36Var, (Object) new oy5(0, f56Var, f56.class, "navigateToFriendSuggestions", "navigateToFriendSuggestions()V", 0, (byte) 11), (Object) x16.SuggestionContactList, (byte) 6), (byte) 4), (byte) 0);
            ehn ehnVar5 = b0().l;
            p36 p36Var3 = new p36(new r36(b), (byte) 2);
            ehnVar5.getClass();
            qin qinVar7 = new qin(ehnVar5, p36Var3, (byte) 0);
            String string3 = requireContext().getString(R.string.people_you_may_know);
            string3.getClass();
            x36 x36Var2 = new x36(102L, string3);
            f56 f56Var2 = this.g;
            if (f56Var2 == null) {
                Intrinsics.l("connectionsParentNavigator");
                throw null;
            }
            qin qinVar8 = new qin(qinVar7, new p36(new ai((Object) vhiVar, (Object) x36Var2, (Object) new oy5(0, f56Var2, f56.class, "navigateToFriendsOnAllTrails", "navigateToFriendsOnAllTrails()V", 0, (byte) 9), (Object) x16.SyncedFriendsContactList, (byte) 6), (byte) 4), (byte) 0);
            ehn ehnVar6 = b0().l;
            p36 p36Var4 = new p36(new o36(vhiVar, (byte) 0), (byte) 0);
            ehnVar6.getClass();
            final byte b3 = 0;
            vnh vnhVarD1 = ln1.D0(qgn.j(new qgn[]{qinVar, qinVar3, qinVar4, qinVar6, qinVar8, new qin(ehnVar6, p36Var4, (byte) 0)}, new f84(new nb4((Object) cg20Var, (Object) cg20Var2, (byte) 17), (byte) 26), egd.b).w(tvu.e), "ConnectionsFragment", null, null, new Function1(this) { // from class: m36
                public final /* synthetic */ ConnectionsFragment c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    byte b4 = b3;
                    pl40 pl40Var2 = pl40Var;
                    ConnectionsFragment connectionsFragment = this.c;
                    switch (b4) {
                        case 0:
                            vs5 vs5Var = ConnectionsFragment.r;
                            connectionsFragment.a0().t.setRefreshing(false);
                            ((i5n) pl40Var2.c).k((List) obj4);
                            break;
                        default:
                            Boolean bool = (Boolean) obj4;
                            vs5 vs5Var2 = ConnectionsFragment.r;
                            if (bool.booleanValue()) {
                                ((wuk) connectionsFragment.m.getValue()).d.a.b(new w((byte) 22));
                                ko40 ko40Var = connectionsFragment.q;
                                if (ko40Var != null) {
                                    ((MenuItem) ko40Var.c).expandActionView();
                                }
                            }
                            ((mgl) pl40Var2.e).k(bool);
                            break;
                    }
                    return Unit.a;
                }
            }, 6);
            l8i viewLifecycleOwner6 = getViewLifecycleOwner();
            viewLifecycleOwner6.getClass();
            ut3.l0(vnhVarD1, viewLifecycleOwner6);
            u55 u55VarA0 = a0();
            u55VarA0.t.setOnRefreshListener(new e30((Object) this, (Object) u55VarA0, (byte) 10));
            a0().u.setSeverity(apw.Error);
        }
    }
}
