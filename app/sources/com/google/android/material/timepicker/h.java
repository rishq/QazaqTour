package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.InputFilter;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.juy;
import defpackage.omk;
import defpackage.tj20;
import defpackage.zb;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements juy {
    public final LinearLayout b;
    public final TimeModel c;
    public final e d;
    public final e e;
    public final ChipTextInputComboView f;
    public final ChipTextInputComboView g;
    public final EditText h;
    public final EditText i;
    public final MaterialButtonToggleGroup j;

    public h(LinearLayout linearLayout, TimeModel timeModel) {
        e eVar = new e(this, (byte) 0);
        this.d = eVar;
        e eVar2 = new e(this, (byte) 1);
        this.e = eVar2;
        this.b = linearLayout;
        this.c = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_minute_text_input);
        this.f = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_hour_text_input);
        this.g = chipTextInputComboView2;
        View viewFindViewById = chipTextInputComboView.findViewById(R.id.material_label);
        TextInputLayout textInputLayout = chipTextInputComboView.c;
        View viewFindViewById2 = chipTextInputComboView2.findViewById(R.id.material_label);
        TextInputLayout textInputLayout2 = chipTextInputComboView2.c;
        ((TextView) viewFindViewById).setText(resources.getString(R.string.material_timepicker_minute));
        ((TextView) viewFindViewById2).setText(resources.getString(R.string.material_timepicker_hour));
        chipTextInputComboView.setTag(R.id.selection_type, 12);
        chipTextInputComboView2.setTag(R.id.selection_type, 10);
        if (timeModel.d == 0) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) linearLayout.findViewById(R.id.material_clock_period_toggle);
            this.j = materialButtonToggleGroup;
            materialButtonToggleGroup.d.add(new g(this, (byte) 0));
            this.j.setVisibility(0);
            e();
        }
        zb zbVar = new zb(this, (byte) 12);
        chipTextInputComboView2.setOnClickListener(zbVar);
        chipTextInputComboView.setOnClickListener(zbVar);
        omk omkVar = timeModel.c;
        EditText editText = chipTextInputComboView2.d;
        InputFilter[] filters = editText.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = omkVar;
        editText.setFilters(inputFilterArr);
        omk omkVar2 = timeModel.b;
        EditText editText2 = chipTextInputComboView.d;
        InputFilter[] filters2 = editText2.getFilters();
        InputFilter[] inputFilterArr2 = (InputFilter[]) Arrays.copyOf(filters2, filters2.length + 1);
        inputFilterArr2[filters2.length] = omkVar2;
        editText2.setFilters(inputFilterArr2);
        EditText editText3 = textInputLayout2.getEditText();
        this.h = editText3;
        EditText editText4 = textInputLayout.getEditText();
        this.i = editText4;
        d dVar = new d(chipTextInputComboView2, chipTextInputComboView, timeModel);
        tj20.o(chipTextInputComboView2.b, new f(linearLayout.getContext(), timeModel, (byte) 0));
        tj20.o(chipTextInputComboView.b, new f(linearLayout.getContext(), timeModel, (byte) 1));
        editText3.addTextChangedListener(eVar2);
        editText4.addTextChangedListener(eVar);
        c(timeModel);
        EditText editText5 = textInputLayout2.getEditText();
        EditText editText6 = textInputLayout.getEditText();
        editText5.setImeOptions(268435461);
        editText6.setImeOptions(268435462);
        editText5.setOnEditorActionListener(dVar);
        editText5.setOnKeyListener(dVar);
        editText6.setOnKeyListener(dVar);
    }

    @Override // defpackage.juy
    public final void a() {
        this.b.setVisibility(0);
    }

    public final void b(int i) {
        this.c.g = i;
        this.f.setChecked(i == 12);
        this.g.setChecked(i == 10);
        e();
    }

    public final void c(TimeModel timeModel) {
        EditText editText = this.h;
        e eVar = this.e;
        editText.removeTextChangedListener(eVar);
        EditText editText2 = this.i;
        e eVar2 = this.d;
        editText2.removeTextChangedListener(eVar2);
        Locale locale = this.b.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(timeModel.f));
        String str2 = String.format(locale, "%02d", Integer.valueOf(timeModel.a()));
        this.f.a(str);
        this.g.a(str2);
        editText.addTextChangedListener(eVar);
        editText2.addTextChangedListener(eVar2);
        e();
    }

    @Override // defpackage.juy
    public final void d() {
        LinearLayout linearLayout = this.b;
        View focusedChild = linearLayout.getFocusedChild();
        if (focusedChild == null) {
            linearLayout.setVisibility(8);
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) linearLayout.getContext().getSystemService(InputMethodManager.class);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        linearLayout.setVisibility(8);
    }

    public final void e() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.j;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.b(this.c.h == 0 ? R.id.material_clock_period_am_button : R.id.material_clock_period_pm_button, true);
    }

    @Override // defpackage.juy
    public final void invalidate() {
        c(this.c);
    }
}
