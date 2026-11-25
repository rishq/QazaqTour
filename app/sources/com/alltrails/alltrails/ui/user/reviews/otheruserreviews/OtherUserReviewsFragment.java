package com.alltrails.alltrails.ui.user.reviews.otheruserreviews;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.a3k;
import defpackage.a5;
import defpackage.b8v;
import defpackage.cn40;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fgt;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gfi;
import defpackage.gsn;
import defpackage.hfi;
import defpackage.hm2;
import defpackage.hz0;
import defpackage.i9n;
import defpackage.isg;
import defpackage.ixd;
import defpackage.ixn;
import defpackage.j3t;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l3j;
import defpackage.l75;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.lyo;
import defpackage.m7i;
import defpackage.myh;
import defpackage.nco;
import defpackage.nn1;
import defpackage.oco;
import defpackage.oyo;
import defpackage.pjt;
import defpackage.rco;
import defpackage.s7j;
import defpackage.sco;
import defpackage.skd;
import defpackage.tmt;
import defpackage.tos;
import defpackage.umt;
import defpackage.un8;
import defpackage.unf;
import defpackage.uos;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vmt;
import defpackage.vtt;
import defpackage.w7f;
import defpackage.xb;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.yqi;
import defpackage.z13;
import defpackage.z68;
import defpackage.z85;
import defpackage.zn2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/user/reviews/otheruserreviews/OtherUserReviewsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lj3t;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OtherUserReviewsFragment extends BaseFragment implements j3t {
    public static final /* synthetic */ dgh[] u = {new khl(OtherUserReviewsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/ListContentWithCollapsingHeaderBinding;", 0), new khl(OtherUserReviewsFragment.class, "adapter", "getAdapter()Lcom/alltrails/infra/legacy/groupie/GroupAdapter;", 0), new khl(OtherUserReviewsFragment.class, "ratingsBreakdownSection", "getRatingsBreakdownSection()Lcom/alltrails/infra/legacy/groupie/Section;", 0), new khl(OtherUserReviewsFragment.class, "pagedGroupItem", "getPagedGroupItem()Lcom/alltrails/groupiepaging/AbstractPagedGroupItem;", 0)};
    public static final long v = UUID.randomUUID().getLeastSignificantBits();
    public static final long w = UUID.randomUUID().getLeastSignificantBits();
    public el20 f;
    public hm2 g;
    public hz0 h;
    public z85 i;
    public l75 j;
    public final g7 k;
    public final g7 l;
    public final v2y m;
    public final zn2 n;
    public final zn2 o;
    public final zn2 p;
    public final zn2 q;
    public final v2y r;
    public final v2y s;
    public final v2y t;

    public OtherUserReviewsFragment() {
        nco ncoVar = new nco(this, (byte) 2);
        sco scoVar = new sco(this, (byte) 0);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new dni(scoVar, (byte) 18));
        uos uosVar = tos.a;
        this.k = new g7(uosVar.b(fgt.class), new a3k(xvhVarA, (byte) 6), ncoVar, new a3k(xvhVarA, (byte) 7));
        nco ncoVar2 = new nco(this, (byte) 3);
        xvh xvhVarA2 = myh.a(f2iVar, new dni(new sco(this, (byte) 1), (byte) 19));
        this.l = new g7(uosVar.b(tmt.class), new a3k(xvhVarA2, (byte) 8), ncoVar2, new a3k(xvhVarA2, (byte) 9));
        this.m = myh.b(new nco(this, (byte) 4));
        this.n = e78.h(this);
        this.o = e78.h(this);
        this.p = e78.h(this);
        this.q = e78.h(this);
        this.r = myh.b(new nco(this, (byte) 5));
        this.s = myh.b(new nco(this, (byte) 6));
        this.t = myh.b(new nco(this, (byte) 7));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final gfi a0() {
        return (gfi) this.n.getValue(this, u[0]);
    }

    public final a5 b0() {
        return (a5) this.q.getValue(this, u[3]);
    }

    public final b8v c0() {
        return (b8v) this.p.getValue(this, u[2]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = gfi.z;
        gfi gfiVar = (gfi) z68.c(layoutInflater, R.layout.list_content_with_collapsing_header, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(gfiVar, viewLifecycleOwner);
        dgh dghVar = u[0];
        zn2 zn2Var = this.n;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = gfiVar;
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        y supportFragmentManager;
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return true;
        }
        supportFragmentManager.X();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.h;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        v2y v2yVar = this.m;
        String strValueOf = String.valueOf(((Number) v2yVar.getValue()).longValue());
        hm2 hm2Var = this.g;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        hz0Var.b(new vtt(strValueOf, hm2Var.k.r(((Number) v2yVar.getValue()).longValue())));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        MaterialToolbar materialToolbar = a0().w;
        materialToolbar.getClass();
        materialToolbar.setTitle(getString(R.string.user_reviews));
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.setSupportActionBar(materialToolbar);
        }
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(materialToolbar);
        w7f w7fVar = new w7f();
        zn2 zn2Var = this.o;
        dgh[] dghVarArr = u;
        dgh dghVar = dghVarArr[1];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = w7fVar;
        a0().s.setAdapter((w7f) this.o.getValue(this, dghVarArr[1]));
        b8v b8vVar = new b8v();
        zn2 zn2Var2 = this.p;
        dgh dghVar2 = dghVarArr[2];
        zn2Var2.getClass();
        dghVar2.getClass();
        zn2Var2.d = b8vVar;
        ((w7f) this.o.getValue(this, dghVarArr[1])).a(c0());
        i9n i9nVar = vmt.a;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        pjt pjtVar = pjt.EditViaProfile;
        tmt tmtVar = (tmt) this.l.getValue();
        pjtVar.getClass();
        umt umtVar = new umt(pjtVar, viewLifecycleOwner, tmtVar);
        gsn gsnVar = new gsn((byte) 7);
        m7i lifecycle = getViewLifecycleOwner().getLifecycle();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        Integer numValueOf = Integer.valueOf(R.dimen.space_16);
        l75 l75Var = this.j;
        if (l75Var == null) {
            Intrinsics.l("groupiePagingExceptionLoggerFactory");
            throw null;
        }
        lyo lyoVar = new lyo(lifecycle, i9nVar, umtVar, gsnVar, contextRequireContext, new skd(nn1.H(this), l75Var.a, l75Var.b, "OtherUserReviewsFragment"), numValueOf, numValueOf, 256);
        zn2 zn2Var3 = this.q;
        dgh dghVar3 = dghVarArr[3];
        zn2Var3.getClass();
        dghVar3.getClass();
        zn2Var3.d = lyoVar;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        oyo oyoVar = new oyo(viewLifecycleOwner2, b0(), new cn40(5, new ixn((byte) 2)), new oco(this, (byte) 0), null);
        l3j.J(b0().y(), new ixn((byte) 3)).e(getViewLifecycleOwner(), new ixd(new oco(this, (byte) 1), (byte) 3));
        ((w7f) this.o.getValue(this, dghVarArr[1])).a(oyoVar);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        un8 un8Var = new un8(viewLifecycleOwner3);
        g1s g1sVar = ((fgt) this.k.getValue()).c.d;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new unf(un8Var, k7iVar, (ycd) g1sVar, continuation, (Object) this, (byte) 24), 3);
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new rco(un8Var, k7iVar, ((tmt) this.l.getValue()).u, continuation, this, (byte) 0), 3);
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new rco(un8Var, k7iVar, ((tmt) this.l.getValue()).d.e, continuation, this, (byte) 1), 3);
        a0().u(true);
        hfi hfiVar = (hfi) a0();
        hfiVar.y = new yqi(new nco(this, (byte) 0));
        synchronized (hfiVar) {
            hfiVar.A |= 2;
        }
        hfiVar.m(46);
        hfiVar.p();
    }

    @Override // defpackage.j3t
    public final void y() {
        q activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
