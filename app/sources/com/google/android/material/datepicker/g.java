package com.google.android.material.datepicker;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import defpackage.da20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final SingleDateSelector a;
    public CalendarConstraints c;
    public int b = 0;
    public int d = 0;
    public String e = null;
    public int f = 0;
    public Long g = null;

    public g(SingleDateSelector singleDateSelector) {
        this.a = singleDateSelector;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    public final MaterialDatePicker a() {
        Month month;
        CalendarConstraints calendarConstraints;
        if (this.c == null) {
            this.c = new a().a();
        }
        if (this.d == 0) {
            this.d = R.string.mtrl_picker_date_header_title;
        }
        Long l = this.g;
        SingleDateSelector singleDateSelector = this.a;
        if (l != null) {
            singleDateSelector.b = Long.valueOf(da20.a(l.longValue()));
        }
        CalendarConstraints calendarConstraints2 = this.c;
        if (calendarConstraints2.e == null) {
            if (singleDateSelector.a().isEmpty()) {
                month = new Month(da20.c());
                calendarConstraints = this.c;
                if (month.compareTo(calendarConstraints.b) >= 0) {
                    month = this.c.b;
                } else {
                    month = this.c.b;
                }
            } else {
                month = Month.c(((Long) singleDateSelector.a().iterator().next()).longValue());
                CalendarConstraints calendarConstraints3 = this.c;
                if (month.compareTo(calendarConstraints3.b) < 0 || month.compareTo(calendarConstraints3.c) > 0) {
                    month = new Month(da20.c());
                    calendarConstraints = this.c;
                    if (month.compareTo(calendarConstraints.b) >= 0 || month.compareTo(calendarConstraints.c) > 0) {
                        month = this.c.b;
                    }
                }
            }
            calendarConstraints2.e = month;
        }
        MaterialDatePicker materialDatePicker = new MaterialDatePicker();
        Bundle bundle = new Bundle();
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.b);
        bundle.putParcelable("DATE_SELECTOR_KEY", singleDateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.c);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.d);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.e);
        bundle.putInt("INPUT_MODE_KEY", 0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", 0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", null);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", null);
        materialDatePicker.setArguments(bundle);
        return materialDatePicker;
    }
}
