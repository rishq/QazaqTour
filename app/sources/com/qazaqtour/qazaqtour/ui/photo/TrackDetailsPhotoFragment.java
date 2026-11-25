package com.qazaqtour.qazaqtour.ui.photo;

import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.qazaqtour.qazaqtour.ui.util.HackyViewPager;
import defpackage.a8k;
import defpackage.b40;
import defpackage.b7s;
import defpackage.baj;
import defpackage.ccq;
import defpackage.cn1;
import defpackage.dbz;
import defpackage.el20;
import defpackage.euw;
import defpackage.hm2;
import defpackage.hw6;
import defpackage.hz0;
import defpackage.isg;
import defpackage.kbz;
import defpackage.ll20;
import defpackage.ncq;
import defpackage.o91;
import defpackage.pnk;
import defpackage.r01;
import defpackage.sfk;
import defpackage.syi;
import defpackage.tos;
import defpackage.tvu;
import defpackage.vnh;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class TrackDetailsPhotoFragment extends BasePhotoFragment {
    public b40 l;
    public long m;
    public ArrayList n;
    public long o;
    public kbz p;
    public sfk q;
    public hm2 r;
    public el20 s;
    public hz0 t;
    public ncq u;
    public PhotoGalleryActivity v;

    public static TrackDetailsPhotoFragment f0(long j, long j2) {
        TrackDetailsPhotoFragment trackDetailsPhotoFragment = new TrackDetailsPhotoFragment();
        Bundle bundle = new Bundle(2);
        bundle.putLong("KEY_MAP_LOCAL_ID", j);
        bundle.putLong("KEY_PHOTO_LOCAL_ID", j2);
        trackDetailsPhotoFragment.setArguments(bundle);
        return trackDetailsPhotoFragment;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void a0(int i) {
        this.u.F6(i);
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void b0() {
        this.q.c0(this.m).E(tvu.a).w(tvu.e).b(new vnh(new b7s(this, (byte) 29), new pnk("TrackDetailsPhotoFragment", "Error being handled by logging handler", (byte) 1), cn1.e));
    }

    public final void g0(PhotoGalleryActivity photoGalleryActivity) {
        this.v = photoGalleryActivity;
    }

    public final void h0() {
        kbz kbzVar = this.p;
        if (kbzVar == null) {
            return;
        }
        int currentItem = this.j;
        if (currentItem == -2 && kbzVar.d() > 0) {
            currentItem = ((HackyViewPager) this.i.c).getCurrentItem();
        }
        kbz kbzVar2 = this.p;
        ArrayList<a8k> arrayList = this.n;
        ArrayList arrayList2 = kbzVar2.c;
        if (arrayList != null) {
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(arrayList);
            } else {
                for (a8k a8kVar : arrayList) {
                    if (!arrayList2.contains(a8kVar)) {
                        arrayList2.add(a8kVar);
                    }
                }
            }
        }
        kbz kbzVar3 = this.p;
        synchronized (kbzVar3) {
            try {
                DataSetObserver dataSetObserver = kbzVar3.b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        kbzVar3.a.notifyChanged();
        if (currentItem == -2 && this.o != 0 && this.n != null) {
            for (int i = 0; i < this.n.size(); i++) {
                if (((a8k) this.n.get(i)).getLocalId() == this.o) {
                    this.o = 0L;
                    currentItem = i;
                    break;
                }
            }
        }
        if (currentItem == -2 || this.n == null) {
            return;
        }
        this.o = 0L;
        HackyViewPager hackyViewPager = (HackyViewPager) this.i.c;
        hackyViewPager.v = false;
        hackyViewPager.v(currentItem, 0, false, false);
        a0(currentItem);
        this.j = -2;
    }

    public final void i0() {
        getActivity();
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        isg.J(this);
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.m = bundle.getLong("KEY_MAP_LOCAL_ID", 0L);
            this.o = bundle.getLong("KEY_PHOTO_LOCAL_ID", 0L);
        }
        this.u.r.e(getViewLifecycleOwner(), new dbz(this, (byte) 0));
        this.u.t.e(getViewLifecycleOwner(), new dbz(this, (byte) 1));
        this.u.v.e(getViewLifecycleOwner(), new dbz(this, (byte) 2));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        this.m = getArguments().getLong("KEY_MAP_LOCAL_ID");
        this.o = getArguments().getLong("KEY_PHOTO_LOCAL_ID", 0L);
        el20 el20Var = this.s;
        el20Var.getClass();
        ll20 viewModelStore = getViewModelStore();
        hw6 hw6VarS = baj.S(this);
        viewModelStore.getClass();
        hw6VarS.getClass();
        this.u = (ncq) euw.m(new euw(viewModelStore, el20Var, hw6VarS), tos.a.b(ncq.class));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        menu.clear();
        ccq[] ccqVarArr = (ccq[]) this.u.t.d();
        if (ccqVarArr != null) {
            for (ccq ccqVar : ccqVarArr) {
                MenuItem onMenuItemClickListener = menu.add(ccqVar.getTitleStringRes()).setOnMenuItemClickListener(new o91(this, ccqVar, (byte) 3));
                if (ccqVar == ccq.BLOCK_AND_REPORT) {
                    syi.O(onMenuItemClickListener, getContext());
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.l == null) {
            b0();
        }
        h0();
        r01.e("Track Photos", getActivity());
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putLong("KEY_MAP_LOCAL_ID", this.m);
        bundle.putLong("KEY_PHOTO_LOCAL_ID", this.o);
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void e0() {
    }
}
