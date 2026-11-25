package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.da20;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k c;
    public final /* synthetic */ MaterialCalendar d;

    public /* synthetic */ f(MaterialCalendar materialCalendar, k kVar, byte b) {
        this.b = b;
        this.d = materialCalendar;
        this.c = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        k kVar = this.c;
        MaterialCalendar materialCalendar = this.d;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                int iV0 = ((LinearLayoutManager) materialCalendar.j.getLayoutManager()).V0() + 1;
                if (iV0 < materialCalendar.j.getAdapter().getItemCount()) {
                    Calendar calendarB = da20.b(kVar.b.b.b);
                    calendarB.add(2, iV0);
                    materialCalendar.U(new Month(calendarB));
                }
                break;
            default:
                int iW0 = ((LinearLayoutManager) materialCalendar.j.getLayoutManager()).W0() - 1;
                if (iW0 >= 0) {
                    Calendar calendarB2 = da20.b(kVar.b.b.b);
                    calendarB2.add(2, iW0);
                    materialCalendar.U(new Month(calendarB2));
                }
                break;
        }
    }
}
