package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.alltrails.alltrails.R;
import com.google.android.material.button.MaterialButton;
import defpackage.bb20;
import defpackage.bmk;
import defpackage.dmk;
import defpackage.fbu;
import defpackage.juy;
import defpackage.k530;
import defpackage.tj20;
import defpackage.uvr;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class MaterialTimePicker extends DialogFragment {
    public int A;
    public int B;
    public CharSequence D;
    public CharSequence F;
    public CharSequence H;
    public MaterialButton I;
    public Button J;
    public TimeModel L;
    public TimePickerView v;
    public ViewStub w;
    public c x;
    public h y;
    public juy z;
    public final LinkedHashSet r = new LinkedHashSet();
    public final LinkedHashSet s = new LinkedHashSet();
    public final LinkedHashSet t = new LinkedHashSet();
    public final LinkedHashSet u = new LinkedHashSet();
    public int C = 0;
    public int E = 0;
    public int G = 0;
    public int K = 0;
    public int M = 0;

    public static MaterialTimePicker e0(a aVar) {
        MaterialTimePicker materialTimePicker = new MaterialTimePicker();
        Bundle bundle = new Bundle();
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", aVar.a);
        bundle.putInt("TIME_PICKER_INPUT_MODE", 0);
        bundle.putInt("TIME_PICKER_TITLE_RES", 0);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
        materialTimePicker.setArguments(bundle);
        return materialTimePicker;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        Context contextRequireContext = requireContext();
        int i = this.M;
        if (i == 0) {
            TypedValue typedValueV0 = bb20.v0(R.attr.materialTimePickerTheme, requireContext());
            i = typedValueV0 == null ? 0 : typedValueV0.data;
        }
        Dialog dialog = new Dialog(contextRequireContext, i);
        Context context = dialog.getContext();
        int iX0 = bb20.x0(context, R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
        bmk bmkVar = new bmk(context, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, uvr.C, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        this.B = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.A = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        bmkVar.j(context);
        bmkVar.m(ColorStateList.valueOf(iX0));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(bmkVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = tj20.a;
        bmkVar.l(decorView.getElevation());
        return dialog;
    }

    public final int c0() {
        return this.L.e % 24;
    }

    public final int d0() {
        return this.L.f;
    }

    public final void f0(MaterialButton materialButton) {
        juy juyVar;
        Pair pair;
        if (materialButton == null || this.v == null || this.w == null) {
            return;
        }
        juy juyVar2 = this.z;
        if (juyVar2 != null) {
            juyVar2.d();
        }
        int i = this.K;
        TimePickerView timePickerView = this.v;
        ViewStub viewStub = this.w;
        if (i == 0) {
            c cVar = this.x;
            c cVar2 = cVar;
            if (cVar == null) {
                cVar2 = new c(timePickerView, this.L);
            }
            this.x = cVar2;
            juyVar = cVar2;
        } else {
            h hVar = this.y;
            if (hVar == null) {
                h hVar2 = new h((LinearLayout) viewStub.inflate(), this.L);
                this.y = hVar2;
                hVar = hVar2;
            }
            hVar.f.setChecked(false);
            hVar.g.setChecked(false);
            juyVar = this.y;
        }
        this.z = juyVar;
        juyVar.a();
        this.z.invalidate();
        int i2 = this.K;
        if (i2 == 0) {
            pair = new Pair(Integer.valueOf(this.A), Integer.valueOf(R.string.material_timepicker_text_input_mode_description));
        } else {
            if (i2 != 1) {
                k530.l(fbu.f(i2, "no icon for mode: "));
                return;
            }
            pair = new Pair(Integer.valueOf(this.B), Integer.valueOf(R.string.material_timepicker_clock_mode_description));
        }
        materialButton.setIconResource(((Integer) pair.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pair.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.L = timeModel;
        if (timeModel == null) {
            this.L = new TimeModel(0);
        }
        this.K = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.C = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.D = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.E = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.F = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.G = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.H = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.M = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R.id.material_timepicker_view);
        this.v = timePickerView;
        timePickerView.y = this;
        this.w = (ViewStub) viewGroup2.findViewById(R.id.material_textinput_timepicker);
        this.I = (MaterialButton) viewGroup2.findViewById(R.id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.header_title);
        int i = this.C;
        if (i != 0) {
            textView.setText(i);
        } else if (!TextUtils.isEmpty(this.D)) {
            textView.setText(this.D);
        }
        f0(this.I);
        Button button = (Button) viewGroup2.findViewById(R.id.material_timepicker_ok_button);
        button.setOnClickListener(new dmk(this, (byte) 0));
        int i2 = this.E;
        if (i2 != 0) {
            button.setText(i2);
        } else if (!TextUtils.isEmpty(this.F)) {
            button.setText(this.F);
        }
        Button button2 = (Button) viewGroup2.findViewById(R.id.material_timepicker_cancel_button);
        this.J = button2;
        button2.setOnClickListener(new dmk(this, (byte) 1));
        int i3 = this.G;
        if (i3 != 0) {
            this.J.setText(i3);
        } else if (!TextUtils.isEmpty(this.H)) {
            this.J.setText(this.H);
        }
        Button button3 = this.J;
        if (button3 != null) {
            button3.setVisibility(this.h ? 0 : 8);
        }
        this.I.setOnClickListener(new dmk(this, (byte) 2));
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.z = null;
        this.x = null;
        this.y = null;
        TimePickerView timePickerView = this.v;
        if (timePickerView != null) {
            timePickerView.y = null;
            this.v = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.L);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.K);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.C);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.D);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.E);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.F);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.G);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.H);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.M);
    }
}
