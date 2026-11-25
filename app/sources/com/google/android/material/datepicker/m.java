package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import defpackage.ac30;
import defpackage.da20;
import defpackage.m45;
import defpackage.uy2;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends androidx.recyclerview.widget.c {
    public final MaterialCalendar b;

    public m(MaterialCalendar materialCalendar) {
        this.b = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.e.f;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(androidx.recyclerview.widget.h hVar, int i) {
        ac30 ac30Var = (ac30) hVar;
        MaterialCalendar materialCalendar = this.b;
        int i2 = materialCalendar.e.b.d + i;
        String string = ac30Var.a.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        TextView textView = ac30Var.a;
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        textView.setContentDescription(String.format(string, Integer.valueOf(i2)));
        m45 m45Var = materialCalendar.h;
        Calendar calendarC = da20.c();
        uy2 uy2Var = (uy2) (calendarC.get(1) == i2 ? m45Var.g : m45Var.e);
        Iterator it = ((SingleDateSelector) materialCalendar.d).a().iterator();
        while (it.hasNext()) {
            calendarC.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarC.get(1) == i2) {
                uy2Var = (uy2) m45Var.f;
            }
        }
        uy2Var.p(textView);
        textView.setOnClickListener(new l(this, i2));
    }

    @Override // androidx.recyclerview.widget.c
    public final androidx.recyclerview.widget.h onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ac30((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
