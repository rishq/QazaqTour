package com.alltrails.alltrails.ui.settings.privacy.chooser;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.a3k;
import defpackage.ai3;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e78;
import defpackage.eh4;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.isg;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.q6r;
import defpackage.s7j;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.us5;
import defpackage.v39;
import defpackage.vbh;
import defpackage.w7f;
import defpackage.xvh;
import defpackage.y;
import defpackage.z6r;
import defpackage.zn2;
import defpackage.zxd;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/settings/privacy/chooser/PrivacyPreferenceChooserBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "us5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class PrivacyPreferenceChooserBottomSheetFragment extends BottomSheetDialogFragment {
    public el20 r;
    public final g7 s;
    public final xvh t;
    public final w7f u;
    public final zn2 v;
    public static final /* synthetic */ dgh[] x = {new khl(PrivacyPreferenceChooserBottomSheetFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentPrivacyPreferenceBinding;", 0)};
    public static final us5 w = new us5(26, false);

    public PrivacyPreferenceChooserBottomSheetFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: n6r
            public final /* synthetic */ PrivacyPreferenceChooserBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration;
                byte b2 = b;
                PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = this.c;
                switch (b2) {
                    case 0:
                        el20 el20Var = privacyPreferenceChooserBottomSheetFragment.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
                        Bundle arguments = privacyPreferenceChooserBottomSheetFragment.getArguments();
                        if (arguments != null && (privacyPreferenceChooserConfiguration = (PrivacyPreferenceChooserConfiguration) w7.l(arguments, "privacy_preference_configuration", PrivacyPreferenceChooserConfiguration.class)) != null) {
                            return privacyPreferenceChooserConfiguration;
                        }
                        k530.f("Problem loading preference configuration!");
                        return null;
                }
            }
        };
        dni dniVar = new dni(this, (byte) 23);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new dni(dniVar, (byte) 24));
        this.s = new g7(tos.a.b(z6r.class), new a3k(xvhVarA, (byte) 12), function0, new a3k(xvhVarA, HttpConstants.CR));
        final byte b2 = 1;
        this.t = myh.a(f2iVar, new Function0(this) { // from class: n6r
            public final /* synthetic */ PrivacyPreferenceChooserBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration;
                byte b3 = b2;
                PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = this.c;
                switch (b3) {
                    case 0:
                        el20 el20Var = privacyPreferenceChooserBottomSheetFragment.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
                        Bundle arguments = privacyPreferenceChooserBottomSheetFragment.getArguments();
                        if (arguments != null && (privacyPreferenceChooserConfiguration = (PrivacyPreferenceChooserConfiguration) w7.l(arguments, "privacy_preference_configuration", PrivacyPreferenceChooserConfiguration.class)) != null) {
                            return privacyPreferenceChooserConfiguration;
                        }
                        k530.f("Problem loading preference configuration!");
                        return null;
                }
            }
        });
        this.u = new w7f();
        this.v = e78.h(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        final ai3 ai3Var = (ai3) super.X(bundle);
        ai3Var.g().z = null;
        ai3Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: m6r
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
                ai3 ai3Var2 = ai3Var;
                ai3Var2.g().E(0);
                ai3Var2.g().F(3);
            }
        });
        return ai3Var;
    }

    public final zxd c0() {
        return (zxd) this.v.getValue(this, x[0]);
    }

    public final z6r d0() {
        return (z6r) this.s.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        d0().E6();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        d0().F6((PrivacyPreferenceChooserConfiguration) this.t.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        y.a("PrivacyPreferenceChooserBottomSheetFragment", "Starting fragment");
        zxd zxdVarU = zxd.u(layoutInflater, viewGroup);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(zxdVarU, viewLifecycleOwner);
        dgh dghVar = x[0];
        zn2 zn2Var = this.v;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = zxdVarU;
        c0().t.setAdapter(this.u);
        c0().t.setItemAnimator(null);
        View view = c0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4VarB6 = d0().B6();
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new q6r(un8VarC, k7iVar, eh4VarB6, null, this, (byte) 0), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new q6r(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7iVar, d0().C6(), null, this, (byte) 1), 3);
    }
}
