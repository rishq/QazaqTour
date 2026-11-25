package com.alltrails.alltrails.community.feed.singlepost;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.community.service.feed.models.a;
import com.alltrails.alltrails.ui.BaseFragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.a64;
import defpackage.a930;
import defpackage.ae3;
import defpackage.alc;
import defpackage.aqu;
import defpackage.b350;
import defpackage.bb20;
import defpackage.bis;
import defpackage.blc;
import defpackage.ced;
import defpackage.cv9;
import defpackage.dew;
import defpackage.dgh;
import defpackage.djq;
import defpackage.e6x;
import defpackage.e78;
import defpackage.edq;
import defpackage.egc;
import defpackage.ene;
import defpackage.eyv;
import defpackage.f2i;
import defpackage.ftg;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gt;
import defpackage.hk20;
import defpackage.io6;
import defpackage.isg;
import defpackage.jew;
import defpackage.jq6;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.kx50;
import defpackage.kyi;
import defpackage.l35;
import defpackage.l8i;
import defpackage.la5;
import defpackage.ldw;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nnc;
import defpackage.o35;
import defpackage.odw;
import defpackage.oew;
import defpackage.ofw;
import defpackage.p45;
import defpackage.pdw;
import defpackage.pew;
import defpackage.qdw;
import defpackage.qyi;
import defpackage.qyu;
import defpackage.rdw;
import defpackage.s0o;
import defpackage.snx;
import defpackage.t23;
import defpackage.tos;
import defpackage.u;
import defpackage.u8h;
import defpackage.udw;
import defpackage.ukc;
import defpackage.un8;
import defpackage.uos;
import defpackage.uq50;
import defpackage.usu;
import defpackage.ut3;
import defpackage.uyd;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vdw;
import defpackage.vkc;
import defpackage.vu9;
import defpackage.vyd;
import defpackage.w7i;
import defpackage.wkc;
import defpackage.wu9;
import defpackage.wvh;
import defpackage.xb;
import defpackage.xg3;
import defpackage.xkc;
import defpackage.xvh;
import defpackage.y61;
import defpackage.ycd;
import defpackage.ykc;
import defpackage.z13;
import defpackage.z68;
import defpackage.zkc;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/alltrails/alltrails/community/feed/singlepost/SingleCommunityFeedPostFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lsnx;", "<init>", "()V", "ndw", "usu", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SingleCommunityFeedPostFragment extends BaseFragment implements snx {
    public static final long F;
    public final zn2 A;
    public final zn2 B;
    public boolean C;
    public aqu f;
    public final g7 g;
    public final g7 h;
    public wvh i;
    public b350 j;
    public s0o k;
    public gt l;
    public l35 m;
    public kx50 n;
    public io6 o;
    public io6 p;
    public ofw q;
    public nnc r;
    public a64 s;
    public ene t;
    public u8h u;
    public eyv v;
    public final v2y w;
    public final xvh x;
    public final v2y y;
    public final v2y z;
    public static final /* synthetic */ dgh[] E = {new khl(SingleCommunityFeedPostFragment.class, "binding", "getBinding()Lcom/alltrails/cmty/general/databinding/FragmentSingleCommunityPostBinding;", 0), new khl(SingleCommunityFeedPostFragment.class, "adapter", "getAdapter()Lcom/alltrails/alltrails/community/feed/singlepost/SingleCommunityFeedPostGroupAdapter;", 0)};
    public static final usu D = new usu((byte) 1);

    static {
        vu9 vu9Var = wu9.c;
        F = bb20.G0(2500, cv9.MILLISECONDS);
    }

    public SingleCommunityFeedPostFragment() {
        uos uosVar = tos.a;
        this.g = p45.z(this, uosVar.b(oew.class), new vdw(this, (byte) 0), new vdw(this, (byte) 1));
        this.h = p45.z(this, uosVar.b(la5.class), new vdw(this, (byte) 2), new vdw(this, (byte) 3));
        this.w = myh.b(new ldw(this, (byte) 2));
        this.x = myh.a(f2i.NONE, new ldw(this, (byte) 3));
        this.y = myh.b(new ldw(this, (byte) 4));
        this.z = myh.b(new ldw(this, (byte) 5));
        this.A = e78.h(this);
        this.B = e78.h(this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0() {
        if (c0().u.requestFocus()) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            systemService.getClass();
            ((InputMethodManager) systemService).showSoftInput(c0().u, 1);
        }
    }

    public final jew b0() {
        return (jew) this.B.getValue(this, E[1]);
    }

    public final uyd c0() {
        return (uyd) this.A.getValue(this, E[0]);
    }

    public final la5 d0() {
        return (la5) this.h.getValue();
    }

    public final dew e0() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("launch_config")) == null) {
            return null;
        }
        u8h u8hVar = this.u;
        if (u8hVar != null) {
            return (dew) u8hVar.b(jq6.i0(u8hVar.b, tos.a(dew.class)), string);
        }
        Intrinsics.l("json");
        throw null;
    }

    public final CommunityFeedConfiguration.Single f0() {
        Long lA = ((pew) g0().k.b.getValue()).a();
        long jLongValue = lA != null ? lA.longValue() : 0L;
        return new CommunityFeedConfiguration.Single(jLongValue, jLongValue == g0().f.k.p());
    }

    public final oew g0() {
        return (oew) this.g.getValue();
    }

    public final void h0(ae3 ae3Var) {
        oew oewVarG0 = g0();
        ae3Var.getClass();
        g1s g1sVar = oewVarG0.k;
        qyi kyiVar = ((pew) g1sVar.b.getValue()).a;
        a aVar = kyiVar instanceof kyi ? (a) ((kyi) kyiVar).a : null;
        if (aVar instanceof a.b) {
            a.b bVar = (a.b) aVar;
            blc feedItemData = bVar.getFeedItemData();
            if (feedItemData != null) {
                if (!(feedItemData instanceof alc)) {
                    if (feedItemData instanceof xkc) {
                        feedItemData = xkc.copy$default((xkc) feedItemData, null, null, ae3Var, null, null, null, null, null, null, 507, null);
                    } else if (feedItemData instanceof ukc) {
                        feedItemData = ukc.copy$default((ukc) feedItemData, null, null, ae3Var, null, null, null, null, null, null, null, null, null, 4091, null);
                    } else if (feedItemData instanceof vkc) {
                        feedItemData = vkc.copy$default((vkc) feedItemData, null, null, ae3Var, null, null, null, null, null, null, 507, null);
                    } else if (feedItemData instanceof wkc) {
                        feedItemData = wkc.copy$default((wkc) feedItemData, null, null, ae3Var, null, null, null, null, null, null, null, 1019, null);
                    } else if (feedItemData instanceof ykc) {
                        feedItemData = ykc.copy$default((ykc) feedItemData, null, null, ae3Var, null, null, null, null, null, 251, null);
                    } else if (feedItemData instanceof zkc) {
                        feedItemData = zkc.copy$default((zkc) feedItemData, null, null, ae3Var, null, null, null, null, null, null, 507, null);
                    }
                }
                kyiVar = new kyi(a.b.copy$default(bVar, null, feedItemData, 1, null));
            }
            k530.a();
            return;
        }
        e6x e6xVar = oewVarG0.j;
        ((pew) g1sVar.b.getValue()).getClass();
        kyiVar.getClass();
        pew pewVar = new pew(kyiVar);
        e6xVar.getClass();
        e6xVar.m(null, pewVar);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        this.C = bundle != null ? bundle.containsKey("has_set_initial_scroll_position") : false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = uyd.B;
        uyd uydVar = (uyd) z68.c(layoutInflater, R.layout.fragment_single_community_post, viewGroup, false);
        uydVar.getClass();
        dgh dghVar = E[0];
        zn2 zn2Var = this.A;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = uydVar;
        uyd uydVarC0 = c0();
        egc egcVar = new egc();
        TextInputLayout textInputLayout = uydVarC0.v;
        textInputLayout.getClass();
        if (!textInputLayout.isLaidOut() || textInputLayout.isLayoutRequested()) {
            textInputLayout.addOnLayoutChangeListener(new xg3(egcVar, uydVarC0));
        } else {
            egc.E(uydVarC0);
        }
        View view = c0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("has_set_initial_scroll_position", this.C);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        g1s g1sVar;
        view.getClass();
        q activity = getActivity();
        Continuation continuation = null;
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            Toolbar toolbar = c0().y;
            toolbar.getClass();
            z13Var.setSupportActionBar(toolbar);
        }
        xb xbVarV = V();
        byte b = 1;
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(c0().y);
        gt gtVar = this.l;
        if (gtVar == null) {
            Intrinsics.l("adapterFactory");
            throw null;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        uyd uydVarC0 = c0();
        odw odwVar = new odw(d0());
        pdw pdwVar = new pdw(this);
        byte b2 = 0;
        ldw ldwVar = new ldw(this, b2);
        ldw ldwVar2 = new ldw(this, b);
        long jP = g0().f.k.p();
        qdw qdwVar = new qdw(d0());
        Object obj = gtVar.a.get();
        obj.getClass();
        jew jewVar = new jew(contextRequireContext, uydVarC0, odwVar, pdwVar, ldwVar, ldwVar2, (o35) obj, jP, qdwVar);
        zn2 zn2Var = this.B;
        dgh dghVar = E[1];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = jewVar;
        uyd uydVarC1 = c0();
        uydVarC1.s(getViewLifecycleOwner());
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        w7i w7iVarB = vbh.B(getLifecycle());
        g1s g1sVar2 = d0().c.d;
        g1s g1sVar3 = g0().k;
        TextInputEditText textInputEditText = c0().u;
        textInputEditText.getClass();
        ftg ftgVar = new ftg(contextRequireContext2, w7iVarB, g1sVar2, g1sVar3, new ced(a930.p(new hk20(textInputEditText, continuation, b2)), new hk20(textInputEditText, continuation, b)));
        vyd vydVar = (vyd) uydVarC1;
        vydVar.z = ftgVar;
        synchronized (vydVar) {
            vydVar.C |= 16;
        }
        vydVar.m(9);
        vydVar.p();
        uydVarC1.v.setEndIconOnClickListener(new edq(this, (byte) 17));
        vyd vydVar2 = (vyd) c0();
        vydVar2.A = new bis(this, (byte) 24);
        synchronized (vydVar2) {
            vydVar2.C |= 32;
        }
        vydVar2.m(46);
        vydVar2.p();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        t23 t23VarG0 = ut3.g0(g0().k, d0().c.d, (ycd) this.w.getValue(), rdw.b);
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8Var, k7iVar, (ycd) t23VarG0, (Continuation) null, (Object) this, (byte) 19), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner2, viewLifecycleOwner2);
        ftg ftgVar2 = c0().z;
        if (ftgVar2 != null && (g1sVar = (g1s) ftgVar2.g) != null) {
            ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new udw(un8VarC, k7iVar, g1sVar, null, this, (byte) 1), 3);
        }
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new udw(un8Var, k7iVar, d0().p, null, this, (byte) 0), 3);
        Class<SingleCommunityFeedPostFragment> cls = SingleCommunityFeedPostFragment.class;
        int i = 4;
        uq50.O(new ced(d0().d.e, new y61(2, this, cls, "handleCommentsEvent", "handleCommentsEvent(Lcom/alltrails/alltrails/community/feed/singlepost/comments/CommunityPostCommentsViewModel$Event;)V", i, (byte) 20), (byte) 2), vbh.B(getLifecycle()));
        getViewLifecycleOwner().getClass();
        uq50.O(new ced(g0().c.e, new y61(2, this, cls, "handleSinglePostEvent", "handleSinglePostEvent(Lcom/alltrails/alltrails/community/feed/singlepost/SingleCommunityFeedPostViewModel$Event;)V", i, (byte) 21), (byte) 2), vbh.B(getLifecycle()));
        dew dewVarE0 = e0();
        if (dewVarE0 == null || !dewVarE0.b()) {
            return;
        }
        a0();
    }

    @Override // defpackage.snx
    public final void q(boolean z) {
        if (z) {
            b0().a(qyu.INSTANCE);
        } else {
            a0();
        }
    }
}
