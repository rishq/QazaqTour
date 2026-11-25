package com.qazaqtour.qazaqtour.ui.settings.privacy.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import defpackage.a3k;
import defpackage.byd;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f8q;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gh5;
import defpackage.hz0;
import defpackage.isg;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m9r;
import defpackage.mk1;
import defpackage.mvv;
import defpackage.myh;
import defpackage.qyn;
import defpackage.tos;
import defpackage.uln;
import defpackage.un8;
import defpackage.v8r;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.vs5;
import defpackage.w7f;
import defpackage.wco;
import defpackage.xb;
import defpackage.xvh;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/settings/privacy/settings/PrivacySettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "vs5", "Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "applyToExistingWaypointsLevel", "", "isApplyToExistingWaypointsErrorVisible", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PrivacySettingsFragment extends Fragment {
    public el20 b;
    public hz0 c;
    public mvv d;
    public final g7 e;
    public final zn2 f;
    public final zn2 g;
    public static final /* synthetic */ dgh[] i = {new khl(PrivacySettingsFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentPrivacySettingsBinding;", 0), new khl(PrivacySettingsFragment.class, "adapter", "getAdapter()Lcom/qazaqtour/infra/legacy/groupie/GroupAdapter;", 0)};
    public static final vs5 h = new vs5();

    public PrivacySettingsFragment() {
        qyn qynVar = new qyn(this, (byte) 29);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 25), (byte) 26));
        this.e = new g7(tos.a.b(m9r.class), new a3k(xvhVarA, (byte) 14), qynVar, new a3k(xvhVarA, (byte) 15));
        this.f = e78.h(this);
        this.g = e78.h(this);
    }

    public final m9r T() {
        return (m9r) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_privacy_settings, viewGroup, false);
        if (viewInflate == null) {
            k530.j("rootView");
            return null;
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate;
        byd bydVar = new byd(recyclerView, recyclerView);
        dgh[] dghVarArr = i;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.f;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = bydVar;
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.addView(((byd) zn2Var.getValue(this, dghVarArr[0])).a);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, 1964148227, new f8q(this, (byte) 12)));
        frameLayout.addView(composeView, new FrameLayout.LayoutParams(-2, -2, 81));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.c;
        if (hz0Var != null) {
            hz0Var.b(new uln((byte) 7));
        } else {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        xb supportActionBar;
        view.getClass();
        super.onViewCreated(view, bundle);
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null && (supportActionBar = mk1Var.getSupportActionBar()) != null) {
            supportActionBar.z(getString(R.string.privacy_title));
        }
        w7f w7fVar = new w7f();
        dgh[] dghVarArr = i;
        dgh dghVar = dghVarArr[1];
        zn2 zn2Var = this.g;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = w7fVar;
        ((byd) this.f.getValue(this, dghVarArr[0])).b.setAdapter((w7f) zn2Var.getValue(this, dghVarArr[1]));
        getChildFragmentManager().k0(getViewLifecycleOwner(), new wco(this, (byte) 10));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        g1s g1sVar = T().l;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new v8r(un8Var, k7iVar, g1sVar, continuation, this, (byte) 0), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new v8r(un8Var, k7iVar, T().j, continuation, this, (byte) 1), 3);
    }
}
