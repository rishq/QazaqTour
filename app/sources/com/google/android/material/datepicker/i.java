package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import defpackage.da20;
import defpackage.m45;
import defpackage.uy2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends BaseAdapter {
    public static final int g = da20.d(null).getMaximum(4);
    public final Month b;
    public final DateSelector c;
    public ArrayList d;
    public m45 e;
    public final CalendarConstraints f;

    public i(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.b = month;
        this.c = dateSelector;
        this.f = calendarConstraints;
        this.d = ((SingleDateSelector) dateSelector).a();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        Month month = this.b;
        if (i < month.e() || i > b()) {
            return null;
        }
        return Long.valueOf(month.g((i - month.e()) + 1));
    }

    public final int b() {
        Month month = this.b;
        return (month.e() + month.f) - 1;
    }

    public final void c(TextView textView, long j) {
        uy2 uy2Var;
        if (textView == null) {
            return;
        }
        if (j >= ((DateValidatorPointForward) this.f.d).b) {
            textView.setEnabled(true);
            Iterator it = ((SingleDateSelector) this.c).a().iterator();
            while (it.hasNext()) {
                if (da20.a(j) == da20.a(((Long) it.next()).longValue())) {
                    uy2Var = (uy2) this.e.c;
                }
            }
            long timeInMillis = da20.c().getTimeInMillis();
            m45 m45Var = this.e;
            uy2Var = timeInMillis == j ? (uy2) m45Var.d : (uy2) m45Var.b;
        } else {
            textView.setEnabled(false);
            uy2Var = (uy2) this.e.h;
        }
        uy2Var.p(textView);
    }

    public final void d(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month monthC = Month.c(j);
        Month month = this.b;
        if (monthC.equals(month)) {
            Calendar calendarB = da20.b(month.b);
            calendarB.setTimeInMillis(j);
            c((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().b.e() + (calendarB.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Month month = this.b;
        return month.f + month.e();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.b.e;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.e == null) {
            this.e = new m45(context, (byte) 1);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        Month month = this.b;
        int iE = i - month.e();
        if (iE < 0 || iE >= month.f) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i2 = iE + 1;
            textView.setTag(month);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
            long jG = month.g(i2);
            if (month.d == new Month(da20.c()).d) {
                DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", Locale.getDefault());
                instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton.format(new Date(jG)));
            } else {
                DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", Locale.getDefault());
                instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton2.format(new Date(jG)));
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        c(textView, item.longValue());
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
