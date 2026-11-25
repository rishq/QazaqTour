package com.alltrails.alltrails.ui.user.profile.feed;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.aqu;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.g7;
import defpackage.h420;
import defpackage.h65;
import defpackage.i420;
import defpackage.ihm;
import defpackage.isg;
import defpackage.isi;
import defpackage.khl;
import defpackage.kyo;
import defpackage.l85;
import defpackage.m420;
import defpackage.mcr;
import defpackage.n420;
import defpackage.p45;
import defpackage.r65;
import defpackage.rcr;
import defpackage.tos;
import defpackage.uc6;
import defpackage.uos;
import defpackage.ycr;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/user/profile/feed/UserProfileFeedFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lrcr;", "<init>", "()V", "i420", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserProfileFeedFragment extends BaseFragment implements rcr {
    public el20 f;
    public aqu g;
    public h65 h;
    public r65 i;
    public ihm j;
    public final g7 k;
    public final g7 l;
    public final zn2 m;
    public final zn2 n;
    public static final /* synthetic */ dgh[] p = {new khl(UserProfileFeedFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/ProfileFeedListLayoutBinding;", 0), new khl(UserProfileFeedFragment.class, "pagedGroupItem", "getPagedGroupItem()Lcom/alltrails/dividers/PagedGroupItemWithDividers;", 0)};
    public static final i420 o = new i420();

    public UserProfileFeedFragment() {
        byte b = 1;
        h420 h420Var = new h420(this, b);
        uos uosVar = tos.a;
        this.k = new g7(uosVar.b(mcr.class), new m420(this, (byte) 0), h420Var, new m420(this, b));
        this.l = p45.z(this, uosVar.b(l85.class), new n420(this, (byte) 0), new n420(this, (byte) 1));
        this.m = e78.h(this);
        this.n = e78.h(this);
    }

    @Override // defpackage.rcr
    public final void M() {
        RecyclerView recyclerView = a0().s;
        recyclerView.post(new uc6(recyclerView, (byte) 3));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final ycr a0() {
        return (ycr) this.m.getValue(this, p[0]);
    }

    @Override // defpackage.rcr
    public final void b() {
        ((kyo) this.n.getValue(this, p[1])).B();
    }

    public final l85 b0() {
        return (l85) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ycr.u;
        ycr ycrVar = (ycr) z68.c(layoutInflater, R.layout.profile_feed_list_layout, viewGroup, false);
        ycrVar.getClass();
        dgh dghVar = p[0];
        zn2 zn2Var = this.m;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = ycrVar;
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        isi.V(this, new h420(this, (byte) 0));
    }
}
