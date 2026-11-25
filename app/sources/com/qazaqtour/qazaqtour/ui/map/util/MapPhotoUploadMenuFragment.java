package com.qazaqtour.qazaqtour.ui.map.util;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.BaseMapPhotoUploadFragment;
import defpackage.a8k;
import defpackage.hm2;
import defpackage.l8k;
import defpackage.p9q;
import defpackage.sfk;
import defpackage.vbh;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/util/MapPhotoUploadMenuFragment;", "Lcom/qazaqtour/qazaqtour/ui/map/BaseMapPhotoUploadFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapPhotoUploadMenuFragment extends BaseMapPhotoUploadFragment {
    public sfk p;
    public hm2 q;

    @Override // androidx.fragment.app.Fragment
    public final View P() {
        Fragment parentFragment = getParentFragment();
        View view = parentFragment != null ? parentFragment.getView() : null;
        return view == null ? new View(requireContext()) : view;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // com.qazaqtour.qazaqtour.ui.map.BaseMapPhotoUploadFragment
    public final void g0(a8k a8kVar) {
        Fragment parentFragment;
        sfk sfkVar = this.p;
        Continuation continuation = null;
        if (sfkVar == null) {
            Intrinsics.l("mapWorker");
            throw null;
        }
        long j = this.h;
        hm2 hm2Var = this.q;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        sfkVar.k0(j, hm2Var.k.n());
        if (a8kVar == null || (parentFragment = getParentFragment()) == null) {
            return;
        }
        vbh.B(parentFragment.getLifecycle()).a(new l8k(this, a8kVar, continuation, (byte) 0));
    }

    @Override // com.qazaqtour.qazaqtour.ui.map.BaseMapPhotoUploadFragment
    public final void h0(a8k a8kVar) {
        Fragment parentFragment;
        sfk sfkVar = this.p;
        Continuation continuation = null;
        if (sfkVar == null) {
            Intrinsics.l("mapWorker");
            throw null;
        }
        long j = this.h;
        hm2 hm2Var = this.q;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        sfkVar.k0(j, hm2Var.k.n());
        if (a8kVar == null || (parentFragment = getParentFragment()) == null) {
            return;
        }
        vbh.B(parentFragment.getLifecycle()).a(new l8k(this, a8kVar, continuation, (byte) 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.map_add_photo, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != R.id.menu_add_photo) {
            return super.onOptionsItemSelected(menuItem);
        }
        p9q.H(this, false);
        return true;
    }
}
