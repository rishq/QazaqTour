package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.a0p;
import defpackage.glk;
import defpackage.h73;
import defpackage.hlk;
import defpackage.m45;
import defpackage.oe8;
import defpackage.olk;
import defpackage.tj20;
import defpackage.us9;
import defpackage.xw3;
import defpackage.zb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class MaterialCalendar<S> extends PickerFragment<S> {
    public int c;
    public DateSelector d;
    public CalendarConstraints e;
    public Month f;
    public hlk g;
    public m45 h;
    public RecyclerView i;
    public RecyclerView j;
    public View k;
    public View l;

    @Override // com.google.android.material.datepicker.PickerFragment
    public final void T(olk olkVar) {
        this.b.add(olkVar);
    }

    public final void U(Month month) {
        k kVar = (k) this.j.getAdapter();
        int i = kVar.b.b.i(month);
        int i2 = i - kVar.b.b.i(this.f);
        byte b = 1;
        boolean z = Math.abs(i2) > 3;
        boolean z2 = i2 > 0;
        this.f = month;
        if (z && z2) {
            this.j.m0(i - 3);
            this.j.post(new xw3(this, i, b));
            return;
        }
        RecyclerView recyclerView = this.j;
        if (!z) {
            recyclerView.post(new xw3(this, i, b));
        } else {
            recyclerView.m0(i + 3);
            this.j.post(new xw3(this, i, b));
        }
    }

    public final void V(hlk hlkVar) {
        this.g = hlkVar;
        if (hlkVar == hlk.YEAR) {
            this.i.getLayoutManager().y0(this.f.d - ((m) this.i.getAdapter()).b.e.b.d);
            this.k.setVisibility(0);
            this.l.setVisibility(8);
            return;
        }
        if (hlkVar == hlk.DAY) {
            this.k.setVisibility(8);
            this.l.setVisibility(0);
            U(this.f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.c = bundle.getInt("THEME_RES_ID_KEY");
        this.d = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.e = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.c);
        byte b = 1;
        this.h = new m45(contextThemeWrapper, (byte) 1);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.e.b;
        byte b2 = 0;
        if (MaterialDatePicker.e0(R.attr.windowFullscreen, contextThemeWrapper)) {
            i = com.alltrails.alltrails.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.alltrails.alltrails.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.alltrails.alltrails.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.alltrails.alltrails.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.alltrails.alltrails.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.alltrails.alltrails.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = i.g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.alltrails.alltrails.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.alltrails.alltrails.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.alltrails.alltrails.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.alltrails.alltrails.R.id.mtrl_calendar_days_of_week);
        tj20.o(gridView, new us9(b));
        gridView.setAdapter((ListAdapter) new oe8());
        gridView.setNumColumns(month.e);
        gridView.setEnabled(false);
        this.j = (RecyclerView) viewInflate.findViewById(com.alltrails.alltrails.R.id.mtrl_calendar_months);
        this.j.setLayoutManager(new glk(this, getContext(), i2, i2));
        this.j.setTag("MONTHS_VIEW_GROUP_TAG");
        k kVar = new k(contextThemeWrapper, this.d, this.e, new c(this));
        this.j.setAdapter(kVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.alltrails.alltrails.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.alltrails.alltrails.R.id.mtrl_calendar_year_selector_frame);
        this.i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.i.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer));
            this.i.setAdapter(new m(this));
            this.i.i(new d(this));
        }
        if (viewInflate.findViewById(com.alltrails.alltrails.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.alltrails.alltrails.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            tj20.o(materialButton, new h73(this, (byte) 5));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(com.alltrails.alltrails.R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(com.alltrails.alltrails.R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.k = viewInflate.findViewById(com.alltrails.alltrails.R.id.mtrl_calendar_year_selector_frame);
            this.l = viewInflate.findViewById(com.alltrails.alltrails.R.id.mtrl_calendar_day_selector_frame);
            V(hlk.DAY);
            materialButton.setText(this.f.h());
            this.j.j(new e(this, kVar, materialButton));
            materialButton.setOnClickListener(new zb(this, (byte) 8));
            materialButton3.setOnClickListener(new f(this, kVar, b2));
            materialButton2.setOnClickListener(new f(this, kVar, b));
        }
        if (!MaterialDatePicker.e0(R.attr.windowFullscreen, contextThemeWrapper)) {
            new a0p().a(this.j);
        }
        this.j.m0(kVar.b.b.i(this.f));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f);
    }
}
