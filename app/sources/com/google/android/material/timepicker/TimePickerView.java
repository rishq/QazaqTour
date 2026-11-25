package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import defpackage.g86;
import defpackage.h86;
import defpackage.k530;
import defpackage.l86;
import defpackage.smi;
import defpackage.tj20;
import defpackage.zb;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TimePickerView extends ConstraintLayout {
    public final Chip r;
    public final Chip s;
    public final ClockHandView t;
    public final ClockFaceView u;
    public final MaterialButtonToggleGroup v;
    public c w;
    public c x;
    public MaterialTimePicker y;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        zb zbVar = new zb(this, HttpConstants.CR);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        this.u = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.v = materialButtonToggleGroup;
        byte b = 1;
        materialButtonToggleGroup.d.add(new g(this, b));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.r = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.s = chip2;
        this.t = (ClockHandView) findViewById(R.id.material_clock_hand);
        smi smiVar = new smi(new GestureDetector(getContext(), new i(this)), b);
        chip.setOnTouchListener(smiVar);
        chip2.setOnTouchListener(smiVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(zbVar);
        chip2.setOnClickListener(zbVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            p();
        }
    }

    public final void p() {
        g86 g86Var;
        if (this.v.getVisibility() == 0) {
            l86 l86Var = new l86();
            l86Var.f(this);
            WeakHashMap weakHashMap = tj20.a;
            char c = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            Integer numValueOf = Integer.valueOf(R.id.material_clock_display);
            HashMap map = l86Var.g;
            if (map.containsKey(numValueOf) && (g86Var = (g86) map.get(Integer.valueOf(R.id.material_clock_display))) != null) {
                h86 h86Var = g86Var.e;
                switch (c) {
                    case 1:
                        h86Var.j = -1;
                        h86Var.i = -1;
                        h86Var.G = -1;
                        h86Var.N = Level.ALL_INT;
                        break;
                    case 2:
                        h86Var.l = -1;
                        h86Var.k = -1;
                        h86Var.H = -1;
                        h86Var.P = Level.ALL_INT;
                        break;
                    case 3:
                        h86Var.n = -1;
                        h86Var.m = -1;
                        h86Var.I = 0;
                        h86Var.O = Level.ALL_INT;
                        break;
                    case 4:
                        h86Var.o = -1;
                        h86Var.p = -1;
                        h86Var.J = 0;
                        h86Var.Q = Level.ALL_INT;
                        break;
                    case 5:
                        h86Var.q = -1;
                        h86Var.r = -1;
                        h86Var.s = -1;
                        h86Var.M = 0;
                        h86Var.T = Level.ALL_INT;
                        break;
                    case 6:
                        h86Var.t = -1;
                        h86Var.u = -1;
                        h86Var.L = 0;
                        h86Var.S = Level.ALL_INT;
                        break;
                    case 7:
                        h86Var.v = -1;
                        h86Var.w = -1;
                        h86Var.K = 0;
                        h86Var.R = Level.ALL_INT;
                        break;
                    case '\b':
                        h86Var.C = -1.0f;
                        h86Var.B = -1;
                        h86Var.A = -1;
                        break;
                    default:
                        k530.l("unknown constraint");
                        return;
                }
            }
            l86Var.b(this);
        }
    }

    public TimePickerView(Context context) {
        this(context, null);
    }
}
