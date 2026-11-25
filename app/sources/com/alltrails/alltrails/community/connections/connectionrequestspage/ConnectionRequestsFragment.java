package com.alltrails.alltrails.community.connections.connectionrequestspage;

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
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.b06;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f84;
import defpackage.g7;
import defpackage.hw;
import defpackage.in3;
import defpackage.isg;
import defpackage.iw;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nb4;
import defpackage.o85;
import defpackage.oi5;
import defpackage.q26;
import defpackage.qgn;
import defpackage.qin;
import defpackage.s7j;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.vnh;
import defpackage.w7f;
import defpackage.wic;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z13;
import defpackage.z68;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/community/connections/connectionrequestspage/ConnectionRequestsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectionRequestsFragment extends BaseFragment {
    public el20 f;
    public wic g;
    public b06 h;
    public final g7 i;

    public ConnectionRequestsFragment() {
        in3 in3Var = new in3(this, (byte) 21);
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 20), (byte) 21));
        this.i = new g7(tos.a.b(q26.class), new iw(xvhVarA, (byte) 12), in3Var, new iw(xvhVarA, HttpConstants.CR));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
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
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(o85Var, viewLifecycleOwner);
        Toolbar toolbar = o85Var.t;
        toolbar.getClass();
        toolbar.setTitle(getString(R.string.follower_requests));
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.setSupportActionBar(toolbar);
        }
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(toolbar);
        w7f w7fVar = new w7f();
        o85Var.s.setAdapter(w7fVar);
        Object value = ((q26) this.i.getValue()).e.getValue();
        value.getClass();
        vnh vnhVarD0 = ln1.D0(new qin((qgn) value, new f84(new oi5((byte) 19), (byte) 14), (byte) 0).w(tvu.e), "ConnectionRequestsFragment", null, null, new nb4((Object) w7fVar, (Object) this, (byte) 16), 6);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner2);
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
}
