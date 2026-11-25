package com.alltrails.alltrails.ui.util;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.dialog.BaseDialogFragment;
import defpackage.anc;
import defpackage.go;
import defpackage.ibd;
import defpackage.io6;
import defpackage.isg;
import defpackage.jt;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mq50;
import defpackage.rwb;
import defpackage.swf;
import defpackage.vbh;
import defpackage.w7i;
import defpackage.y1x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/util/LocationPromptFragment;", "Lcom/alltrails/alltrails/ui/dialog/BaseDialogFragment;", "", "<init>", "()V", "com/alltrails/alltrails/ui/user/editprofile/EditProfileFragment", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LocationPromptFragment extends BaseDialogFragment {
    public anc A;
    public jt B;
    public y1x C;
    public RecyclerView u;
    public SearchView v;
    public mq50 w;
    public rwb x;
    public io6 y;
    public io6 z;

    public final SearchView c0() {
        SearchView searchView = this.v;
        if (searchView != null) {
            return searchView;
        }
        Intrinsics.l("searchView");
        throw null;
    }

    public final void d0(String str) {
        str.getClass();
        y1x y1xVar = this.C;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        io6 io6Var = this.y;
        if (io6Var != null) {
            this.C = ln1.f0(w7iVarB, io6Var, null, new ibd(this, str, continuation, (byte) 8), 2);
        } else {
            Intrinsics.l("ioDispatcher");
            throw null;
        }
    }

    @Override // dagger.android.support.DaggerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_location_selector, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.recycler_view);
        viewFindViewById.getClass();
        this.u = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.search_text);
        viewFindViewById2.getClass();
        this.v = (SearchView) viewFindViewById2;
        ((ImageView) viewInflate.findViewById(R.id.back_button)).setOnClickListener(new go(this, (byte) 25));
        Context context = getContext();
        if (context == null) {
            return viewInflate;
        }
        RecyclerView recyclerView = this.u;
        if (recyclerView == null) {
            Intrinsics.l("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        jt jtVar = new jt();
        jtVar.d = this;
        Object systemService = context.getSystemService("layout_inflater");
        systemService.getClass();
        this.B = jtVar;
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 == null) {
            Intrinsics.l("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(jtVar);
        c0().setOnQueryTextListener(new swf((Object) this, (byte) 4));
        c0().setIconified(false);
        c0().setIconifiedByDefault(false);
        c0().setQueryHint(getString(R.string.location_prompt_hint));
        View viewFindViewById3 = c0().findViewById(R.id.search_mag_icon);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        d0("");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Dialog dialog = this.m;
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        Dialog dialog2 = this.m;
        dialog2.getClass();
        Window window2 = dialog2.getWindow();
        window2.getClass();
        window2.setAttributes(attributes);
    }
}
