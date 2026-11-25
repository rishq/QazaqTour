package com.qazaqtour.informativealertdialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.q;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment;
import defpackage.chg;
import defpackage.i94;
import defpackage.jkg;
import defpackage.k530;
import defpackage.kkg;
import defpackage.lkg;
import defpackage.ln1;
import defpackage.mkg;
import defpackage.n8o;
import defpackage.pc9;
import defpackage.ri9;
import defpackage.s41;
import defpackage.si9;
import defpackage.uwf;
import defpackage.vbh;
import defpackage.vke;
import defpackage.xkg;
import defpackage.y;
import defpackage.yb3;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/informativealertdialog/InformativeAlertDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "com/qazaqtour/qazaqtour/ui/homepage/HomepageActivity", "InformativeAlertDialog"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class InformativeAlertDialogFragment extends DialogFragment {
    public final mkg r;
    public final String s;
    public pc9 t;
    public Function1 u;

    public InformativeAlertDialogFragment(mkg mkgVar, String str) {
        mkgVar.getClass();
        this.r = mkgVar;
        this.s = str;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        Dialog dialogX = super.X(bundle);
        Window window = dialogX.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = R.style.DialogFading;
            }
        }
        return dialogX;
    }

    public void c0(xkg xkgVar) {
        xkgVar.getClass();
        q activity = getActivity();
        Continuation continuation = null;
        HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
        if (homepageActivity != null) {
            y.a("HomepageActivity", "Thanks for joining dialog dismissed");
            ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new uwf(homepageActivity, continuation, (byte) 0), 3);
        }
        Function1 function1 = this.u;
        if (function1 != null) {
            function1.invoke(xkgVar);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public boolean getV() {
        return false;
    }

    public final void e0(androidx.fragment.app.y yVar, Function1 function1) {
        yVar.getClass();
        this.u = function1;
        b0(yVar, "ReportAndBlockPostConfirmationDialogFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = pc9.z;
        final byte b = 0;
        pc9 pc9Var = (pc9) z68.c(layoutInflater, R.layout.dialog_alert_informative, viewGroup, false);
        pc9Var.getClass();
        this.t = pc9Var;
        pc9Var.s(getViewLifecycleOwner());
        pc9 pc9Var2 = this.t;
        if (pc9Var2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        mkg mkgVar = this.r;
        mkgVar.getClass();
        String str = this.s;
        str.getClass();
        View view = pc9Var2.d;
        i94 i94Var = pc9Var2.x;
        Resources resources = view.getResources();
        pc9Var2.u.setText(resources.getString(mkgVar.a));
        Integer num = (Integer) mkgVar.b;
        if (num != null) {
            pc9Var2.y.setText(resources.getString(num.intValue()));
        }
        if (mkgVar instanceof jkg) {
            Resources resources2 = view.getResources();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) i94Var.d;
            jkg jkgVar = (jkg) mkgVar;
            Integer num2 = jkgVar.e;
            Integer num3 = jkgVar.d;
            ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
            if (layoutParams == null) {
                k530.j("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return null;
            }
            layoutParams.height = resources2.getDimensionPixelSize(num3.intValue());
            layoutParams.width = resources2.getDimensionPixelSize(num2.intValue());
            lottieAnimationView.setLayoutParams(layoutParams);
            lottieAnimationView.setAnimation(R.raw.anim_referral_heart_tree);
            lottieAnimationView.setVisibility(0);
            ((ImageView) i94Var.c).setVisibility(4);
        } else if (mkgVar instanceof kkg) {
            view.getResources();
            ((ImageView) i94Var.c).setImageDrawable(view.getContext().getDrawable(((kkg) mkgVar).d));
            ((ImageView) i94Var.c).setVisibility(0);
            ((LottieAnimationView) i94Var.d).setVisibility(4);
        } else {
            if (!(mkgVar instanceof lkg)) {
                k530.a();
                return null;
            }
            ((ImageView) i94Var.c).setImageDrawable(view.getContext().getDrawable(((lkg) mkgVar).d.intValue()));
            ((ImageView) i94Var.c).setVisibility(0);
            ((LottieAnimationView) i94Var.d).setVisibility(4);
        }
        View view2 = pc9Var2.w;
        view2.getClass();
        n8o.a(view2, new yb3(view2, (byte) 0));
        si9 si9Var = (si9) mkgVar.c;
        if (si9Var instanceof ri9) {
            view.postDelayed(new s41(this, str, (byte) 14), ((ri9) si9Var).b);
        } else if (!si9Var.equals(chg.h)) {
            k530.a();
            return null;
        }
        if (mkgVar instanceof lkg) {
            DenaliButtonFlatMedium denaliButtonFlatMedium = pc9Var2.v;
            DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = pc9Var2.t;
            Resources resources3 = view.getResources();
            lkg lkgVar = (lkg) mkgVar;
            int i2 = lkgVar.g;
            Integer num4 = lkgVar.e;
            if (num4 != null) {
                denaliButtonPrimaryMedium.setText(resources3.getString(num4.intValue()));
                denaliButtonPrimaryMedium.setVisibility(0);
                denaliButtonPrimaryMedium.setOnClickListener(new View.OnClickListener(this) { // from class: xb3
                    public final /* synthetic */ InformativeAlertDialogFragment c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        byte b2 = b;
                        InformativeAlertDialogFragment informativeAlertDialogFragment = this.c;
                        switch (b2) {
                            case 0:
                                informativeAlertDialogFragment.c0(xkg.CONFIRM);
                                break;
                            default:
                                informativeAlertDialogFragment.c0(xkg.DENY);
                                break;
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams2 = denaliButtonPrimaryMedium.getLayoutParams();
                layoutParams2.width = i2;
                denaliButtonPrimaryMedium.setLayoutParams(layoutParams2);
            }
            Integer num5 = lkgVar.f;
            if (num5 != null) {
                denaliButtonFlatMedium.setText(resources3.getString(num5.intValue()));
                denaliButtonFlatMedium.setVisibility(0);
                pc9Var2.s.setVisibility(0);
                final byte b2 = 1;
                denaliButtonFlatMedium.setOnClickListener(new View.OnClickListener(this) { // from class: xb3
                    public final /* synthetic */ InformativeAlertDialogFragment c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        byte b3 = b2;
                        InformativeAlertDialogFragment informativeAlertDialogFragment = this.c;
                        switch (b3) {
                            case 0:
                                informativeAlertDialogFragment.c0(xkg.CONFIRM);
                                break;
                            default:
                                informativeAlertDialogFragment.c0(xkg.DENY);
                                break;
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams3 = denaliButtonFlatMedium.getLayoutParams();
                layoutParams3.width = i2;
                denaliButtonFlatMedium.setLayoutParams(layoutParams3);
            }
        }
        pc9 pc9Var3 = this.t;
        if (pc9Var3 != null) {
            return pc9Var3.d;
        }
        Intrinsics.l("binding");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        c0(xkg.DISMISS);
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (getV()) {
            requireView().postDelayed(new vke(this, (byte) 5), 1L);
        }
    }
}
