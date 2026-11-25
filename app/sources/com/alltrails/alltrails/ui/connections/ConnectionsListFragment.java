package com.alltrails.alltrails.ui.connections;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import defpackage.a90;
import defpackage.a930;
import defpackage.b06;
import defpackage.b56;
import defpackage.bp5;
import defpackage.cn1;
import defpackage.cn40;
import defpackage.d46;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eig;
import defpackage.el20;
import defpackage.eto;
import defpackage.f2i;
import defpackage.ft4;
import defpackage.fv5;
import defpackage.g46;
import defpackage.g7;
import defpackage.gb1;
import defpackage.hw;
import defpackage.hz0;
import defpackage.i46;
import defpackage.i710;
import defpackage.i9n;
import defpackage.isg;
import defpackage.iw;
import defpackage.jv1;
import defpackage.k530;
import defpackage.khl;
import defpackage.l75;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.lyo;
import defpackage.m7i;
import defpackage.mwr;
import defpackage.myh;
import defpackage.nb4;
import defpackage.nhn;
import defpackage.njs;
import defpackage.nn1;
import defpackage.nw4;
import defpackage.o0p;
import defpackage.oyo;
import defpackage.p36;
import defpackage.qi5;
import defpackage.qin;
import defpackage.r36;
import defpackage.r9j;
import defpackage.skd;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.v06;
import defpackage.v2y;
import defpackage.vnh;
import defpackage.w;
import defpackage.w06;
import defpackage.w7f;
import defpackage.wic;
import defpackage.wvh;
import defpackage.x06;
import defpackage.x46;
import defpackage.xnd;
import defpackage.xvh;
import defpackage.y06;
import defpackage.y46;
import defpackage.ynd;
import defpackage.yqi;
import defpackage.z64;
import defpackage.z68;
import defpackage.zn2;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/connections/ConnectionsListFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "fv5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectionsListFragment extends BaseFragment {
    public el20 f;
    public hz0 g;
    public wic h;
    public wvh i;
    public b06 j;
    public l75 k;
    public final g7 l;
    public final zn2 m;
    public final v2y n;
    public static final /* synthetic */ dgh[] p = {new khl(ConnectionsListFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FollowListFragmentBinding;", 0)};
    public static final fv5 o = new fv5();

    public ConnectionsListFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: j46
            public final /* synthetic */ ConnectionsListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Serializable serializable;
                byte b2 = b;
                ConnectionsListFragment connectionsListFragment = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = connectionsListFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        fv5 fv5Var = ConnectionsListFragment.o;
                        Bundle arguments = connectionsListFragment.getArguments();
                        if (arguments != null && (serializable = arguments.getSerializable("connection list config")) != null) {
                            return (g46) serializable;
                        }
                        k530.m("Connections list config couldn't be serialized, please investigate!");
                        return null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 25), (byte) 26));
        this.l = new g7(tos.a.b(b56.class), new iw(xvhVarA, (byte) 20), function0, new iw(xvhVarA, (byte) 21));
        this.m = e78.h(this);
        final byte b2 = 1;
        this.n = myh.b(new Function0(this) { // from class: j46
            public final /* synthetic */ ConnectionsListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Serializable serializable;
                byte b3 = b2;
                ConnectionsListFragment connectionsListFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = connectionsListFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        fv5 fv5Var = ConnectionsListFragment.o;
                        Bundle arguments = connectionsListFragment.getArguments();
                        if (arguments != null && (serializable = arguments.getSerializable("connection list config")) != null) {
                            return (g46) serializable;
                        }
                        k530.m("Connections list config couldn't be serialized, please investigate!");
                        return null;
                }
            }
        });
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final xnd a0() {
        return (xnd) this.m.getValue(this, p[0]);
    }

    public final g46 b0() {
        return (g46) this.n.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v06 v06Var;
        Integer numValueOf = Integer.valueOf(R.dimen.space_16);
        layoutInflater.getClass();
        int i = xnd.v;
        byte b = 0;
        xnd xndVar = (xnd) z68.c(layoutInflater, R.layout.follow_list_fragment, viewGroup, false);
        xndVar.getClass();
        zn2 zn2Var = this.m;
        dgh dghVar = p[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = xndVar;
        m7i lifecycle = getViewLifecycleOwner().getLifecycle();
        i9n i9nVar = y46.b;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        jv1 jv1Var = new jv1(2, (b56) this.l.getValue(), b56.class, "executeSuggestionConnectionUpdate", "executeSuggestionConnectionUpdate(Lcom/alltrails/alltrails/community/connections/model/ConnectionActionDetails;Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", 0, HttpConstants.CR);
        ft4 ft4Var = new ft4(1, this, ConnectionsListFragment.class, "onUserClicked", "onUserClicked(J)V", 0, (byte) 14);
        wic wicVar = this.h;
        if (wicVar == null) {
            Intrinsics.l("feedAnalyticsLogger");
            throw null;
        }
        b06 b06Var = this.j;
        if (b06Var == null) {
            Intrinsics.l("analyticsResourcesFactory");
            throw null;
        }
        x46 x46Var = new x46(contextRequireContext, b0() instanceof d46, jv1Var, ft4Var, viewLifecycleOwner, wicVar, b06Var.a(b0().a()));
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        l75 l75Var = this.k;
        if (l75Var == null) {
            Intrinsics.l("groupiePagingExceptionLoggerFactory");
            throw null;
        }
        lyo lyoVar = new lyo(lifecycle, i9nVar, x46Var, new qi5((byte) 25), contextRequireContext2, new skd(nn1.H(this), l75Var.a, l75Var.b, "ConnectionsListFragment"), numValueOf, numValueOf, 256);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        oyo oyoVar = new oyo(viewLifecycleOwner2, lyoVar, new cn40(10, new r36((byte) 3)), new nb4((Object) this, (Object) lyoVar, (byte) 18), Float.valueOf(requireContext().getResources().getDimension(R.dimen.space_16)));
        RecyclerView recyclerView = a0().s;
        w7f w7fVar = new w7f();
        w7fVar.a(oyoVar);
        w7fVar.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
        recyclerView.setAdapter(w7fVar);
        vnh vnhVarD0 = ln1.D0(new nhn(((b56) this.l.getValue()).k, (byte) 1).w(tvu.e), "ConnectionsListFragment", null, null, new i46(oyoVar, b), 6);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner3);
        ynd yndVar = (ynd) a0();
        yndVar.u = new yqi(new bp5((Object) lyoVar, (Object) this, (byte) 5));
        synchronized (yndVar) {
            yndVar.w |= 1;
        }
        yndVar.m(46);
        yndVar.p();
        Object obj = b0() instanceof d46 ? y06.a : x06.b;
        if (obj != null) {
            if (obj instanceof w06) {
                l8i viewLifecycleOwner4 = getViewLifecycleOwner();
                viewLifecycleOwner4.getClass();
                v06Var = new v06((w06) obj, viewLifecycleOwner4);
            } else if (obj instanceof x06) {
                v06Var = null;
            }
            if (v06Var != null) {
                lyoVar.w(v06Var);
            }
            View view = a0().d;
            view.getClass();
            return view;
        }
        k530.a();
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        b56 b56Var = (b56) this.l.getValue();
        g46 g46VarB0 = b0();
        g46VarB0.getClass();
        i710 i710Var = b56Var.h;
        eig eigVar = new eig(g46VarB0 instanceof d46, (byte) 3);
        o0p o0pVar = y46.a;
        bp5 bp5Var = new bp5((Object) b56Var, (Object) g46VarB0, (byte) 6);
        o0pVar.getClass();
        byte b = 7;
        b56Var.j.a(ln1.D0(new qin(new qin(ln1.I(cn1.j(r9j.J(i710Var, eigVar, new a90(nw4.r(new eto(new gb1(bp5Var, null, b), o0pVar, null).e, a930.G(b56Var)), (byte) 2)), a930.G(b56Var).b), mwr.Q(b56Var.c.h()).E(b56Var.e)), new p36(new r36((byte) 4), b), (byte) 0), new p36(new z64(g46VarB0, HttpConstants.CR), (byte) 8), (byte) 0).w(b56Var.d), "FollowingListViewModel", null, null, new z64(b56Var, (byte) 14), 6));
        View view = getView();
        if (view != null) {
            view.requestLayout();
        }
        if (b0() instanceof d46) {
            hz0 hz0Var = this.g;
            if (hz0Var != null) {
                hz0Var.b(new w((byte) 20));
            } else {
                Intrinsics.l("analyticsLogger");
                throw null;
            }
        }
    }
}
