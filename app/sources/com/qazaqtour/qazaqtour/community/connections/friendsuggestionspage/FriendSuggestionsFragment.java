package com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import defpackage.b06;
import defpackage.ca6;
import defpackage.cx1;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.isg;
import defpackage.k8c;
import defpackage.l8i;
import defpackage.lb5;
import defpackage.ln1;
import defpackage.m1e;
import defpackage.myh;
import defpackage.n1e;
import defpackage.o85;
import defpackage.ot6;
import defpackage.qgn;
import defpackage.qin;
import defpackage.s7c;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.uxd;
import defpackage.vnh;
import defpackage.w7f;
import defpackage.wf0;
import defpackage.wic;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z13;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/connections/friendsuggestionspage/FriendSuggestionsFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FriendSuggestionsFragment extends BaseFragment {
    public el20 f;
    public wic g;
    public b06 h;
    public final g7 i;

    public FriendSuggestionsFragment() {
        s7c s7cVar = new s7c(this, (byte) 9);
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 18), (byte) 19));
        this.i = new g7(tos.a.b(n1e.class), new ot6(xvhVarA, (byte) 14), s7cVar, new ot6(xvhVarA, (byte) 15));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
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
        menuInflater.inflate(R.menu.empty_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = o85.u;
        o85 o85Var = (o85) z68.c(layoutInflater, R.layout.community_friend_suggestions_fragment, viewGroup, false);
        o85Var.getClass();
        Toolbar toolbar = o85Var.t;
        toolbar.getClass();
        toolbar.setTitle(getString(R.string.suggested_members));
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.setSupportActionBar(toolbar);
        }
        xb xbVarV = V();
        byte b = 1;
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(toolbar);
        w7f w7fVar = new w7f();
        o85Var.s.setAdapter(w7fVar);
        Object value = ((n1e) this.i.getValue()).e.getValue();
        value.getClass();
        vnh vnhVarD0 = ln1.D0(new qin((qgn) value, new k8c(new m1e((byte) 0), (byte) 17), (byte) 0).w(tvu.e), "FriendSuggestionsFragment", null, null, new uxd(w7fVar, this, b), 6);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner);
        View view = o85Var.d;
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
        wic wicVar = this.g;
        Continuation continuation = null;
        if (wicVar == null) {
            Intrinsics.l("feedAnalyticsLogger");
            throw null;
        }
        wicVar.a.b(new lb5(wf0.Feed));
        wicVar.b.c("suggestions_list_dwell_time", new cx1((Object) wicVar, continuation, (byte) 3));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        wic wicVar = this.g;
        if (wicVar == null) {
            Intrinsics.l("feedAnalyticsLogger");
            throw null;
        }
        wicVar.b.b("suggestions_list_dwell_time", true);
        super.onStop();
    }
}
