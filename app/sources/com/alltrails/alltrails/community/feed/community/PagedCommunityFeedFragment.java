package com.alltrails.alltrails.community.feed.community;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.e;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.alltrails.community.feed.community.PagedCommunityFeedFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.a16;
import defpackage.a5j;
import defpackage.af0;
import defpackage.aqu;
import defpackage.ayo;
import defpackage.b01;
import defpackage.b350;
import defpackage.byo;
import defpackage.c55;
import defpackage.cdo;
import defpackage.dgh;
import defpackage.e6x;
import defpackage.e78;
import defpackage.eig;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.h65;
import defpackage.ihm;
import defpackage.isg;
import defpackage.j4y;
import defpackage.jkc;
import defpackage.k530;
import defpackage.khl;
import defpackage.kyo;
import defpackage.l85;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.lnc;
import defpackage.m85;
import defpackage.mnc;
import defpackage.myh;
import defpackage.n75;
import defpackage.nn1;
import defpackage.nqw;
import defpackage.oe0;
import defpackage.p45;
import defpackage.r65;
import defpackage.rhm;
import defpackage.s7j;
import defpackage.sdi;
import defpackage.sic;
import defpackage.sju;
import defpackage.tos;
import defpackage.u;
import defpackage.uos;
import defpackage.v23;
import defpackage.v2y;
import defpackage.vs5;
import defpackage.vxo;
import defpackage.w7;
import defpackage.we0;
import defpackage.wg3;
import defpackage.wic;
import defpackage.wvh;
import defpackage.wxd;
import defpackage.wz5;
import defpackage.x93;
import defpackage.xvh;
import defpackage.xz5;
import defpackage.y9a;
import defpackage.yjc;
import defpackage.yqh;
import defpackage.yz0;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/community/feed/community/PagedCommunityFeedFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "", "Lyjc;", "Ljkc;", "<init>", "()V", "vs5", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PagedCommunityFeedFragment extends BaseFragment implements yjc, jkc {
    public aqu f;
    public el20 g;
    public mnc h;
    public b350 i;
    public h65 j;
    public lnc k;
    public r65 l;
    public sju m;
    public ihm n;
    public wvh o;
    public final xvh p;
    public wvh q;
    public a5j r;
    public final g7 s;
    public final g7 t;
    public final zn2 u;
    public boolean v;
    public Parcelable w;
    public final v2y x;
    public final eig y;
    public n75 z;
    public static final /* synthetic */ dgh[] B = {new khl(PagedCommunityFeedFragment.class, "binding", "getBinding()Lcom/alltrails/cmty/general/databinding/FragmentPagedCommunityFeedBinding;", 0)};
    public static final vs5 A = new vs5();

    public PagedCommunityFeedFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: uxo
            public final /* synthetic */ PagedCommunityFeedFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                PagedCommunityFeedFragment pagedCommunityFeedFragment = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = pagedCommunityFeedFragment.o;
                        if (wvhVar != null) {
                            return (yqh) wvhVar.get();
                        }
                        Intrinsics.l("lazyConnectFlowLauncher");
                        throw null;
                    case 1:
                        wvh wvhVar2 = pagedCommunityFeedFragment.q;
                        if (wvhVar2 != null) {
                            return (akc) wvhVar2.get();
                        }
                        Intrinsics.l("lazyConnectionsIntegrationSuccessListener");
                        throw null;
                    case 2:
                        el20 el20Var = pagedCommunityFeedFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        vs5 vs5Var = PagedCommunityFeedFragment.A;
                        return ta20.A(pagedCommunityFeedFragment);
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.p = myh.a(f2iVar, function0);
        final byte b2 = 1;
        myh.a(f2iVar, new Function0(this) { // from class: uxo
            public final /* synthetic */ PagedCommunityFeedFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                PagedCommunityFeedFragment pagedCommunityFeedFragment = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = pagedCommunityFeedFragment.o;
                        if (wvhVar != null) {
                            return (yqh) wvhVar.get();
                        }
                        Intrinsics.l("lazyConnectFlowLauncher");
                        throw null;
                    case 1:
                        wvh wvhVar2 = pagedCommunityFeedFragment.q;
                        if (wvhVar2 != null) {
                            return (akc) wvhVar2.get();
                        }
                        Intrinsics.l("lazyConnectionsIntegrationSuccessListener");
                        throw null;
                    case 2:
                        el20 el20Var = pagedCommunityFeedFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        vs5 vs5Var = PagedCommunityFeedFragment.A;
                        return ta20.A(pagedCommunityFeedFragment);
                }
            }
        });
        uos uosVar = tos.a;
        this.s = p45.z(this, uosVar.b(l85.class), new byo(this, (byte) 0), new byo(this, (byte) 1));
        final byte b3 = 2;
        this.t = new g7(uosVar.b(c55.class), new ayo(this, b), new Function0(this) { // from class: uxo
            public final /* synthetic */ PagedCommunityFeedFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                PagedCommunityFeedFragment pagedCommunityFeedFragment = this.c;
                switch (b4) {
                    case 0:
                        wvh wvhVar = pagedCommunityFeedFragment.o;
                        if (wvhVar != null) {
                            return (yqh) wvhVar.get();
                        }
                        Intrinsics.l("lazyConnectFlowLauncher");
                        throw null;
                    case 1:
                        wvh wvhVar2 = pagedCommunityFeedFragment.q;
                        if (wvhVar2 != null) {
                            return (akc) wvhVar2.get();
                        }
                        Intrinsics.l("lazyConnectionsIntegrationSuccessListener");
                        throw null;
                    case 2:
                        el20 el20Var = pagedCommunityFeedFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        vs5 vs5Var = PagedCommunityFeedFragment.A;
                        return ta20.A(pagedCommunityFeedFragment);
                }
            }
        }, new ayo(this, b2));
        this.u = e78.h(this);
        final byte b4 = 3;
        this.x = myh.b(new Function0(this) { // from class: uxo
            public final /* synthetic */ PagedCommunityFeedFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                PagedCommunityFeedFragment pagedCommunityFeedFragment = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = pagedCommunityFeedFragment.o;
                        if (wvhVar != null) {
                            return (yqh) wvhVar.get();
                        }
                        Intrinsics.l("lazyConnectFlowLauncher");
                        throw null;
                    case 1:
                        wvh wvhVar2 = pagedCommunityFeedFragment.q;
                        if (wvhVar2 != null) {
                            return (akc) wvhVar2.get();
                        }
                        Intrinsics.l("lazyConnectionsIntegrationSuccessListener");
                        throw null;
                    case 2:
                        el20 el20Var = pagedCommunityFeedFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        vs5 vs5Var = PagedCommunityFeedFragment.A;
                        return ta20.A(pagedCommunityFeedFragment);
                }
            }
        });
        this.y = new eig((byte) 4, false);
    }

    @Override // defpackage.yjc
    public final void F(long j) {
        a16.Companion.getClass();
        for (a16 a16Var : a16.values()) {
            if (a16Var.getId() == j) {
                int i = vxo.a[a16Var.ordinal()];
                xvh xvhVar = this.p;
                if (i == 1) {
                    Object value = xvhVar.getValue();
                    value.getClass();
                    ((yqh) value).a(new ConnectionIntegrationsFragmentConfig.Contacts(we0.SuggestedMembersCarousel, null));
                    return;
                } else if (i != 2) {
                    if (i == 3) {
                        return;
                    }
                    k530.a();
                    return;
                } else {
                    Object value2 = xvhVar.getValue();
                    value2.getClass();
                    ((yqh) value2).a(new ConnectionIntegrationsFragmentConfig.Facebook(we0.SuggestedMembersCarousel, null));
                    return;
                }
            }
        }
        wg3.r("Array contains no element matching the predicate.");
    }

    @Override // defpackage.yjc
    public final void K(wz5 wz5Var) {
        l85 l85VarC0 = c0();
        cdo cdoVar = l85VarC0.h;
        long j = wz5Var.a;
        sdi sdiVar = wz5Var.b;
        cdo.c(cdoVar, j, sdiVar);
        l85VarC0.e.a(new xz5(sdiVar.getRel(), oe0.SuggestedMembersFeedCarousel, null, Integer.valueOf(wz5Var.d), wz5Var.a, wz5Var.e, 4));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final wxd a0() {
        return (wxd) this.u.getValue(this, B[0]);
    }

    public final mnc b0() {
        mnc mncVar = this.h;
        if (mncVar != null) {
            return mncVar;
        }
        Intrinsics.l("feedResources");
        throw null;
    }

    public final l85 c0() {
        return (l85) this.s.getValue();
    }

    public final void d0(kyo kyoVar) {
        b350 b350Var = this.i;
        if (b350Var == null) {
            Intrinsics.l("feedParsingResourcesProvider");
            throw null;
        }
        ((x93) b350Var.o).g(Boolean.TRUE);
        kyoVar.B();
        ((e6x) c0().q.c).l(y9a.b);
        a0().t.m0(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = wxd.w;
        wxd wxdVar = (wxd) z68.c(layoutInflater, R.layout.fragment_paged_community_feed, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(wxdVar, viewLifecycleOwner);
        dgh dghVar = B[0];
        zn2 zn2Var = this.u;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = wxdVar;
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        e layoutManager = a0().t.getLayoutManager();
        this.w = layoutManager != null ? layoutManager.o0() : null;
        b01 b01Var = b0().i.b;
        ln1.f0(b01Var.a, b01Var.b, null, new yz0(b01Var, (Continuation) null, b01Var), 2);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        wic wicVar = b0().i;
        af0 af0Var = b0().p;
        wicVar.getClass();
        af0Var.getClass();
        wicVar.a.b(new m85((byte) 0));
        wicVar.b.c("community_feed_dwell_time", new sic(wicVar, af0Var, null));
        q activity = getActivity();
        v23 v23Var = activity instanceof v23 ? (v23) activity : null;
        if (v23Var != null) {
            v23Var.U(true);
        }
        j4y j4yVar = ((c55) this.t.getValue()).e;
        ((nqw) j4yVar.b).setValue(Boolean.valueOf(a0().t.computeVerticalScrollOffset() == 0));
        ((nqw) j4yVar.c).setValue(Boolean.FALSE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("PagedCommunityFeedFragment.Key.WasInitialConfigSet", this.v);
        Parcelable parcelable = this.w;
        if (parcelable != null) {
            bundle.putParcelable("PagedCommunityFeedFragment.Key.LayoutManagerState", parcelable);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        b0().i.b.b("community_feed_dwell_time", true);
        super.onStop();
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Parcelable parcelableL;
        view.getClass();
        this.v = bundle != null ? bundle.getBoolean("PagedCommunityFeedFragment.Key.WasInitialConfigSet") : this.v;
        if (bundle == null || (parcelableL = w7.l(bundle, "PagedCommunityFeedFragment.Key.LayoutManagerState", Parcelable.class)) == null) {
            parcelableL = this.w;
        }
        this.w = parcelableL;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        nn1.H(this).a(new rhm(this, u.c(viewLifecycleOwner, viewLifecycleOwner), null, (byte) 21));
    }
}
