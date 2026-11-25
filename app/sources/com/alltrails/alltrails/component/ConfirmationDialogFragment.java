package com.alltrails.alltrails.component;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.dialog.BaseDialogFragment;
import defpackage.bl20;
import defpackage.ek20;
import defpackage.euw;
import defpackage.hu5;
import defpackage.iaj;
import defpackage.isg;
import defpackage.tos;
import defpackage.vc9;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/alltrails/alltrails/component/ConfirmationDialogFragment;", "Lcom/alltrails/alltrails/ui/dialog/BaseDialogFragment;", "<init>", "()V", "hu5", "a", "uwm", "legacy-shared-databinding"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConfirmationDialogFragment extends BaseDialogFragment {
    public hu5 u;
    public vc9 v;
    public a w;

    @Override // com.alltrails.alltrails.ui.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        Dialog dialogX = super.X(bundle);
        Window window = dialogX.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return dialogX;
    }

    public final void c0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        requireArguments().putString("KEY_MESSAGE", str);
    }

    public final void d0(String str) {
        str.getClass();
        if (str.length() > 0) {
            requireArguments().putString("KEY_NEGATIVE_BUTTON_TEXT", str);
        }
    }

    public final void e0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        requireArguments().putString("KEY_NEUTRAL_BUTTON_TEXT", str);
    }

    public final void f0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        requireArguments().putString("KEY_POSITIVE_BUTTON_TEXT", str);
    }

    public final void g0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        requireArguments().putString("KEY_TITLE", str);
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
        ek20 ek20VarC = z68.c(layoutInflater, R.layout.dialog_confirmation, viewGroup, false);
        ek20VarC.getClass();
        vc9 vc9Var = (vc9) ek20VarC;
        this.v = vc9Var;
        vc9Var.u(this);
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("KEY_CONFIRMATION_ACTION_CODE") : 0;
        Bundle arguments2 = getArguments();
        int i2 = arguments2 != null ? arguments2.getInt("KEY_ICON_RESOURCE_ID") : 0;
        Bundle arguments3 = getArguments();
        String string = arguments3 != null ? arguments3.getString("KEY_TITLE") : null;
        Bundle arguments4 = getArguments();
        String string2 = arguments4 != null ? arguments4.getString("KEY_MESSAGE") : null;
        Bundle arguments5 = getArguments();
        String string3 = arguments5 != null ? arguments5.getString("KEY_POSITIVE_BUTTON_TEXT") : null;
        Bundle arguments6 = getArguments();
        String string4 = arguments6 != null ? arguments6.getString("KEY_NEUTRAL_BUTTON_TEXT") : null;
        Bundle arguments7 = getArguments();
        String string5 = arguments7 != null ? arguments7.getString("KEY_NEGATIVE_BUTTON_TEXT") : null;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            arguments8.getString("KEY_TAG");
        }
        a aVar = (a) euw.m((euw) iaj.g0(this).c, tos.a.b(a.class));
        this.w = aVar;
        aVar.B6(i);
        a aVar2 = this.w;
        if (aVar2 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar2.C6(i2);
        a aVar3 = this.w;
        if (aVar3 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar3.H6(string);
        a aVar4 = this.w;
        if (aVar4 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar4.D6(string2);
        a aVar5 = this.w;
        if (aVar5 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar5.G6(string3);
        a aVar6 = this.w;
        if (aVar6 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar6.E6(string5);
        a aVar7 = this.w;
        if (aVar7 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVar7.F6(string4);
        a aVar8 = this.w;
        if (aVar8 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        vc9 vc9Var2 = this.v;
        if (vc9Var2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        if (aVar8 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        vc9Var2.v(aVar8);
        vc9 vc9Var3 = this.v;
        if (vc9Var3 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        View view = vc9Var3.d;
        view.getClass();
        return view;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a extends bl20 {
        public int c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        public final void C6(int i) {
            this.c = i;
        }

        public final void D6(String str) {
            this.e = str;
        }

        public final void E6(String str) {
            this.g = str;
        }

        public final void F6(String str) {
            this.h = str;
        }

        public final void G6(String str) {
            this.f = str;
        }

        public final void H6(String str) {
            this.d = str;
        }

        public final void B6(int i) {
        }
    }
}
