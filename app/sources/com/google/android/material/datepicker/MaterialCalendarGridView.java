package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import ch.qos.logback.classic.Level;
import defpackage.da20;
import defpackage.e2p;
import defpackage.ga20;
import defpackage.i1f;
import defpackage.m45;
import defpackage.tj20;
import defpackage.us9;
import defpackage.uy2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class MaterialCalendarGridView extends GridView {
    public final Calendar b;
    public final boolean c;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = da20.d(null);
        if (MaterialDatePicker.e0(R.attr.windowFullscreen, getContext())) {
            setNextFocusLeftId(com.qazaqtour.qazaqtour.R.id.cancel_button);
            setNextFocusRightId(com.qazaqtour.qazaqtour.R.id.confirm_button);
        }
        this.c = MaterialDatePicker.e0(com.qazaqtour.qazaqtour.R.attr.nestedScrollable, getContext());
        tj20.o(this, new us9((byte) 2));
    }

    public final i a() {
        return (i) super.getAdapter();
    }

    public final View b(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (i) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((i) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iE;
        int width;
        int iE2;
        int width2;
        int i;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        i iVar = (i) super.getAdapter();
        DateSelector dateSelector = iVar.c;
        m45 m45Var = iVar.e;
        Month month = iVar.b;
        int i2 = month.e;
        int iMax = Math.max(month.e(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(iVar.b(), materialCalendarGridView.getLastVisiblePosition());
        Long item = iVar.getItem(iMax);
        Long item2 = iVar.getItem(iMin);
        ((SingleDateSelector) dateSelector).getClass();
        Iterator it = new ArrayList().iterator();
        while (it.hasNext()) {
            e2p e2pVar = (e2p) it.next();
            Object obj = e2pVar.a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (e2pVar.b != null) {
                Long l = (Long) obj;
                long jLongValue = l.longValue();
                Long l2 = (Long) e2pVar.b;
                long jLongValue2 = l2.longValue();
                if (item == null || item2 == null || l.longValue() > item2.longValue() || l2.longValue() < item.longValue()) {
                    materialCalendarGridView = this;
                    month = month;
                    it = it;
                    i2 = i2;
                    iVar = iVar;
                } else {
                    boolean zF = ga20.f(materialCalendarGridView);
                    long jLongValue3 = item.longValue();
                    Iterator it2 = it;
                    Calendar calendar = materialCalendarGridView.b;
                    if (jLongValue < jLongValue3) {
                        if (iMax % i2 == 0) {
                            right = 0;
                        } else {
                            right = !zF ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                        }
                        width = right;
                        iE = iMax;
                    } else {
                        calendar.setTimeInMillis(jLongValue);
                        iE = month.e() + (calendar.get(5) - 1);
                        View viewB = materialCalendarGridView.b(iE);
                        width = (viewB.getWidth() / 2) + viewB.getLeft();
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if ((iMin + 1) % i2 == 0) {
                            width2 = materialCalendarGridView.getWidth();
                        } else {
                            width2 = !zF ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                        }
                        iE2 = iMin;
                    } else {
                        calendar.setTimeInMillis(jLongValue2);
                        iE2 = month.e() + (calendar.get(5) - 1);
                        View viewB2 = materialCalendarGridView.b(iE2);
                        width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                    }
                    int itemId = (int) iVar.getItemId(iE);
                    Month month2 = month;
                    int i3 = i2;
                    int itemId2 = (int) iVar.getItemId(iE2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        i iVar2 = iVar;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View viewB3 = materialCalendarGridView.b(numColumns);
                        int top = viewB3.getTop() + ((Rect) ((uy2) m45Var.b).b).top;
                        int i4 = width2;
                        int bottom = viewB3.getBottom() - ((Rect) ((uy2) m45Var.b).b).bottom;
                        if (zF) {
                            int i5 = iE2 > numColumns2 ? 0 : i4;
                            int width4 = numColumns > iE ? getWidth() : width;
                            i = i5;
                            width3 = width4;
                        } else {
                            i = numColumns > iE ? 0 : width;
                            width3 = iE2 > numColumns2 ? getWidth() : i4;
                        }
                        canvas.drawRect(i, top, width3, bottom, (Paint) m45Var.i);
                        itemId++;
                        materialCalendarGridView = this;
                        iVar = iVar2;
                        width2 = i4;
                    }
                    materialCalendarGridView = this;
                    month = month2;
                    it = it2;
                    i2 = i3;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33) {
            setSelection(((i) super.getAdapter()).b());
        } else if (i == 130) {
            setSelection(((i) super.getAdapter()).b.e());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((i) super.getAdapter()).b.e()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((i) super.getAdapter()).b.e());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.c) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Level.ALL_INT));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof i) {
            super.setAdapter(listAdapter);
        } else {
            i1f.o("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), i.class.getCanonicalName()});
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        if (i < ((i) super.getAdapter()).b.e()) {
            super.setSelection(((i) super.getAdapter()).b.e());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (i) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }
}
