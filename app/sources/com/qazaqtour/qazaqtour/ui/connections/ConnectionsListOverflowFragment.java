package com.qazaqtour.qazaqtour.ui.connections;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListOverflowFragment;
import defpackage.af0;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f46;
import defpackage.fv5;
import defpackage.g46;
import defpackage.g7;
import defpackage.hw;
import defpackage.hz0;
import defpackage.isg;
import defpackage.iw;
import defpackage.l8i;
import defpackage.myh;
import defpackage.o46;
import defpackage.pz0;
import defpackage.qf0;
import defpackage.rr4;
import defpackage.s7j;
import defpackage.tos;
import defpackage.u75;
import defpackage.uf0;
import defpackage.uic;
import defpackage.v2y;
import defpackage.vlc;
import defpackage.vvd;
import defpackage.wic;
import defpackage.xb;
import defpackage.xvh;
import defpackage.z13;
import defpackage.z68;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/connections/ConnectionsListOverflowFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectionsListOverflowFragment extends BaseFragment {
    public el20 f;
    public final g7 g;
    public final v2y h;
    public final v2y i;

    public ConnectionsListOverflowFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: n46
            public final /* synthetic */ ConnectionsListOverflowFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ConnectionsListOverflowFragment connectionsListOverflowFragment = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = connectionsListOverflowFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = connectionsListOverflowFragment.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("connections_list_overflow_title_key") : null;
                        Integer num = serializable instanceof Integer ? (Integer) serializable : null;
                        if (num != null) {
                            return Integer.valueOf(num.intValue());
                        }
                        k530.l("Required value was null.");
                        return null;
                    default:
                        Bundle arguments2 = connectionsListOverflowFragment.getArguments();
                        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("connections_list_config_key") : null;
                        g46 g46Var = serializable2 instanceof g46 ? (g46) serializable2 : null;
                        if (g46Var != null) {
                            return g46Var;
                        }
                        k530.l("Required value was null.");
                        return null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 27), (byte) 28));
        this.g = new g7(tos.a.b(o46.class), new iw(xvhVarA, (byte) 22), function0, new iw(xvhVarA, (byte) 23));
        final byte b2 = 1;
        this.h = myh.b(new Function0(this) { // from class: n46
            public final /* synthetic */ ConnectionsListOverflowFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ConnectionsListOverflowFragment connectionsListOverflowFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = connectionsListOverflowFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = connectionsListOverflowFragment.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("connections_list_overflow_title_key") : null;
                        Integer num = serializable instanceof Integer ? (Integer) serializable : null;
                        if (num != null) {
                            return Integer.valueOf(num.intValue());
                        }
                        k530.l("Required value was null.");
                        return null;
                    default:
                        Bundle arguments2 = connectionsListOverflowFragment.getArguments();
                        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("connections_list_config_key") : null;
                        g46 g46Var = serializable2 instanceof g46 ? (g46) serializable2 : null;
                        if (g46Var != null) {
                            return g46Var;
                        }
                        k530.l("Required value was null.");
                        return null;
                }
            }
        });
        final byte b3 = 2;
        this.i = myh.b(new Function0(this) { // from class: n46
            public final /* synthetic */ ConnectionsListOverflowFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ConnectionsListOverflowFragment connectionsListOverflowFragment = this.c;
                switch (b4) {
                    case 0:
                        el20 el20Var = connectionsListOverflowFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = connectionsListOverflowFragment.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("connections_list_overflow_title_key") : null;
                        Integer num = serializable instanceof Integer ? (Integer) serializable : null;
                        if (num != null) {
                            return Integer.valueOf(num.intValue());
                        }
                        k530.l("Required value was null.");
                        return null;
                    default:
                        Bundle arguments2 = connectionsListOverflowFragment.getArguments();
                        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("connections_list_config_key") : null;
                        g46 g46Var = serializable2 instanceof g46 ? (g46) serializable2 : null;
                        if (g46Var != null) {
                            return g46Var;
                        }
                        k530.l("Required value was null.");
                        return null;
                }
            }
        });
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
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = vvd.u;
        vvd vvdVar = (vvd) z68.c(layoutInflater, R.layout.fragment_connections_list_overflow, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(vvdVar, viewLifecycleOwner);
        Toolbar toolbar = vvdVar.t;
        toolbar.getClass();
        toolbar.setTitle(requireContext().getString(((Number) this.h.getValue()).intValue()));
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
        if (getChildFragmentManager().F("ConnectionsListFragment") == null) {
            y childFragmentManager = getChildFragmentManager();
            a aVarD = rr4.d(childFragmentManager, childFragmentManager);
            int id = vvdVar.s.getId();
            fv5 fv5Var = ConnectionsListFragment.o;
            g46 g46Var = (g46) this.i.getValue();
            fv5Var.getClass();
            aVarD.j(id, fv5.d(g46Var), "ConnectionsListFragment", 1);
            aVarD.g();
        }
        View view = vvdVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        q activity;
        y supportFragmentManager;
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332 || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return true;
        }
        supportFragmentManager.X();
        return true;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        o46 o46Var = (o46) this.g.getValue();
        g46 g46Var = (g46) this.i.getValue();
        g46Var.getClass();
        if (g46Var instanceof f46) {
            o46Var.c.b.b("reaction_list_time", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        o46 o46Var = (o46) this.g.getValue();
        g46 g46Var = (g46) this.i.getValue();
        g46Var.getClass();
        if (g46Var instanceof f46) {
            wic wicVar = o46Var.c;
            pz0 pz0Var = ((f46) g46Var).c;
            uf0 uf0Var = uf0.Like;
            wicVar.getClass();
            uf0Var.getClass();
            vlc.a.C0099a c0099aA = wicVar.f.a();
            hz0 hz0Var = wicVar.a;
            long j = pz0Var.d;
            long j2 = pz0Var.f;
            long j3 = pz0Var.e;
            String str = pz0Var.c;
            qf0 qf0Var = pz0Var.j;
            boolean z = pz0Var.g;
            af0 af0Var = pz0Var.l;
            long j4 = pz0Var.m;
            long j5 = pz0Var.i;
            String name = c0099aA != null ? c0099aA.getName() : null;
            hz0Var.b(new u75(af0Var, j, name, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j5), str, qf0Var, Long.valueOf(j4), Boolean.valueOf(z), uf0Var));
            wicVar.b.c("reaction_list_time", new uic(wicVar, pz0Var, null));
        }
    }
}
