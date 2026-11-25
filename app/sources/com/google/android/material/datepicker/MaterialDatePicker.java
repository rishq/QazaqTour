package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a930;
import defpackage.ak3;
import defpackage.bb20;
import defpackage.bmk;
import defpackage.c6j;
import defpackage.cn1;
import defpackage.da20;
import defpackage.j530;
import defpackage.l530;
import defpackage.lj20;
import defpackage.m530;
import defpackage.nlk;
import defpackage.olk;
import defpackage.qpy;
import defpackage.roy;
import defpackage.tj20;
import defpackage.yng;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class MaterialDatePicker<S> extends DialogFragment {
    public int A;
    public CharSequence B;
    public boolean C;
    public int D;
    public int E;
    public CharSequence F;
    public int G;
    public CharSequence H;
    public TextView I;
    public CheckableImageButton J;
    public bmk K;
    public Button L;
    public boolean M;
    public final LinkedHashSet r = new LinkedHashSet();
    public final LinkedHashSet s = new LinkedHashSet();
    public final LinkedHashSet t = new LinkedHashSet();
    public final LinkedHashSet u = new LinkedHashSet();
    public int v;
    public DateSelector w;
    public PickerFragment x;
    public CalendarConstraints y;
    public MaterialCalendar z;

    public static int d0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Month month = new Month(da20.c());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding);
        int i = month.e;
        return ((i - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i) + (dimensionPixelOffset * 2);
    }

    public static boolean e0(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(bb20.x0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int iX0 = this.v;
        if (iX0 == 0) {
            ((SingleDateSelector) c0()).getClass();
            iX0 = bb20.x0(contextRequireContext2, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
        }
        Dialog dialog = new Dialog(contextRequireContext, iX0);
        Context context = dialog.getContext();
        this.C = e0(android.R.attr.windowFullscreen, context);
        int iX1 = bb20.x0(context, R.attr.colorSurface, MaterialDatePicker.class.getCanonicalName());
        bmk bmkVar = new bmk(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        this.K = bmkVar;
        bmkVar.j(context);
        this.K.m(ColorStateList.valueOf(iX1));
        bmk bmkVar2 = this.K;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = tj20.a;
        bmkVar2.l(decorView.getElevation());
        return dialog;
    }

    public final DateSelector c0() {
        DateSelector dateSelector = this.w;
        if (dateSelector != null) {
            return dateSelector;
        }
        DateSelector dateSelector2 = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        this.w = dateSelector2;
        return dateSelector2;
    }

    public final void f0() {
        Context contextRequireContext = requireContext();
        int iX0 = this.v;
        if (iX0 == 0) {
            ((SingleDateSelector) c0()).getClass();
            iX0 = bb20.x0(contextRequireContext, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
        }
        DateSelector dateSelectorC0 = c0();
        CalendarConstraints calendarConstraints = this.y;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iX0);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelectorC0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.e);
        materialCalendar.setArguments(bundle);
        this.z = materialCalendar;
        PickerFragment pickerFragment = materialCalendar;
        if (this.J.e) {
            DateSelector dateSelectorC1 = c0();
            CalendarConstraints calendarConstraints2 = this.y;
            MaterialTextInputPicker materialTextInputPicker = new MaterialTextInputPicker();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iX0);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelectorC1);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            materialTextInputPicker.setArguments(bundle2);
            pickerFragment = materialTextInputPicker;
        }
        this.x = pickerFragment;
        g0();
        y childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.n(R.id.mtrl_calendar_frame, this.x, null);
        aVar.i();
        this.x.T(new olk(this));
    }

    public final void g0() {
        String string;
        DateSelector dateSelectorC0 = c0();
        Context context = getContext();
        SingleDateSelector singleDateSelector = (SingleDateSelector) dateSelectorC0;
        singleDateSelector.getClass();
        Resources resources = context.getResources();
        Long l = singleDateSelector.b;
        if (l == null) {
            string = resources.getString(R.string.mtrl_picker_date_header_unselected);
        } else {
            long jLongValue = l.longValue();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = da20.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMd", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            string = resources.getString(R.string.mtrl_picker_date_header_selected, instanceForSkeleton.format(new Date(jLongValue)));
        }
        this.I.setContentDescription(String.format(getString(R.string.mtrl_picker_announce_current_selection), string));
        this.I.setText(string);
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
        this.v = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.w = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.y = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.A = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.B = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.D = bundle.getInt("INPUT_MODE_KEY");
        this.E = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.F = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.G = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.H = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.C ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.C) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(d0(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(d0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.I = textView;
        WeakHashMap weakHashMap = tj20.a;
        byte b = 1;
        textView.setAccessibilityLiveRegion(1);
        this.J = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.B;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.A);
        }
        this.J.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.J;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, cn1.Q(context, R.drawable.material_ic_calendar_black_24dp));
        byte b2 = 0;
        stateListDrawable.addState(new int[0], cn1.Q(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.J.setChecked(this.D != 0);
        tj20.o(this.J, null);
        CheckableImageButton checkableImageButton2 = this.J;
        this.J.setContentDescription(checkableImageButton2.e ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.J.setOnClickListener(new nlk(this, (byte) 2));
        this.L = (Button) viewInflate.findViewById(R.id.confirm_button);
        boolean z = ((SingleDateSelector) c0()).b != null;
        Button button = this.L;
        if (z) {
            button.setEnabled(true);
        } else {
            button.setEnabled(false);
        }
        this.L.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence2 = this.F;
        if (charSequence2 != null) {
            this.L.setText(charSequence2);
        } else {
            int i = this.E;
            if (i != 0) {
                this.L.setText(i);
            }
        }
        this.L.setOnClickListener(new nlk(this, b2));
        Button button2 = (Button) viewInflate.findViewById(R.id.cancel_button);
        button2.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.H;
        if (charSequence3 != null) {
            button2.setText(charSequence3);
        } else {
            int i2 = this.G;
            if (i2 != 0) {
                button2.setText(i2);
            }
        }
        button2.setOnClickListener(new nlk(this, b));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.v);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.w);
        CalendarConstraints calendarConstraints = this.y;
        a aVar = new a();
        aVar.a = a.e;
        aVar.b = a.f;
        aVar.d = new DateValidatorPointForward(Long.MIN_VALUE);
        aVar.a = calendarConstraints.b.g;
        aVar.b = calendarConstraints.c.g;
        aVar.c = Long.valueOf(calendarConstraints.e.g);
        aVar.d = calendarConstraints.d;
        Month month = this.z.f;
        if (month != null) {
            aVar.c = Long.valueOf(month.g);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.A);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.B);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.E);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.F);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.G);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.H);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        qpy l530Var;
        super.onStart();
        Window window = Y().getWindow();
        if (this.C) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.K);
            if (!this.M) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                Integer numValueOf = viewFindViewById.getBackground() instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) viewFindViewById.getBackground()).getColor()) : null;
                boolean z = numValueOf == null || numValueOf.intValue() == 0;
                TypedValue typedValueV0 = bb20.v0(android.R.attr.colorBackground, window.getContext());
                int i = typedValueV0 != null ? typedValueV0.data : -16777216;
                if (z) {
                    numValueOf = Integer.valueOf(i);
                }
                roy.n(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean z2 = a930.I(0) || a930.I(numValueOf.intValue());
                boolean z3 = a930.I(0) || a930.I(i);
                c6j c6jVar = new c6j(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    l530Var = new m530(window, c6jVar);
                } else {
                    l530Var = i2 >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
                }
                l530Var.g(z2);
                l530Var.f(z3);
                ak3 ak3Var = new ak3(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = tj20.a;
                lj20.c(viewFindViewById, ak3Var);
                this.M = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.K, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new yng(Y(), rect));
        }
        f0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        this.x.b.clear();
        super.onStop();
    }
}
