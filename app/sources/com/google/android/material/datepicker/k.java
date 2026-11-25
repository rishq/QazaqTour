package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.qazaqtour.qazaqtour.R;
import defpackage.da20;
import defpackage.k530;
import defpackage.sal;
import defpackage.vjs;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends androidx.recyclerview.widget.c {
    public final CalendarConstraints b;
    public final DateSelector c;
    public final c d;
    public final int e;

    public k(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, c cVar) {
        Month month = calendarConstraints.b;
        Month month2 = calendarConstraints.c;
        Month month3 = calendarConstraints.e;
        if (month.compareTo(month3) > 0) {
            k530.l("firstPage cannot be after currentPage");
            throw null;
        }
        if (month3.compareTo(month2) > 0) {
            k530.l("currentPage cannot be after lastPage");
            throw null;
        }
        this.e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i.g) + (MaterialDatePicker.e0(android.R.attr.windowFullscreen, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.b = calendarConstraints;
        this.c = dateSelector;
        this.d = cVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.g;
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        Calendar calendarB = da20.b(this.b.b.b);
        calendarB.add(2, i);
        return new Month(calendarB).b.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(androidx.recyclerview.widget.h hVar, int i) {
        sal salVar = (sal) hVar;
        CalendarConstraints calendarConstraints = this.b;
        Calendar calendarB = da20.b(calendarConstraints.b.b);
        calendarB.add(2, i);
        Month month = new Month(calendarB);
        salVar.a.setText(month.h());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) salVar.b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().b)) {
            i iVar = new i(month, this.c, calendarConstraints);
            materialCalendarGridView.setNumColumns(month.e);
            materialCalendarGridView.setAdapter((ListAdapter) iVar);
        } else {
            materialCalendarGridView.invalidate();
            i iVarA = materialCalendarGridView.a();
            DateSelector dateSelector = iVarA.c;
            Iterator it = iVarA.d.iterator();
            while (it.hasNext()) {
                iVarA.d(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            if (dateSelector != null) {
                SingleDateSelector singleDateSelector = (SingleDateSelector) dateSelector;
                Iterator it2 = singleDateSelector.a().iterator();
                while (it2.hasNext()) {
                    iVarA.d(materialCalendarGridView, ((Long) it2.next()).longValue());
                }
                iVarA.d = singleDateSelector.a();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new j(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.c
    public final androidx.recyclerview.widget.h onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.e0(android.R.attr.windowFullscreen, viewGroup.getContext())) {
            return new sal(linearLayout, false);
        }
        linearLayout.setLayoutParams(new vjs(-1, this.e));
        return new sal(linearLayout, true);
    }
}
