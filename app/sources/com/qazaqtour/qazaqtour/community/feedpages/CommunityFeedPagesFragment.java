package com.qazaqtour.invalid.localmunity.feedpages;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.a;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.b;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.denali.view.DenaliTabLayout;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.a5j;
import defpackage.a930;
import defpackage.al6;
import defpackage.b39;
import defpackage.b75;
import defpackage.c55;
import defpackage.d75;
import defpackage.dgh;
import defpackage.e6;
import defpackage.e6x;
import defpackage.e78;
import defpackage.eh4;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.fx7;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gl;
import defpackage.h7z;
import defpackage.hn;
import defpackage.hvo;
import defpackage.i75;
import defpackage.io6;
import defpackage.isg;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l0;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.me;
import defpackage.myh;
import defpackage.nhf;
import defpackage.or;
import defpackage.p45;
import defpackage.q5z;
import defpackage.rk5;
import defpackage.s0o;
import defpackage.s2l;
import defpackage.sao;
import defpackage.szr;
import defpackage.tos;
import defpackage.u65;
import defpackage.un8;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v9n;
import defpackage.vbh;
import defpackage.vlc;
import defpackage.vlf;
import defpackage.vo6;
import defpackage.w65;
import defpackage.wce;
import defpackage.wvh;
import defpackage.x5;
import defpackage.xb;
import defpackage.xvh;
import defpackage.y65;
import defpackage.ycd;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0012²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/feedpages/CommunityFeedPagesFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "Lv9n;", "<init>", "()V", "s2l", "", "showMapButton", "expanded", "showToast", "Li1r;", "userTierBadge", "Lu1o;", "offlineRetryState", "Lj75;", "viewState", "Lncr;", "profileAvatarViewState", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CommunityFeedPagesFragment extends BaseFragment implements v9n {
    public final g7 A;
    public b f;
    public a g;
    public wvh h;
    public final xvh i;
    public wvh j;
    public final xvh k;
    public wvh l;
    public io6 m;
    public final xvh n;
    public final xvh o;
    public boolean p;
    public final zn2 q;
    public el20 r;
    public final g7 s;
    public final g7 t;
    public a5j u;
    public wvh v;
    public s0o w;
    public final e6x x;
    public hn y;
    public fx7 z;
    public static final /* synthetic */ dgh[] C = {new khl(CommunityFeedPagesFragment.class, "binding", "getBinding()Lcom/qazaqtour/qazaqtour/community/feedpages/CommunityFeedPagesTabViewWrapper;", 0)};
    public static final s2l B = new s2l();

    public CommunityFeedPagesFragment() {
        byte b = 3;
        w65 w65Var = new w65(this, b);
        f2i f2iVar = f2i.NONE;
        this.i = myh.a(f2iVar, w65Var);
        this.k = myh.a(f2iVar, new w65(this, (byte) 4));
        this.n = myh.a(f2iVar, new w65(this, (byte) 5));
        byte b2 = 6;
        this.o = myh.a(f2iVar, new w65(this, b2));
        this.q = e78.h(this);
        byte b3 = 7;
        w65 w65Var2 = new w65(this, b3);
        uos uosVar = tos.a;
        this.s = new g7(uosVar.b(i75.class), new b75(this, (byte) 0), w65Var2, new b75(this, (byte) 1));
        this.t = new g7(uosVar.b(c55.class), new b75(this, (byte) 2), new w65(this, (byte) 8), new b75(this, b));
        this.x = al6.O(Boolean.FALSE);
        this.A = p45.z(this, uosVar.b(q5z.class), new e6(this, b3), new x5(this, this, b2));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-484413958);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-175401296, wceVar, new me((Object) this, (Object) hvo.u(c0().k, wceVar, 0), (Object) hvo.u(c0().p, wceVar, 0), (byte) 20)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new u65(this, i);
        }
    }

    public final d75 b0() {
        return (d75) this.q.getValue(this, C[0]);
    }

    public final i75 c0() {
        return (i75) this.s.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01b0, code lost:
    
        if (defpackage.ln1.K0(r1, r4, r2) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d0(defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment.d0(yk6):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        ln1.f0(vbh.B(getLifecycle()), null, null, new y65((byte) 0, this, null), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.community_feed_pages_tab_fragment, viewGroup, false);
        int i = R.id.appBarLayout;
        Continuation continuation = null;
        if (((AppBarLayout) h7z.a(viewInflate, R.id.appBarLayout)) != null) {
            i = R.id.community_feeds_view_pager;
            if (((ViewPager2) h7z.a(viewInflate, R.id.community_feeds_view_pager)) != null) {
                i = R.id.community_page_tablayout;
                if (((DenaliTabLayout) h7z.a(viewInflate, R.id.community_page_tablayout)) != null) {
                    i = R.id.floatingMapButton;
                    if (((ComposeView) h7z.a(viewInflate, R.id.floatingMapButton)) != null) {
                        i = R.id.offlineToastComposeView;
                        if (((ComposeView) h7z.a(viewInflate, R.id.offlineToastComposeView)) != null) {
                            i = R.id.profile_moved_tooltip_layer;
                            if (((ComposeView) h7z.a(viewInflate, R.id.profile_moved_tooltip_layer)) != null) {
                                i = R.id.toolbar_actions_compose_view;
                                if (((ComposeView) h7z.a(viewInflate, R.id.toolbar_actions_compose_view)) != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                    constraintLayout.getClass();
                                    d75 d75Var = new d75(constraintLayout);
                                    dgh dghVar = C[0];
                                    zn2 zn2Var = this.q;
                                    zn2Var.getClass();
                                    dghVar.getClass();
                                    zn2Var.d = d75Var;
                                    ln1.f0(vbh.B(getLifecycle()), null, null, new y65((byte) 1, this, continuation), 3);
                                    return b0().a;
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        a5j a5jVar = this.u;
        if (a5jVar == null) {
            Intrinsics.l("localFeedSearchPropertiesProvider");
            throw null;
        }
        a5jVar.a = vlc.c.INSTANCE;
        a5jVar.b = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        Object value = this.n.getValue();
        value.getClass();
        ((nhf) value).a.h(strArr, iArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        i75 i75VarC0 = c0();
        ln1.f0(a930.G(i75VarC0), null, null, new or(i75VarC0, null, (byte) 14), 3);
        ((q5z) this.A.getValue()).G6();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("CommunityFeedPagesFragment.Key.WasInitialTabSet", this.p);
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        s0o s0oVar = this.w;
        Continuation continuation = null;
        if (s0oVar == null) {
            Intrinsics.l("offlineController");
            throw null;
        }
        Boolean boolValueOf = Boolean.valueOf(!s0oVar.isConnected());
        e6x e6xVar = this.x;
        e6xVar.getClass();
        e6xVar.m(null, boolValueOf);
        byte b = 0;
        this.p = bundle != null ? bundle.getBoolean("CommunityFeedPagesFragment.Key.WasInitialTabSet", false) : this.p;
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(false);
        }
        Object value = b0().c.getValue();
        value.getClass();
        ComposeView composeView = (ComposeView) value;
        vlf vlfVar = vlf.w;
        composeView.setViewCompositionStrategy(vlfVar);
        composeView.setContent(new gh5(true, -22829650, new u65(this, (byte) 5)));
        Object value2 = b0().h.getValue();
        value2.getClass();
        ComposeView composeView2 = (ComposeView) value2;
        composeView2.setViewCompositionStrategy(vlfVar);
        composeView2.setContent(new gh5(true, -10346219, new u65(this, b)));
        vbh.B(getLifecycle()).a(new y65((byte) 2, this, continuation));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        eh4 eh4Var = c0().m;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation2 = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7iVar, (ycd) eh4Var, continuation2, (Object) this, (byte) 15), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7iVar, (ycd) ut3.N0(new w65(this, b)), continuation2, (Object) this, (byte) 16), 3);
    }

    @Override // defpackage.v9n
    public final Object t(l0 l0Var) {
        Object value = this.n.getValue();
        value.getClass();
        Object objA = ((nhf) value).a(l0Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
