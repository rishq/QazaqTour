package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.yb3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {
    public final Chip b;
    public final TextInputLayout c;
    public final EditText d;
    public final e e;

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(R.layout.material_time_chip, (ViewGroup) this, false);
        this.b = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(R.layout.material_time_input, (ViewGroup) this, false);
        this.c = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.d = editText;
        editText.setVisibility(4);
        e eVar = new e(this, (byte) 2);
        this.e = eVar;
        editText.addTextChangedListener(eVar);
        editText.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        addView(chip);
        addView(textInputLayout);
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    public final void a(String str) {
        Resources resources = getResources();
        Parcelable.Creator<TimeModel> creator = TimeModel.CREATOR;
        this.b.setText(String.format(resources.getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt(str))));
        EditText editText = this.d;
        if (TextUtils.isEmpty(editText.getText())) {
            return;
        }
        e eVar = this.e;
        editText.removeTextChangedListener(eVar);
        editText.setText((CharSequence) null);
        editText.addTextChangedListener(eVar);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.b.isChecked();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.d.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        Chip chip = this.b;
        chip.setChecked(z);
        int i = z ? 0 : 4;
        EditText editText = this.d;
        editText.setVisibility(i);
        chip.setVisibility(z ? 8 : 0);
        if (chip.isChecked()) {
            editText.requestFocus();
            editText.post(new yb3(editText, (byte) 2));
            if (TextUtils.isEmpty(editText.getText())) {
                return;
            }
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public final void setTag(int i, Object obj) {
        this.b.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        this.b.toggle();
    }

    public ChipTextInputComboView(Context context) {
        this(context, null);
    }
}
