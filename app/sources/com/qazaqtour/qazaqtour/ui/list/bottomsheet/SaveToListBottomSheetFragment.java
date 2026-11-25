package com.qazaqtour.qazaqtour.ui.list.bottomsheet;

import android.R;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.ai3;
import defpackage.bju;
import defpackage.djq;
import defpackage.dl5;
import defpackage.el20;
import defpackage.f6s;
import defpackage.fiu;
import defpackage.g7;
import defpackage.i4w;
import defpackage.isg;
import defpackage.iu;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.qs6;
import defpackage.rk5;
import defpackage.sau;
import defpackage.sfs;
import defpackage.tfj;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.wce;
import defpackage.xcj;
import defpackage.xh;
import defpackage.ycd;
import defpackage.ys00;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/bottomsheet/SaveToListBottomSheetFragment;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostBottomSheetDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SaveToListBottomSheetFragment extends ComposeHostBottomSheetDialogFragment {
    public qs6 A;
    public el20 s;
    public final g7 t;
    public final v2y u;
    public iu v;
    public tfj w;
    public xcj x;
    public ys00 y;
    public xh z;

    public SaveToListBottomSheetFragment() {
        final byte b = 0;
        final byte b2 = 1;
        this.t = new g7(tos.a.b(bju.class), new fiu(this, b), new Function0(this) { // from class: eiu
            public final /* synthetic */ SaveToListBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = saveToListBottomSheetFragment.s;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        return SaveToListBottomSheetFragment.d0(saveToListBottomSheetFragment);
                }
            }
        }, new fiu(this, b2));
        this.u = myh.b(new Function0(this) { // from class: eiu
            public final /* synthetic */ SaveToListBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = saveToListBottomSheetFragment.s;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        return SaveToListBottomSheetFragment.d0(saveToListBottomSheetFragment);
                }
            }
        });
    }

    public static final SaveToListItem d0(SaveToListBottomSheetFragment saveToListBottomSheetFragment) {
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = saveToListBottomSheetFragment.getArguments();
            if (arguments != null) {
                return (SaveToListItem) arguments.getParcelable("ListItemInfo", SaveToListItem.class);
            }
            return null;
        }
        Bundle arguments2 = saveToListBottomSheetFragment.getArguments();
        if (arguments2 != null) {
            return (SaveToListItem) arguments2.getParcelable("ListItemInfo");
        }
        return null;
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        Resources.Theme theme;
        ai3 ai3Var = new ai3(requireContext());
        BottomSheetBehavior bottomSheetBehaviorG = ai3Var.g();
        TypedValue typedValue = new TypedValue();
        q activity = getActivity();
        if (activity != null && (theme = activity.getTheme()) != null) {
            theme.resolveAttribute(R.attr.actionBarSize, typedValue, true);
        }
        bottomSheetBehaviorG.k = requireActivity().getResources().getDisplayMetrics().heightPixels - TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        bottomSheetBehaviorG.H = true;
        bottomSheetBehaviorG.F(3);
        return ai3Var;
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment
    public final void c0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1438321262);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            dl5.v((bju) this.t.getValue(), wceVar, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(this, i, b);
        }
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        this.z = c.a(this, new sfs(this));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        SaveToListItem saveToListItem = (SaveToListItem) this.u.getValue();
        if (saveToListItem != null) {
            ((bju) this.t.getValue()).G6(saveToListItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        qs6 qs6Var = new qs6(this);
        getViewLifecycleOwner().getLifecycle().a(qs6Var);
        this.A = qs6Var;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        i4w i4wVarB6 = ((bju) this.t.getValue()).B6();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) i4wVarB6, (Continuation) null, (Object) this, (byte) 12), 3);
    }
}
