package com.qazaqtour.cmty.collab.lists.ui.collaboratorsdrawer;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.qazaqtour.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.ai3;
import defpackage.bw4;
import defpackage.e1s;
import defpackage.f6s;
import defpackage.g7;
import defpackage.gl;
import defpackage.in3;
import defpackage.k530;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.pw4;
import defpackage.r0;
import defpackage.rk5;
import defpackage.rx4;
import defpackage.tos;
import defpackage.un8;
import defpackage.vbh;
import defpackage.wce;
import defpackage.wx4;
import defpackage.xi5;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/collaboratorsdrawer/CollaboratorsDrawerFragment;", "Lcom/qazaqtour/infra/ui/compose/material/bottomsheet/legacy/ComposeBottomSheetFragment;", "<init>", "()V", "fos", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CollaboratorsDrawerFragment extends ComposeBottomSheetFragment {
    public static final /* synthetic */ int v = 0;
    public final g7 u = new g7(tos.a.b(bw4.class), new rx4(this, (byte) 0), new in3(this, (byte) 5), new rx4(this, (byte) 1));

    @Override // com.qazaqtour.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1937708621);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("MODE_TYPE") : null;
            pw4 pw4Var = serializable instanceof pw4 ? (pw4) serializable : null;
            if (pw4Var == null) {
                k530.f("mode type must be provided");
                return;
            }
            wx4.e((bw4) this.u.getValue(), pw4Var, wceVar, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 21);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        ai3 ai3Var = new ai3(requireContext());
        BottomSheetBehavior bottomSheetBehaviorG = ai3Var.g();
        bottomSheetBehaviorG.F(3);
        bottomSheetBehaviorG.I = true;
        return ai3Var;
    }

    @Override // com.qazaqtour.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((xi5) this.s.getValue(this, ComposeBottomSheetFragment.t[0])).c.setVisibility(0);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        e1s e1sVar = ((bw4) this.u.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7i.RESUMED, e1sVar, (Continuation) null, this, HttpConstants.CR), 3);
    }
}
