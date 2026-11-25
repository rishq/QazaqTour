package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.da20;
import defpackage.zjs;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends zjs {
    public final /* synthetic */ k a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ MaterialCalendar c;

    public e(MaterialCalendar materialCalendar, k kVar, MaterialButton materialButton) {
        this.c = materialCalendar;
        this.a = kVar;
        this.b = materialButton;
    }

    @Override // defpackage.zjs
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // defpackage.zjs
    public final void b(RecyclerView recyclerView, int i, int i2) {
        CalendarConstraints calendarConstraints = this.a.b;
        MaterialCalendar materialCalendar = this.c;
        RecyclerView recyclerView2 = materialCalendar.j;
        int iV0 = i < 0 ? ((LinearLayoutManager) recyclerView2.getLayoutManager()).V0() : ((LinearLayoutManager) recyclerView2.getLayoutManager()).W0();
        Calendar calendarB = da20.b(calendarConstraints.b.b);
        calendarB.add(2, iV0);
        materialCalendar.f = new Month(calendarB);
        Calendar calendarB2 = da20.b(calendarConstraints.b.b);
        calendarB2.add(2, iV0);
        this.b.setText(new Month(calendarB2).h());
    }
}
