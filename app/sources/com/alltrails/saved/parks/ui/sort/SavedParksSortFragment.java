package com.alltrails.saved.parks.ui.sort;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.alltrails.denali.compose.dialog.ComposeHostBottomSheetDialogFragment;
import defpackage.al6;
import defpackage.ced;
import defpackage.e6x;
import defpackage.el20;
import defpackage.f6s;
import defpackage.g7;
import defpackage.isg;
import defpackage.jit;
import defpackage.kiu;
import defpackage.l8i;
import defpackage.lju;
import defpackage.mnu;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sau;
import defpackage.tfg;
import defpackage.tos;
import defpackage.uhl;
import defpackage.umu;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wce;
import defpackage.wmu;
import defpackage.ymu;
import defpackage.z7j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/saved/parks/ui/sort/SavedParksSortFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeHostBottomSheetDialogFragment;", "<init>", "()V", "Lumu;", "viewState", "saved-parks-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SavedParksSortFragment extends ComposeHostBottomSheetDialogFragment {
    public el20 s;
    public final g7 t = new g7(tos.a.b(mnu.class), new wmu(this, (byte) 0), new lju(this, (byte) 5), new wmu(this, (byte) 1));
    public final e6x u = al6.O(umu.g);

    @Override // com.alltrails.denali.compose.dialog.ComposeHostBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        isg.J(this);
        Dialog dialogX = super.X(bundle);
        dialogX.setCanceledOnTouchOutside(true);
        return dialogX;
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostBottomSheetDialogFragment
    public final void c0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2063143174);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(this.u, wceVar, 0);
            tfg tfgVar = ((umu) uhlVarD0.getValue()).d;
            ymu ymuVar = ((umu) uhlVarD0.getValue()).e;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new kiu(this, (byte) 3);
                wceVar.R0(objO0);
            }
            z7j.o(tfgVar, ymuVar, (Function1) objO0, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(this, i, (byte) 5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        getViewLifecycleOwner().getClass();
        ced cedVar = new ced(((mnu) this.t.getValue()).c.d, new jit(this, (Continuation) null, (byte) 15), (byte) 2);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        uq50.O(cedVar, vbh.B(viewLifecycleOwner.getLifecycle()));
    }
}
