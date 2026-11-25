package com.alltrails.alltrails.ui.user.reviews;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.a5;
import defpackage.b8v;
import defpackage.dcs;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fgt;
import defpackage.g7;
import defpackage.gvv;
import defpackage.hqy;
import defpackage.isg;
import defpackage.isi;
import defpackage.j3t;
import defpackage.khl;
import defpackage.kst;
import defpackage.lqy;
import defpackage.myh;
import defpackage.rcr;
import defpackage.tmt;
import defpackage.tnt;
import defpackage.tos;
import defpackage.uc6;
import defpackage.uos;
import defpackage.w5u;
import defpackage.wvh;
import defpackage.xvh;
import defpackage.zn2;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/alltrails/alltrails/ui/user/reviews/ThirdPartyReviewsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lj3t;", "Lrcr;", "<init>", "()V", "w5u", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ThirdPartyReviewsFragment extends BaseFragment implements j3t, rcr {
    public el20 f;
    public tnt g;
    public wvh h;
    public final xvh i;
    public final g7 j;
    public final g7 k;
    public final zn2 l;
    public final zn2 m;
    public final zn2 n;
    public final zn2 o;
    public final xvh p;
    public final xvh q;
    public final xvh r;
    public final xvh s;
    public static final /* synthetic */ dgh[] u = {new khl(ThirdPartyReviewsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/ReviewsListBinding;", 0), new khl(ThirdPartyReviewsFragment.class, "adapter", "getAdapter()Lcom/alltrails/infra/legacy/groupie/GroupAdapter;", 0), new khl(ThirdPartyReviewsFragment.class, "ratingsBreakdownSection", "getRatingsBreakdownSection()Lcom/alltrails/infra/legacy/groupie/Section;", 0), new khl(ThirdPartyReviewsFragment.class, "pagedGroupItem", "getPagedGroupItem()Lcom/alltrails/groupiepaging/AbstractPagedGroupItem;", 0)};
    public static final w5u t = new w5u(5);
    public static final long v = UUID.randomUUID().getLeastSignificantBits();
    public static final long w = UUID.randomUUID().getLeastSignificantBits();

    public ThirdPartyReviewsFragment() {
        hqy hqyVar = new hqy(this, (byte) 0);
        f2i f2iVar = f2i.NONE;
        this.i = myh.a(f2iVar, hqyVar);
        hqy hqyVar2 = new hqy(this, (byte) 3);
        xvh xvhVarA = myh.a(f2iVar, new dcs((Object) new lqy(this, (byte) 0), (byte) 16));
        uos uosVar = tos.a;
        this.j = new g7(uosVar.b(fgt.class), new gvv(xvhVarA, (byte) 2), hqyVar2, new gvv(xvhVarA, (byte) 3));
        hqy hqyVar3 = new hqy(this, (byte) 4);
        xvh xvhVarA2 = myh.a(f2iVar, new dcs((Object) new lqy(this, (byte) 1), (byte) 17));
        this.k = new g7(uosVar.b(tmt.class), new gvv(xvhVarA2, (byte) 4), hqyVar3, new gvv(xvhVarA2, (byte) 5));
        myh.a(f2iVar, new hqy(this, (byte) 5));
        this.l = e78.h(this);
        this.m = e78.h(this);
        this.n = e78.h(this);
        this.o = e78.h(this);
        this.p = myh.a(f2iVar, new hqy(this, (byte) 6));
        this.q = myh.a(f2iVar, new hqy(this, (byte) 7));
        this.r = myh.a(f2iVar, new hqy(this, (byte) 8));
        this.s = myh.a(f2iVar, new hqy(this, (byte) 9));
    }

    @Override // defpackage.rcr
    public final void M() {
        RecyclerView recyclerView = ((kst) this.l.getValue(this, u[0])).b;
        recyclerView.post(new uc6(recyclerView, (byte) 2));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final b8v a0() {
        return (b8v) this.n.getValue(this, u[2]);
    }

    @Override // defpackage.rcr
    public final void b() {
        ((a5) this.o.getValue(this, u[3])).B();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        kst kstVarA = kst.a(layoutInflater, viewGroup);
        dgh[] dghVarArr = u;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.l;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = kstVarA;
        FrameLayout frameLayout = ((kst) zn2Var.getValue(this, dghVarArr[0])).a;
        frameLayout.getClass();
        return frameLayout;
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

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        isi.V(this, new hqy(this, (byte) 10));
    }

    @Override // defpackage.j3t
    public final void y() {
        q activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
