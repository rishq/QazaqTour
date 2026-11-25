package com.qazaqtour.qazaqtour.ui.user.profile.photo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import defpackage.c8q;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.h5f;
import defpackage.isg;
import defpackage.isi;
import defpackage.k530;
import defpackage.khl;
import defpackage.lyo;
import defpackage.myh;
import defpackage.ouz;
import defpackage.p420;
import defpackage.rcr;
import defpackage.s420;
import defpackage.tos;
import defpackage.u4u;
import defpackage.uc6;
import defpackage.xvh;
import defpackage.ydr;
import defpackage.z68;
import defpackage.zb10;
import defpackage.zn2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/profile/photo/UserProfilePhotoFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "Lrcr;", "<init>", "()V", "u4u", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserProfilePhotoFragment extends BaseFragment implements rcr {
    public el20 f;
    public c8q g;
    public final g7 h;
    public final zn2 i;
    public final zn2 j;
    public static final /* synthetic */ dgh[] l = {new khl(UserProfilePhotoFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/ProfilePhotosListLayoutBinding;", 0), new khl(UserProfilePhotoFragment.class, "pagedGroupItem", "getPagedGroupItem()Lcom/qazaqtour/groupiepaging/PagedGroupItemWithSpacing;", 0)};
    public static final u4u k = new u4u((byte) 8);

    public UserProfilePhotoFragment() {
        p420 p420Var = new p420(this, (byte) 1);
        xvh xvhVarA = myh.a(f2i.NONE, new zb10(new zb10(this, (byte) 3), (byte) 4));
        this.h = new g7(tos.a.b(s420.class), new ouz(xvhVarA, (byte) 11), p420Var, new ouz(xvhVarA, (byte) 12));
        this.i = e78.h(this);
        this.j = e78.h(this);
    }

    @Override // defpackage.rcr
    public final void M() {
        RecyclerView recyclerView = a0().s;
        recyclerView.post(new uc6(recyclerView, (byte) 4));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final ydr a0() {
        return (ydr) this.i.getValue(this, l[0]);
    }

    @Override // defpackage.rcr
    public final void b() {
        ((lyo) this.j.getValue(this, l[1])).B();
    }

    public final ProfilePhotoConfiguration b0() {
        Bundle arguments = getArguments();
        ProfilePhotoConfiguration profilePhotoConfiguration = arguments != null ? (ProfilePhotoConfiguration) arguments.getParcelable("UserProfilePhotoFragment.Key.Config") : null;
        if (profilePhotoConfiguration == null) {
            profilePhotoConfiguration = null;
        }
        if (profilePhotoConfiguration != null) {
            return profilePhotoConfiguration;
        }
        k530.f("Expected configuration not provided");
        return null;
    }

    public final void c0() {
        RecyclerView recyclerView = a0().s;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        recyclerView.i(new h5f(contextRequireContext));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ydr.u;
        ydr ydrVar = (ydr) z68.c(layoutInflater, R.layout.profile_photos_list_layout, viewGroup, false);
        ydrVar.getClass();
        dgh dghVar = l[0];
        zn2 zn2Var = this.i;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = ydrVar;
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        isi.V(this, new p420(this, (byte) 0));
    }
}
