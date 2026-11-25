package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.da20;
import defpackage.e2p;
import defpackage.fks;
import defpackage.sjs;
import defpackage.uy2;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends sjs {
    public final Calendar a = da20.d(null);
    public final Calendar b = da20.d(null);
    public final /* synthetic */ MaterialCalendar c;

    public d(MaterialCalendar materialCalendar) {
        this.c = materialCalendar;
    }

    @Override // defpackage.sjs
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        if ((recyclerView.getAdapter() instanceof m) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            m mVar = (m) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.c;
            ((SingleDateSelector) materialCalendar.d).getClass();
            for (e2p e2pVar : new ArrayList()) {
                Object obj = e2pVar.a;
                if (obj != null && e2pVar.b != null) {
                    long jLongValue = ((Long) obj).longValue();
                    Calendar calendar = this.a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = ((Long) e2pVar.b).longValue();
                    Calendar calendar2 = this.b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i = calendar.get(1) - mVar.b.e.b.d;
                    int i2 = calendar2.get(1) - mVar.b.e.b.d;
                    View viewB = gridLayoutManager.B(i);
                    View viewB2 = gridLayoutManager.B(i2);
                    int i3 = gridLayoutManager.G;
                    int i4 = i / i3;
                    int i5 = i2 / i3;
                    for (int i6 = i4; i6 <= i5; i6++) {
                        View viewB3 = gridLayoutManager.B(gridLayoutManager.G * i6);
                        if (viewB3 != null) {
                            int top = viewB3.getTop() + ((Rect) ((uy2) materialCalendar.h.e).b).top;
                            int bottom = viewB3.getBottom() - ((Rect) ((uy2) materialCalendar.h.e).b).bottom;
                            canvas.drawRect(i6 == i4 ? (viewB.getWidth() / 2) + viewB.getLeft() : 0, top, i6 == i5 ? (viewB2.getWidth() / 2) + viewB2.getLeft() : recyclerView.getWidth(), bottom, (Paint) materialCalendar.h.i);
                        }
                    }
                }
            }
        }
    }
}
