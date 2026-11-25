package com.alltrails.invalid.localmunity.notifications;

import android.content.Context;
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
import defpackage.a3k;
import defpackage.aaa;
import defpackage.bdn;
import defpackage.cdn;
import defpackage.ced;
import defpackage.ddn;
import defpackage.dni;
import defpackage.doy;
import defpackage.e6x;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fdn;
import defpackage.g1s;
import defpackage.g7;
import defpackage.hdn;
import defpackage.hn3;
import defpackage.hr10;
import defpackage.i9n;
import defpackage.idn;
import defpackage.isg;
import defpackage.jcn;
import defpackage.k7i;
import defpackage.kcn;
import defpackage.kyo;
import defpackage.l75;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m7i;
import defpackage.mu5;
import defpackage.myh;
import defpackage.njs;
import defpackage.nn1;
import defpackage.nu5;
import defpackage.oo3;
import defpackage.oyo;
import defpackage.p9q;
import defpackage.pw9;
import defpackage.qig;
import defpackage.rcn;
import defpackage.rhm;
import defpackage.rxd;
import defpackage.s2n;
import defpackage.skd;
import defpackage.sxd;
import defpackage.t4x;
import defpackage.tcn;
import defpackage.te;
import defpackage.tos;
import defpackage.tuc;
import defpackage.u;
import defpackage.un8;
import defpackage.unf;
import defpackage.uq50;
import defpackage.v8n;
import defpackage.vbh;
import defpackage.w7f;
import defpackage.w7i;
import defpackage.wdj;
import defpackage.x8n;
import defpackage.xb;
import defpackage.xme;
import defpackage.xvh;
import defpackage.y7n;
import defpackage.ycn;
import defpackage.yqi;
import defpackage.z13;
import defpackage.z68;
import defpackage.z8n;
import defpackage.zc6;
import defpackage.zxm;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/community/notifications/NotificationsInboxFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lmu5;", "Lnu5;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NotificationsInboxFragment extends BaseFragment implements mu5, nu5 {
    public el20 f;
    public tcn g;
    public y7n h;
    public l75 i;
    public rxd j;
    public final g7 k;
    public final s2n l;

    public NotificationsInboxFragment() {
        ddn ddnVar = new ddn(this, (byte) 1);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 16), (byte) 17));
        this.k = new g7(tos.a.b(hdn.class), new a3k(xvhVarA, (byte) 4), ddnVar, new a3k(xvhVarA, (byte) 5));
        this.l = new s2n((byte) 2);
    }

    @Override // defpackage.mu5
    public final void U2(v8n v8nVar, hr10 hr10Var) {
        hr10Var.getClass();
        a0().U2(v8nVar, hr10Var);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final hdn a0() {
        return (hdn) this.k.getValue();
    }

    public final void b() {
        e6x e6xVar = a0().e.g;
        Continuation continuation = null;
        e6xVar.l(kcn.copy$default((kcn) e6xVar.getValue(), 0, 0, 2, null));
        fdn fdnVar = a0().k;
        fdnVar.c.clear();
        e6x e6xVar2 = fdnVar.b;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6xVar2.getClass();
        e6xVar2.m(null, aaaVar);
        te teVar = fdnVar.a.b;
        if (teVar != null) {
            teVar.b();
        }
        ln1.f0(nn1.H(this), null, null, new wdj((Object) this, continuation, (byte) 25), 3);
    }

    @Override // defpackage.nu5
    public final void c4(qig qigVar) {
        qigVar.getClass();
        a0().c4(qigVar);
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
        int i = rxd.z;
        rxd rxdVar = (rxd) z68.c(layoutInflater, R.layout.fragment_notifications_inbox, viewGroup, false);
        rxdVar.s(getViewLifecycleOwner());
        w7i w7iVarH = nn1.H(this);
        g1s g1sVar = a0().j;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        tcn tcnVar = this.g;
        if (tcnVar == null) {
            Intrinsics.l("notificationsResources");
            throw null;
        }
        pw9 pw9Var = rxdVar.v;
        pw9Var.getClass();
        g1sVar.getClass();
        viewLifecycleOwner.getClass();
        pw9Var.getClass();
        xme xmeVar = new xme();
        xmeVar.b = tcnVar;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new zc6(new un8(viewLifecycleOwner), k7i.STARTED, g1sVar, (Continuation) null, xmeVar, pw9Var, w7iVarH, viewLifecycleOwner), 3);
        xmeVar.c = oo3.U(new ycn(g1sVar, (byte) 0), w7iVarH, new t4x(5000L, Long.MAX_VALUE), Integer.valueOf(doy.c(!(((idn) g1sVar.getValue()).a instanceof z8n))));
        xmeVar.d = oo3.U(new bdn(g1sVar, (byte) 0), w7iVarH, new t4x(5000L, Long.MAX_VALUE), Integer.valueOf(doy.c(((idn) g1sVar.getValue()).a instanceof z8n)));
        sxd sxdVar = (sxd) rxdVar;
        sxdVar.y = xmeVar;
        synchronized (sxdVar) {
            sxdVar.A |= 4;
        }
        sxdVar.m(21);
        sxdVar.p();
        this.j = rxdVar;
        m7i lifecycle = getViewLifecycleOwner().getLifecycle();
        i9n i9nVar = i9n.k;
        tcn tcnVar2 = this.g;
        if (tcnVar2 == null) {
            Intrinsics.l("notificationsResources");
            throw null;
        }
        y7n y7nVar = this.h;
        if (y7nVar == null) {
            Intrinsics.l("notificationClickHandler");
            throw null;
        }
        zxm zxmVar = new zxm(tcnVar2, y7nVar);
        x8n x8nVar = new x8n();
        i9n i9nVar2 = jcn.c;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        hn3 hn3Var = new hn3(contextRequireContext, (byte) 3);
        l75 l75Var = this.i;
        if (l75Var == null) {
            Intrinsics.l("groupiePagingExceptionLogger");
            throw null;
        }
        kyo kyoVar = new kyo(lifecycle, i9nVar, zxmVar, x8nVar, i9nVar2, hn3Var, new skd(nn1.H(this), l75Var.a, l75Var.b, "NotificationsFragment"));
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new unf(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7i.STARTED, p9q.q(kyoVar.l.k), (Continuation) null, (Object) this, (byte) 22), 3);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        cdn cdnVar = new cdn(this, (byte) 0);
        cdn cdnVar2 = new cdn(this, (byte) 1);
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        oyo oyoVar = new oyo(viewLifecycleOwner3, kyoVar, new tuc(cdnVar, cdnVar2, contextRequireContext2), this.l, null);
        w7f w7fVar = new w7f();
        w7fVar.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
        w7fVar.k(a.c(oyoVar), true);
        rxd rxdVar2 = this.j;
        if (rxdVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        rxdVar2.t.setAdapter(w7fVar);
        getViewLifecycleOwner().getClass();
        uq50.O(new ced(a0().l, new rhm((Object) oyoVar, continuation, (byte) 9), (byte) 2), vbh.B(getLifecycle()));
        rxd rxdVar3 = this.j;
        if (rxdVar3 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        sxd sxdVar2 = (sxd) rxdVar3;
        sxdVar2.x = new yqi(new ddn(this, (byte) 0));
        synchronized (sxdVar2) {
            sxdVar2.A |= 8;
        }
        sxdVar2.m(46);
        sxdVar2.p();
        rxd rxdVar4 = this.j;
        if (rxdVar4 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        Toolbar toolbar = rxdVar4.w;
        toolbar.getClass();
        toolbar.setTitle(requireContext().getString(R.string.notifications_title));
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
        rxd rxdVar5 = this.j;
        if (rxdVar5 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        View view = rxdVar5.d;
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

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        a0().d.b.b(rcn.e, true);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e6x e6xVar = a0().e.g;
        e6xVar.l(kcn.copy$default((kcn) e6xVar.getValue(), 0, 0, 2, null));
        fdn fdnVar = a0().k;
        LinkedHashMap linkedHashMap = fdnVar.c;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((qig) entry.getValue()).c) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(((Map.Entry) it.next()).getKey());
            fdnVar.d.a(Unit.a);
        }
    }
}
