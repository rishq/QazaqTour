package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcelable;
import android.text.TextUtils;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.chip.Chip;
import defpackage.jr4;
import defpackage.juy;
import defpackage.tj20;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements jr4, juy {
    public static final String[] g = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] h = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};
    public static final String[] i = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
    public final TimePickerView b;
    public final TimeModel c;
    public float d;
    public float e;
    public boolean f = false;

    public c(TimePickerView timePickerView, TimeModel timeModel) {
        this.b = timePickerView;
        this.c = timeModel;
        if (timeModel.d == 0) {
            timePickerView.v.setVisibility(0);
        }
        timePickerView.t.h.add(this);
        timePickerView.x = this;
        timePickerView.w = this;
        timePickerView.t.p = this;
        g("%d", g);
        g("%d", h);
        g("%02d", i);
        invalidate();
    }

    @Override // defpackage.juy
    public final void a() {
        this.b.setVisibility(0);
    }

    public final int b() {
        return this.c.d == 1 ? 15 : 30;
    }

    public final void c(int i2, boolean z) {
        String[] strArr;
        boolean z2 = i2 == 12;
        TimePickerView timePickerView = this.b;
        ClockHandView clockHandView = timePickerView.t;
        Chip chip = timePickerView.s;
        Chip chip2 = timePickerView.r;
        clockHandView.c = z2;
        TimeModel timeModel = this.c;
        timeModel.g = i2;
        if (z2) {
            strArr = i;
        } else {
            strArr = timeModel.d == 1 ? h : g;
        }
        timePickerView.u.q(strArr, z2 ? R.string.material_minute_suffix : R.string.material_hour_suffix);
        timePickerView.t.b(z2 ? this.d : this.e, z);
        boolean z3 = i2 == 12;
        chip2.setChecked(z3);
        int i3 = z3 ? 2 : 0;
        WeakHashMap weakHashMap = tj20.a;
        chip2.setAccessibilityLiveRegion(i3);
        boolean z4 = i2 == 10;
        chip.setChecked(z4);
        chip.setAccessibilityLiveRegion(z4 ? 2 : 0);
        tj20.o(chip, new b(this, timePickerView.getContext(), (byte) 0));
        tj20.o(chip2, new b(this, timePickerView.getContext(), (byte) 1));
    }

    @Override // defpackage.juy
    public final void d() {
        this.b.setVisibility(8);
    }

    @Override // defpackage.jr4
    public final void e(float f, boolean z) {
        if (this.f) {
            return;
        }
        TimeModel timeModel = this.c;
        int i2 = timeModel.e;
        int i3 = timeModel.f;
        int iRound = Math.round(f);
        if (timeModel.g == 12) {
            timeModel.c((iRound + 3) / 6);
            this.d = (float) Math.floor(timeModel.f * 6);
        } else {
            timeModel.b(((b() / 2) + iRound) / b());
            this.e = b() * timeModel.a();
        }
        if (z) {
            return;
        }
        f();
        if (timeModel.f == i3 && timeModel.e == i2) {
            return;
        }
        this.b.performHapticFeedback(4);
    }

    public final void f() {
        TimeModel timeModel = this.c;
        int i2 = timeModel.h;
        int iA = timeModel.a();
        int i3 = timeModel.f;
        TimePickerView timePickerView = this.b;
        Chip chip = timePickerView.s;
        Chip chip2 = timePickerView.r;
        timePickerView.v.b(i2 == 1 ? R.id.material_clock_period_pm_button : R.id.material_clock_period_am_button, true);
        Locale locale = timePickerView.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i3));
        String str2 = String.format(locale, "%02d", Integer.valueOf(iA));
        if (!TextUtils.equals(chip2.getText(), str)) {
            chip2.setText(str);
        }
        if (TextUtils.equals(chip.getText(), str2)) {
            return;
        }
        chip.setText(str2);
    }

    public final void g(String str, String[] strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Resources resources = this.b.getResources();
            String str2 = strArr[i2];
            Parcelable.Creator<TimeModel> creator = TimeModel.CREATOR;
            strArr[i2] = String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(str2))));
        }
    }

    @Override // defpackage.juy
    public final void invalidate() {
        TimeModel timeModel = this.c;
        this.e = b() * timeModel.a();
        this.d = timeModel.f * 6;
        c(timeModel.g, false);
        f();
    }
}
