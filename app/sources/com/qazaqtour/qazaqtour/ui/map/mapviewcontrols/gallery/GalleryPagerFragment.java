package com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import defpackage.a8e;
import defpackage.a8k;
import defpackage.bti;
import defpackage.ca6;
import defpackage.ccq;
import defpackage.ci1;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gn1;
import defpackage.isg;
import defpackage.iz4;
import defpackage.jz4;
import defpackage.kl5;
import defpackage.l8i;
import defpackage.mb20;
import defpackage.mgl;
import defpackage.myh;
import defpackage.n8e;
import defpackage.ncq;
import defpackage.o8e;
import defpackage.o91;
import defpackage.obq;
import defpackage.ojd;
import defpackage.ot6;
import defpackage.p8e;
import defpackage.pd00;
import defpackage.q8e;
import defpackage.r8e;
import defpackage.sfk;
import defpackage.syi;
import defpackage.t8e;
import defpackage.t8k;
import defpackage.tos;
import defpackage.u8e;
import defpackage.uxd;
import defpackage.v2y;
import defpackage.vs6;
import defpackage.vyx;
import defpackage.xvh;
import defpackage.y30;
import defpackage.y8e;
import defpackage.z13;
import defpackage.z30;
import defpackage.z68;
import defpackage.z8e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/gallery/GalleryPagerFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "uwm", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GalleryPagerFragment extends BaseFragment {
    public a8e f;
    public t8k g;
    public sfk h;
    public vyx i;
    public el20 j;
    public final g7 k;
    public t8e l;
    public final v2y m;
    public final v2y n;

    public GalleryPagerFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: s8e
            public final /* synthetic */ GalleryPagerFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b2 = b;
                GalleryPagerFragment galleryPagerFragment = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = galleryPagerFragment.j;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = galleryPagerFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("GALLERY KEY")) == null) ? "" : string;
                    default:
                        ll20 viewModelStore = galleryPagerFragment.getViewModelStore();
                        il20 il20VarT = baj.T(galleryPagerFragment);
                        hw6 hw6VarS = baj.S(galleryPagerFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (z8e) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(z8e.class));
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 20), (byte) 21));
        this.k = new g7(tos.a.b(ncq.class), new ot6(xvhVarA, (byte) 16), function0, new ot6(xvhVarA, (byte) 17));
        final byte b2 = 1;
        this.m = myh.b(new Function0(this) { // from class: s8e
            public final /* synthetic */ GalleryPagerFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b3 = b2;
                GalleryPagerFragment galleryPagerFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = galleryPagerFragment.j;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = galleryPagerFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("GALLERY KEY")) == null) ? "" : string;
                    default:
                        ll20 viewModelStore = galleryPagerFragment.getViewModelStore();
                        il20 il20VarT = baj.T(galleryPagerFragment);
                        hw6 hw6VarS = baj.S(galleryPagerFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (z8e) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(z8e.class));
                }
            }
        });
        final byte b3 = 2;
        this.n = myh.b(new Function0(this) { // from class: s8e
            public final /* synthetic */ GalleryPagerFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b4 = b3;
                GalleryPagerFragment galleryPagerFragment = this.c;
                switch (b4) {
                    case 0:
                        el20 el20Var = galleryPagerFragment.j;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        Bundle arguments = galleryPagerFragment.getArguments();
                        return (arguments == null || (string = arguments.getString("GALLERY KEY")) == null) ? "" : string;
                    default:
                        ll20 viewModelStore = galleryPagerFragment.getViewModelStore();
                        il20 il20VarT = baj.T(galleryPagerFragment);
                        hw6 hw6VarS = baj.S(galleryPagerFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (z8e) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(z8e.class));
                }
            }
        });
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final z8e a0() {
        return (z8e) this.n.getValue();
    }

    public final ncq b0() {
        return (ncq) this.k.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Throwable th;
        ?? ValueOf;
        layoutInflater.getClass();
        int i = t8e.v;
        t8e t8eVar = (t8e) z68.c(layoutInflater, R.layout.gallery_pager_fragment, viewGroup, false);
        t8eVar.s(getViewLifecycleOwner());
        u8e u8eVar = (u8e) t8eVar;
        u8eVar.u = a0();
        synchronized (u8eVar) {
            u8eVar.x |= 4;
        }
        u8eVar.m(56);
        u8eVar.p();
        this.l = t8eVar;
        Toolbar toolbar = t8eVar.t.s;
        toolbar.getClass();
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.f = toolbar;
            z13Var.B("");
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n8e n8eVar = new n8e(this, viewLifecycleOwner);
        t8e t8eVar2 = this.l;
        if (t8eVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        t8eVar2.s.setAdapter(n8eVar);
        t8e t8eVar3 = this.l;
        if (t8eVar3 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        byte b = 1;
        t8eVar3.s.setOffscreenPageLimit(1);
        t8e t8eVar4 = this.l;
        if (t8eVar4 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        t8eVar4.s.b(new kl5(this, (byte) 2));
        a8e a8eVar = this.f;
        if (a8eVar == null) {
            Intrinsics.l("galleryDataManager");
            throw null;
        }
        String str = (String) this.m.getValue();
        str.getClass();
        q8e q8eVar = (q8e) a8eVar.a.remove(str);
        if (q8eVar != null) {
            List list = q8eVar.a;
            ncq ncqVarB0 = b0();
            list.getClass();
            ncqVarB0.m.k(list);
            z8e z8eVarA0 = a0();
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    iz4.p();
                    throw null;
                }
                pd00 pd00Var = (pd00) obj;
                long localId = q8eVar instanceof o8e ? ((a8k) ((o8e) q8eVar).b.get(i2)).getLocalId() : 0L;
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                pd00Var.getClass();
                y8e y8eVar = new y8e();
                y8eVar.c.k(pd00Var);
                mgl mglVar = y8eVar.f;
                String localPath = pd00Var.getLocalPath();
                if (localPath == null) {
                    localPath = "";
                }
                mglVar.k(localPath);
                y8eVar.g.k(obq.a(pd00Var, contextRequireContext));
                y8eVar.d.k(Long.valueOf(pd00Var.getUser().getRemoteId()));
                mgl mglVar2 = y8eVar.e;
                y30 y30Var = z30.Companion;
                String uuid = pd00Var.getUser().getUuid();
                y30Var.getClass();
                mb20 mb20VarA = y30.a(uuid);
                mglVar2.k(mb20VarA != null ? new z30(mb20VarA) : null);
                y8eVar.h.k(Long.valueOf(localId));
                y8eVar.i.k(bti.P(pd00Var, contextRequireContext));
                arrayList.add(y8eVar);
                i2 = i3;
            }
            th = null;
            z8eVarA0.getClass();
            z8eVarA0.c.k(arrayList);
            p8e p8eVar = q8eVar instanceof p8e ? (p8e) q8eVar : null;
            if (p8eVar != null) {
                b0().l.k(Long.valueOf(p8eVar.b.getTrailRemoteId()));
            }
        } else {
            th = null;
        }
        if (q8eVar == null) {
            ValueOf = th;
        } else {
            int i4 = -1;
            if (q8eVar instanceof p8e) {
                p8e p8eVar2 = (p8e) q8eVar;
                Iterator it = p8eVar2.a.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    if (gn1.F((pd00) it.next(), p8eVar2.b)) {
                        i4 = i5;
                        break;
                    }
                    i5++;
                }
                ValueOf = Integer.valueOf(i4);
            } else if (q8eVar instanceof o8e) {
                o8e o8eVar = (o8e) q8eVar;
                Iterator it2 = o8eVar.b.iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    if (gn1.E((a8k) it2.next(), o8eVar.c)) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
                ValueOf = Integer.valueOf(i4);
            } else {
                ValueOf = th;
            }
        }
        if (ValueOf != 0) {
            int iIntValue = ValueOf.intValue();
            t8e t8eVar5 = this.l;
            if (t8eVar5 == null) {
                Intrinsics.l("binding");
                throw th;
            }
            t8eVar5.d.post(new ci1(this, iIntValue, (byte) 6));
        }
        a0().d.e(getViewLifecycleOwner(), new vs6(new ojd(n8eVar, (byte) 4), (byte) 1));
        b0().r.e(getViewLifecycleOwner(), new vs6(new r8e(this, b), (byte) 1));
        b0().t.e(getViewLifecycleOwner(), new vs6(new r8e(this, (byte) 2), (byte) 1));
        b0().v.e(getViewLifecycleOwner(), new vs6(new uxd((Object) this, (Object) n8eVar, (byte) 3), (byte) 1));
        t8e t8eVar6 = this.l;
        if (t8eVar6 == null) {
            Intrinsics.l("binding");
            throw th;
        }
        View view = t8eVar6.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        requireActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        menu.getClass();
        super.onPrepareOptionsMenu(menu);
        menu.clear();
        ccq[] ccqVarArr = (ccq[]) b0().t.d();
        if (ccqVarArr != null) {
            for (ccq ccqVar : ccqVarArr) {
                MenuItem onMenuItemClickListener = menu.add(ccqVar.getTitleStringRes()).setOnMenuItemClickListener(new o91(this, ccqVar, (byte) 1));
                onMenuItemClickListener.getClass();
                if (ccqVar == ccq.BLOCK_AND_REPORT) {
                    Context contextRequireContext = requireContext();
                    contextRequireContext.getClass();
                    syi.O(onMenuItemClickListener, contextRequireContext);
                }
            }
        }
    }
}
