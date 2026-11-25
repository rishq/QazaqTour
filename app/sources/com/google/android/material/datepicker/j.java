package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.o6o;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView b;
    public final /* synthetic */ k c;

    public j(k kVar, MaterialCalendarGridView materialCalendarGridView) {
        this.c = kVar;
        this.b = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.b;
        i iVarA = materialCalendarGridView.a();
        if (i < iVarA.b.e() || i > iVarA.b()) {
            return;
        }
        c cVar = this.c.d;
        Long item = materialCalendarGridView.a().getItem(i);
        long jLongValue = item.longValue();
        MaterialCalendar materialCalendar = cVar.a;
        if (jLongValue >= ((DateValidatorPointForward) materialCalendar.e.d).b) {
            ((SingleDateSelector) materialCalendar.d).b = item;
            Iterator it = materialCalendar.b.iterator();
            while (it.hasNext()) {
                ((o6o) it.next()).b(((SingleDateSelector) materialCalendar.d).b);
            }
            materialCalendar.j.getAdapter().notifyDataSetChanged();
            RecyclerView recyclerView = materialCalendar.i;
            if (recyclerView != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }
}
