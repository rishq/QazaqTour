package com.google.android.material.datepicker;

import android.os.Parcelable;
import android.text.TextUtils;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.d660;
import defpackage.npy;
import defpackage.sew;
import defpackage.xd8;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends npy {
    public final TextInputLayout b;
    public final SimpleDateFormat c;
    public final CalendarConstraints d;
    public final String e;
    public final d660 f;
    public xd8 g;

    public b(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.c = simpleDateFormat;
        this.b = textInputLayout;
        this.d = calendarConstraints;
        this.e = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.f = new d660(this, str, false, (byte) 3);
    }

    @Override // defpackage.npy, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CalendarConstraints calendarConstraints = this.d;
        TextInputLayout textInputLayout = this.b;
        d660 d660Var = this.f;
        textInputLayout.removeCallbacks(d660Var);
        textInputLayout.removeCallbacks(this.g);
        textInputLayout.setError(null);
        sew sewVar = (sew) this;
        Parcelable.Creator<SingleDateSelector> creator = SingleDateSelector.CREATOR;
        sewVar.i.b = null;
        sewVar.h.b(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.c.parse(charSequence.toString());
            textInputLayout.setError(null);
            long time = date.getTime();
            byte b = 0;
            if ((time >= ((DateValidatorPointForward) calendarConstraints.d).b) && calendarConstraints.b.g(1) <= time) {
                Month month = calendarConstraints.c;
                if (time <= month.g(month.f)) {
                    Long lValueOf = Long.valueOf(date.getTime());
                    sew sewVar2 = (sew) this;
                    sewVar2.i.b = lValueOf;
                    sewVar2.h.b(lValueOf);
                    return;
                }
            }
            xd8 xd8Var = new xd8(this, time, b);
            this.g = xd8Var;
            textInputLayout.postDelayed(xd8Var, 1000L);
        } catch (ParseException unused) {
            textInputLayout.postDelayed(d660Var, 1000L);
        }
    }
}
