package com.alltrails.alltrails.ui.user.editprofile;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.ca6;
import defpackage.ci3;
import defpackage.dgh;
import defpackage.e78;
import defpackage.ei3;
import defpackage.f2i;
import defpackage.g7;
import defpackage.ge;
import defpackage.hz0;
import defpackage.hz9;
import defpackage.isg;
import defpackage.jx10;
import defpackage.khl;
import defpackage.myh;
import defpackage.nv5;
import defpackage.ot6;
import defpackage.tos;
import defpackage.uln;
import defpackage.xvh;
import defpackage.z68;
import defpackage.zn2;
import defpackage.zqi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/user/editprofile/EditProfilePhotoOptionBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "nv5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EditProfilePhotoOptionBottomSheetFragment extends BottomSheetDialogFragment {
    public hz0 r;
    public final g7 s;
    public final zn2 t;
    public static final /* synthetic */ dgh[] v = {new khl(EditProfilePhotoOptionBottomSheetFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/BottomSheetEditProfilePhotoOptionFragmentBinding;", 0)};
    public static final nv5 u = new nv5();

    public EditProfilePhotoOptionBottomSheetFragment() {
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new hz9(this, (byte) 3), (byte) 8));
        this.s = new g7(tos.a.b(jx10.class), new ot6(xvhVarA, (byte) 4), new ge(this, xvhVarA, (byte) 11), new ot6(xvhVarA, (byte) 5));
        this.t = e78.h(this);
    }

    public final ci3 c0() {
        return (ci3) this.t.getValue(this, v[0]);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ci3.A;
        ci3 ci3Var = (ci3) z68.c(layoutInflater, R.layout.bottom_sheet_edit_profile_photo_option_fragment, viewGroup, false);
        ci3Var.getClass();
        dgh dghVar = v[0];
        zn2 zn2Var = this.t;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = ci3Var;
        return c0().d;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        hz0 hz0Var = this.r;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        hz0Var.b(new uln((byte) 14));
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ei3 ei3Var = (ei3) c0();
        ei3Var.x = new zqi(new hz9(this, (byte) 0));
        synchronized (ei3Var) {
            ei3Var.E |= 2;
        }
        ei3Var.m(47);
        ei3Var.p();
        ei3 ei3Var2 = (ei3) c0();
        ei3Var2.y = new zqi(new hz9(this, (byte) 1));
        synchronized (ei3Var2) {
            ei3Var2.E |= 1;
        }
        ei3Var2.m(4);
        ei3Var2.p();
        ei3 ei3Var3 = (ei3) c0();
        ei3Var3.z = new zqi(new hz9(this, (byte) 2));
        synchronized (ei3Var3) {
            ei3Var3.E |= 4;
        }
        ei3Var3.m(55);
        ei3Var3.p();
    }
}
