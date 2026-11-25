package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import defpackage.a8;
import defpackage.bmk;
import defpackage.gr4;
import defpackage.h73;
import defpackage.h86;
import defpackage.j740;
import defpackage.jr4;
import defpackage.l86;
import defpackage.q6s;
import defpackage.szr;
import defpackage.tj20;
import defpackage.uvr;
import defpackage.vd;
import defpackage.xws;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ClockFaceView extends ConstraintLayout implements jr4 {
    public final float[] A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public String[] F;
    public float G;
    public final ColorStateList H;
    public final vd r;
    public int s;
    public final bmk t;
    public final ClockHandView u;
    public final Rect v;
    public final RectF w;
    public final SparseArray x;
    public final h73 y;
    public final int[] z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        bmk bmkVar = new bmk();
        this.t = bmkVar;
        xws xwsVar = new xws(0.5f);
        q6s q6sVarG = bmkVar.b.a.g();
        q6sVarG.e = xwsVar;
        q6sVarG.f = xwsVar;
        q6sVarG.g = xwsVar;
        q6sVarG.h = xwsVar;
        bmkVar.setShapeAppearanceModel(q6sVarG.a());
        this.t.m(ColorStateList.valueOf(-1));
        bmk bmkVar2 = this.t;
        WeakHashMap weakHashMap = tj20.a;
        setBackground(bmkVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.H, R.attr.materialClockStyle, 0);
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.r = new vd(this, (byte) 20);
        typedArrayObtainStyledAttributes.recycle();
        this.v = new Rect();
        this.w = new RectF();
        this.x = new SparseArray();
        this.A = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, uvr.h, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = j740.A(context, typedArrayObtainStyledAttributes2, 1);
        this.H = colorStateListA;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.u = clockHandView;
        this.B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.z = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.h.add(this);
        int defaultColor = szr.v(R.color.material_timepicker_clockface, context).getDefaultColor();
        ColorStateList colorStateListA2 = j740.A(context, typedArrayObtainStyledAttributes2, 0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new gr4(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes2.recycle();
        this.y = new h73(this, (byte) 2);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        q(strArr, 0);
        this.C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.E = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = tj20.a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            vd vdVar = this.r;
            handler.removeCallbacks(vdVar);
            handler.post(vdVar);
        }
    }

    @Override // defpackage.jr4
    public final void e(float f, boolean z) {
        if (Math.abs(this.G - f) > 0.001f) {
            this.G = f;
            p();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        r();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a8.a(1, this.F.length, 1).a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.E / Math.max(Math.max(this.C / displayMetrics.heightPixels, this.D / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, Pow2.MAX_POW2);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            vd vdVar = this.r;
            handler.removeCallbacks(vdVar);
            handler.post(vdVar);
        }
    }

    public final void p() {
        RadialGradient radialGradient;
        RectF rectF = this.u.l;
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.x;
            if (i >= sparseArray.size()) {
                return;
            }
            TextView textView = (TextView) sparseArray.get(i);
            if (textView != null) {
                Rect rect = this.v;
                textView.getDrawingRect(rect);
                offsetDescendantRectToMyCoords(textView, rect);
                textView.setSelected(rectF.contains(rect.centerX(), rect.centerY()));
                RectF rectF2 = this.w;
                rectF2.set(rect);
                rectF2.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                if (RectF.intersects(rectF, rectF2)) {
                    radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.z, this.A, Shader.TileMode.CLAMP);
                } else {
                    radialGradient = null;
                }
                textView.getPaint().setShader(radialGradient);
                textView.invalidate();
            }
            i++;
        }
    }

    public final void q(String[] strArr, int i) {
        this.F = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        SparseArray sparseArray = this.x;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < Math.max(this.F.length, size); i2++) {
            TextView textView = (TextView) sparseArray.get(i2);
            if (i2 >= this.F.length) {
                removeView(textView);
                sparseArray.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.F[i2]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i2));
                tj20.o(textView, this.y);
                textView.setTextColor(this.H);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.F[i2]));
                }
            }
        }
    }

    public final void r() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if ("skip".equals(getChildAt(i2).getTag())) {
                i++;
            }
        }
        l86 l86Var = new l86();
        l86Var.f(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i4 = this.s;
                h86 h86Var = l86Var.i(id).e;
                h86Var.A = R.id.circle_center;
                h86Var.B = i4;
                h86Var.C = f;
                f = (360.0f / (childCount - i)) + f;
            }
        }
        l86Var.b(this);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.t.m(ColorStateList.valueOf(i));
    }

    public ClockFaceView(Context context) {
        this(context, null);
    }
}
