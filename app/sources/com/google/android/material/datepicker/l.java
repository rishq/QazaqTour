package com.google.android.material.datepicker;

import android.view.View;
import defpackage.hlk;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ m c;

    public l(m mVar, int i) {
        this.c = mVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        MaterialCalendar materialCalendar = this.c.b;
        Month monthB = Month.b(this.b, materialCalendar.f.c);
        CalendarConstraints calendarConstraints = materialCalendar.e;
        Month month = calendarConstraints.c;
        Month month2 = calendarConstraints.b;
        if (monthB.compareTo(month2) < 0) {
            monthB = month2;
        } else if (monthB.compareTo(month) > 0) {
            monthB = month;
        }
        materialCalendar.U(monthB);
        materialCalendar.V(hlk.DAY);
    }
}
