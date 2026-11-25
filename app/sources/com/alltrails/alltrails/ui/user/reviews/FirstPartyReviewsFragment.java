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
import defpackage.b5d;
import defpackage.bwc;
import defpackage.ca6;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.hnt;
import defpackage.isg;
import defpackage.isi;
import defpackage.khl;
import defpackage.kst;
import defpackage.myh;
import defpackage.ot6;
import defpackage.rcr;
import defpackage.rhv;
import defpackage.tos;
import defpackage.uc6;
import defpackage.uos;
import defpackage.wvh;
import defpackage.xvh;
import defpackage.z4d;
import defpackage.zn2;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/user/reviews/FirstPartyReviewsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lrcr;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FirstPartyReviewsFragment extends BaseFragment implements rcr {
    public static final /* synthetic */ dgh[] o = {new khl(FirstPartyReviewsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/ReviewsListBinding;", 0)};
    public el20 f;
    public wvh g;
    public final xvh h;
    public final g7 i;
    public final g7 j;
    public final long k;
    public final zn2 l;
    public final xvh m;
    public final xvh n;

    public FirstPartyReviewsFragment() {
        z4d z4dVar = new z4d(this, (byte) 0);
        f2i f2iVar = f2i.NONE;
        this.h = myh.a(f2iVar, z4dVar);
        z4d z4dVar2 = new z4d(this, (byte) 1);
        xvh xvhVarA = myh.a(f2iVar, new ca6(new b5d(this, (byte) 0), (byte) 14));
        uos uosVar = tos.a;
        this.i = new g7(uosVar.b(rhv.class), new ot6(xvhVarA, (byte) 8), z4dVar2, new ot6(xvhVarA, (byte) 9));
        z4d z4dVar3 = new z4d(this, (byte) 2);
        xvh xvhVarA2 = myh.a(f2iVar, new ca6(new b5d(this, (byte) 1), (byte) 15));
        this.j = new g7(uosVar.b(hnt.class), new ot6(xvhVarA2, (byte) 10), z4dVar3, new ot6(xvhVarA2, (byte) 11));
        this.k = UUID.randomUUID().getLeastSignificantBits();
        this.l = e78.h(this);
        this.m = myh.a(f2iVar, new bwc((byte) 5));
        this.n = myh.a(f2iVar, new z4d(this, (byte) 3));
    }

    @Override // defpackage.rcr
    public final void M() {
        RecyclerView recyclerView = a0().b;
        recyclerView.post(new uc6(recyclerView, (byte) 1));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final kst a0() {
        return (kst) this.l.getValue(this, o[0]);
    }

    @Override // defpackage.rcr
    public final void b() {
        ((rhv) this.i.getValue()).g.b();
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
        kst kstVarA = kst.a(layoutInflater, viewGroup);
        dgh dghVar = o[0];
        zn2 zn2Var = this.l;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = kstVarA;
        FrameLayout frameLayout = a0().a;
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
        isi.V(this, new z4d(this, (byte) 4));
    }
}
