package com.alltrails.alltrails.community.connections.integrations.suggestions;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.util.NonscrollingVerticalLinearLayoutManager;
import defpackage.a01;
import defpackage.aqu;
import defpackage.b06;
import defpackage.dl;
import defpackage.eh4;
import defpackage.ft4;
import defpackage.fy5;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gl;
import defpackage.isg;
import defpackage.j16;
import defpackage.jg2;
import defpackage.jv1;
import defpackage.jw5;
import defpackage.k3l;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.nn1;
import defpackage.oo3;
import defpackage.p45;
import defpackage.rx5;
import defpackage.tos;
import defpackage.tvd;
import defpackage.u;
import defpackage.un8;
import defpackage.uvd;
import defpackage.v23;
import defpackage.vbh;
import defpackage.w7f;
import defpackage.w7i;
import defpackage.x16;
import defpackage.ycd;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/community/connections/integrations/suggestions/ConnectSuggestionsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectSuggestionsFragment extends Fragment {
    public j16 b;
    public jw5 c;
    public tvd d;
    public aqu e;
    public final g7 f = p45.z(this, tos.a.b(fy5.class), new rx5(this, (byte) 0), new rx5(this, (byte) 1));
    public k3l g;

    public final fy5 T() {
        return (fy5) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = tvd.E;
        tvd tvdVar = (tvd) z68.c(layoutInflater, R.layout.fragment_connect_suggestions, viewGroup, false);
        tvdVar.s(getViewLifecycleOwner());
        g1s g1sVar = T().d.d;
        fy5 fy5VarT = T();
        w7i w7iVarH = nn1.H(this);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        j16 j16Var = this.b;
        if (j16Var == null) {
            Intrinsics.l("connectionsNavigation");
            throw null;
        }
        uvd uvdVar = (uvd) tvdVar;
        uvdVar.D = new dl(fy5VarT, contextRequireContext, g1sVar, w7iVarH, new jg2(0, j16Var, j16.class, "navigateToConnect", "navigateToConnect()V", 0, (byte) 18));
        synchronized (uvdVar) {
            uvdVar.H |= 256;
        }
        uvdVar.m(21);
        uvdVar.p();
        this.d = tvdVar;
        View view = tvdVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = T().c.e;
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7iVar, eh4Var, (Continuation) null, this, (byte) 25), 3);
        jw5 jw5Var = this.c;
        if (jw5Var == null) {
            Intrinsics.l("suggestionItemFactoryCreator");
            throw null;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        int i = 2;
        Class<fy5> cls = fy5.class;
        jv1 jv1Var = new jv1(i, T(), cls, "executeSuggestionConnectionUpdate", "executeSuggestionConnectionUpdate(Lcom/alltrails/alltrails/community/connections/model/ConnectionActionDetails;Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", 0, (byte) 7);
        ft4 ft4Var = new ft4(1, T(), cls, "onUserClicked", "onUserClicked(J)V", 0, (byte) 9);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        jv1 jv1Var2 = new jv1(i, jv1Var, Function2.class, "invoke", "invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 6);
        ft4 ft4Var2 = new ft4(1, ft4Var, Function1.class, "invoke", "invoke(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 8);
        Object obj = jw5Var.a.get();
        obj.getClass();
        this.g = new k3l(contextRequireContext, jv1Var2, ft4Var2, viewLifecycleOwner2, (b06) obj, x16.SuggestionContactList);
        w7f w7fVar = new w7f();
        tvd tvdVar = this.d;
        if (tvdVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        RecyclerView recyclerView = tvdVar.B;
        recyclerView.setLayoutManager(new NonscrollingVerticalLinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(w7fVar);
        recyclerView.setNestedScrollingEnabled(false);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new a01(new un8(viewLifecycleOwner3), k7iVar, (ycd) oo3.s(T().m), (Continuation) null, (Object) w7fVar, (Object) this, (byte) 6), 3);
        q activity = getActivity();
        v23 v23Var = activity instanceof v23 ? (v23) activity : null;
        if (v23Var != null) {
            v23Var.U(false);
        }
    }
}
