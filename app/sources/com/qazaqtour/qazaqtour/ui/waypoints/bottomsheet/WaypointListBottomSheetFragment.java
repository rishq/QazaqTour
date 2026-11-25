package com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.at20;
import defpackage.br20;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gc10;
import defpackage.gt20;
import defpackage.isg;
import defpackage.j5z;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.ouz;
import defpackage.tos;
import defpackage.vbh;
import defpackage.wku;
import defpackage.ws20;
import defpackage.x2j;
import defpackage.xvh;
import defpackage.zb10;
import defpackage.zn2;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/waypoints/bottomsheet/WaypointListBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "<init>", "()V", "wku", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WaypointListBottomSheetFragment extends BottomSheetDialogFragment {
    public el20 r;
    public final g7 s;
    public final zn2 t;
    public static final /* synthetic */ dgh[] v = {new khl(WaypointListBottomSheetFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/WaypointListBottomSheetBinding;", 0)};
    public static final wku u = new wku((byte) 9);

    public WaypointListBottomSheetFragment() {
        gc10 gc10Var = new gc10((Object) this, (byte) 12);
        xvh xvhVarA = myh.a(f2i.NONE, new zb10(new zb10(this, (byte) 6), (byte) 7));
        this.s = new g7(tos.a.b(gt20.class), new ouz(xvhVarA, HttpConstants.CR), gc10Var, new ouz(xvhVarA, (byte) 14));
        this.t = e78.h(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        Serializable serializable = requireArguments().getSerializable("arg:waypoint_list_waypoints");
        serializable.getClass();
        ((gt20) this.s.getValue()).C6((List) serializable);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ws20 ws20VarU = ws20.u(layoutInflater, viewGroup);
        ws20VarU.getClass();
        dgh[] dghVarArr = v;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.t;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = ws20VarU;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new j5z(this, continuation, (byte) 15), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        br20 br20Var = new br20(viewLifecycleOwner2);
        RecyclerView recyclerView = ((ws20) zn2Var.getValue(this, dghVarArr[0])).s;
        recyclerView.setAdapter(br20Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        x2j.F(recyclerView);
        ln1.f0(nn1.H(this), null, null, new at20(this, br20Var, continuation, (byte) 0), 3);
        View view = ((ws20) zn2Var.getValue(this, dghVarArr[0])).d;
        view.getClass();
        return view;
    }
}
