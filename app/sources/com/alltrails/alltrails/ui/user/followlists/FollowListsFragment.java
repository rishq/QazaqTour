package com.alltrails.alltrails.ui.user.followlists;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import androidx.viewpager2.widget.ViewPager2;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.user.followlists.FollowListsFragment;
import defpackage.ca6;
import defpackage.cod;
import defpackage.cpd;
import defpackage.dgh;
import defpackage.dod;
import defpackage.e6x;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.ga6;
import defpackage.god;
import defpackage.hm2;
import defpackage.i55;
import defpackage.iod;
import defpackage.isg;
import defpackage.j5y;
import defpackage.jod;
import defpackage.k530;
import defpackage.k8c;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ldr;
import defpackage.lfc;
import defpackage.myh;
import defpackage.ot6;
import defpackage.s7j;
import defpackage.se0;
import defpackage.sod;
import defpackage.tos;
import defpackage.uei;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.xb;
import defpackage.xpd;
import defpackage.xvh;
import defpackage.ypd;
import defpackage.z13;
import defpackage.z68;
import defpackage.zn2;
import defpackage.zz5;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/user/followlists/FollowListsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "ga6", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FollowListsFragment extends BaseFragment {
    public ldr f;
    public el20 g;
    public final g7 h;
    public final zn2 i;
    public final v2y j;
    public final v2y k;
    public final v2y l;
    public final v2y m;
    public boolean n;
    public static final /* synthetic */ dgh[] p = {new khl(FollowListsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FollowListsFragmentBinding;", 0)};
    public static final ga6 o = new ga6();

    public FollowListsFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: aod
            public final /* synthetic */ FollowListsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                iod iodVarValueOf;
                byte b2 = b;
                FollowListsFragment followListsFragment = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = followListsFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        ga6 ga6Var = FollowListsFragment.o;
                        Bundle arguments = followListsFragment.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("user remote id key"));
                        }
                        k530.f("no userRemoteId in args");
                        return null;
                    case 2:
                        ga6 ga6Var2 = FollowListsFragment.o;
                        Bundle arguments2 = followListsFragment.getArguments();
                        if (arguments2 != null && (string = arguments2.getString("starting page type key")) != null && (iodVarValueOf = iod.valueOf(string)) != null) {
                            return iodVarValueOf;
                        }
                        iod iodVar = iod.FOLLOWING;
                        y.c("FollowListsFragment", "starting page type arg is empty, defaulting to Following", true);
                        return iodVar;
                    case 3:
                        ga6 ga6Var3 = FollowListsFragment.o;
                        Bundle arguments3 = followListsFragment.getArguments();
                        if (arguments3 != null) {
                            return Boolean.valueOf(arguments3.getBoolean("FollowListsFragment.IsFirstPartyKey"));
                        }
                        k530.f("no isFirstParty boolean in args");
                        return null;
                    default:
                        ga6 ga6Var4 = FollowListsFragment.o;
                        return new jod(((Boolean) followListsFragment.l.getValue()).booleanValue(), (iod) followListsFragment.k.getValue());
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 16), (byte) 17));
        this.h = new g7(tos.a.b(cpd.class), new ot6(xvhVarA, (byte) 12), function0, new ot6(xvhVarA, HttpConstants.CR));
        this.i = e78.h(this);
        final byte b2 = 1;
        this.j = myh.b(new Function0(this) { // from class: aod
            public final /* synthetic */ FollowListsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                iod iodVarValueOf;
                byte b3 = b2;
                FollowListsFragment followListsFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = followListsFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        ga6 ga6Var = FollowListsFragment.o;
                        Bundle arguments = followListsFragment.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("user remote id key"));
                        }
                        k530.f("no userRemoteId in args");
                        return null;
                    case 2:
                        ga6 ga6Var2 = FollowListsFragment.o;
                        Bundle arguments2 = followListsFragment.getArguments();
                        if (arguments2 != null && (string = arguments2.getString("starting page type key")) != null && (iodVarValueOf = iod.valueOf(string)) != null) {
                            return iodVarValueOf;
                        }
                        iod iodVar = iod.FOLLOWING;
                        y.c("FollowListsFragment", "starting page type arg is empty, defaulting to Following", true);
                        return iodVar;
                    case 3:
                        ga6 ga6Var3 = FollowListsFragment.o;
                        Bundle arguments3 = followListsFragment.getArguments();
                        if (arguments3 != null) {
                            return Boolean.valueOf(arguments3.getBoolean("FollowListsFragment.IsFirstPartyKey"));
                        }
                        k530.f("no isFirstParty boolean in args");
                        return null;
                    default:
                        ga6 ga6Var4 = FollowListsFragment.o;
                        return new jod(((Boolean) followListsFragment.l.getValue()).booleanValue(), (iod) followListsFragment.k.getValue());
                }
            }
        });
        final byte b3 = 2;
        this.k = myh.b(new Function0(this) { // from class: aod
            public final /* synthetic */ FollowListsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                iod iodVarValueOf;
                byte b4 = b3;
                FollowListsFragment followListsFragment = this.c;
                switch (b4) {
                    case 0:
                        el20 el20Var = followListsFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        ga6 ga6Var = FollowListsFragment.o;
                        Bundle arguments = followListsFragment.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("user remote id key"));
                        }
                        k530.f("no userRemoteId in args");
                        return null;
                    case 2:
                        ga6 ga6Var2 = FollowListsFragment.o;
                        Bundle arguments2 = followListsFragment.getArguments();
                        if (arguments2 != null && (string = arguments2.getString("starting page type key")) != null && (iodVarValueOf = iod.valueOf(string)) != null) {
                            return iodVarValueOf;
                        }
                        iod iodVar = iod.FOLLOWING;
                        y.c("FollowListsFragment", "starting page type arg is empty, defaulting to Following", true);
                        return iodVar;
                    case 3:
                        ga6 ga6Var3 = FollowListsFragment.o;
                        Bundle arguments3 = followListsFragment.getArguments();
                        if (arguments3 != null) {
                            return Boolean.valueOf(arguments3.getBoolean("FollowListsFragment.IsFirstPartyKey"));
                        }
                        k530.f("no isFirstParty boolean in args");
                        return null;
                    default:
                        ga6 ga6Var4 = FollowListsFragment.o;
                        return new jod(((Boolean) followListsFragment.l.getValue()).booleanValue(), (iod) followListsFragment.k.getValue());
                }
            }
        });
        final byte b4 = 3;
        this.l = myh.b(new Function0(this) { // from class: aod
            public final /* synthetic */ FollowListsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                iod iodVarValueOf;
                byte b5 = b4;
                FollowListsFragment followListsFragment = this.c;
                switch (b5) {
                    case 0:
                        el20 el20Var = followListsFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        ga6 ga6Var = FollowListsFragment.o;
                        Bundle arguments = followListsFragment.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("user remote id key"));
                        }
                        k530.f("no userRemoteId in args");
                        return null;
                    case 2:
                        ga6 ga6Var2 = FollowListsFragment.o;
                        Bundle arguments2 = followListsFragment.getArguments();
                        if (arguments2 != null && (string = arguments2.getString("starting page type key")) != null && (iodVarValueOf = iod.valueOf(string)) != null) {
                            return iodVarValueOf;
                        }
                        iod iodVar = iod.FOLLOWING;
                        y.c("FollowListsFragment", "starting page type arg is empty, defaulting to Following", true);
                        return iodVar;
                    case 3:
                        ga6 ga6Var3 = FollowListsFragment.o;
                        Bundle arguments3 = followListsFragment.getArguments();
                        if (arguments3 != null) {
                            return Boolean.valueOf(arguments3.getBoolean("FollowListsFragment.IsFirstPartyKey"));
                        }
                        k530.f("no isFirstParty boolean in args");
                        return null;
                    default:
                        ga6 ga6Var4 = FollowListsFragment.o;
                        return new jod(((Boolean) followListsFragment.l.getValue()).booleanValue(), (iod) followListsFragment.k.getValue());
                }
            }
        });
        final byte b5 = 4;
        this.m = myh.b(new Function0(this) { // from class: aod
            public final /* synthetic */ FollowListsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                iod iodVarValueOf;
                byte b6 = b5;
                FollowListsFragment followListsFragment = this.c;
                switch (b6) {
                    case 0:
                        el20 el20Var = followListsFragment.g;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        ga6 ga6Var = FollowListsFragment.o;
                        Bundle arguments = followListsFragment.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("user remote id key"));
                        }
                        k530.f("no userRemoteId in args");
                        return null;
                    case 2:
                        ga6 ga6Var2 = FollowListsFragment.o;
                        Bundle arguments2 = followListsFragment.getArguments();
                        if (arguments2 != null && (string = arguments2.getString("starting page type key")) != null && (iodVarValueOf = iod.valueOf(string)) != null) {
                            return iodVarValueOf;
                        }
                        iod iodVar = iod.FOLLOWING;
                        y.c("FollowListsFragment", "starting page type arg is empty, defaulting to Following", true);
                        return iodVar;
                    case 3:
                        ga6 ga6Var3 = FollowListsFragment.o;
                        Bundle arguments3 = followListsFragment.getArguments();
                        if (arguments3 != null) {
                            return Boolean.valueOf(arguments3.getBoolean("FollowListsFragment.IsFirstPartyKey"));
                        }
                        k530.f("no isFirstParty boolean in args");
                        return null;
                    default:
                        ga6 ga6Var4 = FollowListsFragment.o;
                        return new jod(((Boolean) followListsFragment.l.getValue()).booleanValue(), (iod) followListsFragment.k.getValue());
                }
            }
        });
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final god a0() {
        return (god) this.i.getValue(this, p[0]);
    }

    public final jod b0() {
        return (jod) this.m.getValue();
    }

    public final long c0() {
        return ((Number) this.j.getValue()).longValue();
    }

    public final void d0(iod iodVar) {
        cpd cpdVar = (cpd) this.h.getValue();
        long jC0 = c0();
        hm2 hm2Var = cpdVar.f;
        zz5 zz5Var = cpdVar.g;
        iodVar.getClass();
        int i = sod.a[iodVar.ordinal()];
        if (i == 1) {
            zz5Var.b.b(new xpd(String.valueOf(jC0), hm2Var.k.r(jC0)));
        } else if (i == 2) {
            zz5Var.b.b(new ypd(String.valueOf(jC0), hm2Var.k.r(jC0)));
        } else if (i == 3) {
            zz5Var.getClass();
        } else {
            k530.a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        if (bundle != null) {
            this.n = bundle.getBoolean("FollowListsFragment.Key.WasInitialTabSet");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        menu.clear();
        menuInflater.inflate(R.menu.follow_lists_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = god.v;
        god godVar = (god) z68.c(layoutInflater, R.layout.follow_lists_fragment, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(godVar, viewLifecycleOwner);
        dgh dghVar = p[0];
        zn2 zn2Var = this.i;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = godVar;
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        se0 se0Var;
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            getParentFragmentManager().X();
            return true;
        }
        if (itemId != R.id.menu_community_connect) {
            return super.onOptionsItemSelected(menuItem);
        }
        cpd cpdVar = (cpd) this.h.getValue();
        iod iodVar = (iod) b0().b.get(a0().u.getCurrentItem());
        long jC0 = c0();
        iodVar.getClass();
        zz5 zz5Var = cpdVar.g;
        boolean zR = cpdVar.f.k.r(jC0);
        int i = sod.a[iodVar.ordinal()];
        if (i == 1) {
            se0Var = zR ? se0.FirstPartyProfileFollowers : se0.ThirdPartyProfileFollowers;
        } else if (i == 2) {
            se0Var = zR ? se0.FirstPartyProfileFollowing : se0.ThirdPartyProfileFollowing;
        } else {
            if (i != 3) {
                k530.a();
                return false;
            }
            se0Var = se0.ThirdPartyProfileFollowing;
        }
        zz5Var.getClass();
        se0Var.getClass();
        zz5Var.b.b(new i55(se0Var));
        ldr ldrVar = this.f;
        if (ldrVar != null) {
            ldrVar.d(false);
            return true;
        }
        Intrinsics.l("connectionsListNavigator");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("FollowListsFragment.Key.WasInitialTabSet", this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        cpd cpdVar = (cpd) this.h.getValue();
        long jC0 = c0();
        e6x e6xVar = cpdVar.j;
        Long lValueOf = Long.valueOf(jC0);
        e6xVar.getClass();
        e6xVar.m(null, lValueOf);
        Toolbar toolbar = a0().t;
        toolbar.getClass();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        vbh.B(viewLifecycleOwner.getLifecycle()).b(new lfc((Object) this, (Object) toolbar, (Continuation) (0 == true ? 1 : 0), (byte) 16));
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
        a0().u.setAdapter(new cod(this, getChildFragmentManager(), getLifecycle()));
        byte b = 0;
        new j5y(a0().s, a0().u, new k8c(this, (byte) 14), 0).a();
        a0().s.setTabIndicatorFullWidth(b0().b.d() <= 2);
        a0().s.a(new dod(this, b));
        if (this.n) {
            return;
        }
        this.n = true;
        ViewPager2 viewPager2 = a0().u;
        jod jodVarB0 = b0();
        Iterator it = jodVarB0.iterator();
        int i = 0;
        while (true) {
            uei ueiVar = (uei) it;
            if (!ueiVar.hasNext()) {
                i = -1;
                break;
            } else if (((iod) ueiVar.next()) == jodVarB0.c) {
                break;
            } else {
                i++;
            }
        }
        viewPager2.d(i, false);
        d0((iod) this.k.getValue());
    }
}
