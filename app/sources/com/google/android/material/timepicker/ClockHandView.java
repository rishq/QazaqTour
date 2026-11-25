package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.qazaqtour.qazaqtour.R;
import defpackage.hr4;
import defpackage.ir4;
import defpackage.jr4;
import defpackage.tj20;
import defpackage.uvr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ClockHandView extends View {
    public static final /* synthetic */ int s = 0;
    public ValueAnimator b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;
    public final int g;
    public final ArrayList h;
    public final int i;
    public final float j;
    public final Paint k;
    public final RectF l;
    public final int m;
    public float n;
    public boolean o;
    public c p;
    public double q;
    public int r;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.h = new ArrayList();
        Paint paint = new Paint();
        this.k = paint;
        this.l = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.i, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.m = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.j = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = tj20.a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    public final void b(float f, boolean z) {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        byte b = 0;
        if (!z) {
            c(f, false);
            return;
        }
        float f2 = this.n;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.b.addUpdateListener(new hr4(this, b));
        this.b.addListener(new ir4());
        this.b.start();
    }

    public final void c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.n = f2;
        this.q = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.r * ((float) Math.cos(this.q))) + (getWidth() / 2);
        float fSin = (this.r * ((float) Math.sin(this.q))) + height;
        float f3 = this.i;
        this.l.set(fCos - f3, fSin - f3, fCos + f3, fSin + f3);
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((jr4) it.next()).e(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float fCos = (this.r * ((float) Math.cos(this.q))) + f;
        float f2 = height;
        float fSin = (this.r * ((float) Math.sin(this.q))) + f2;
        Paint paint = this.k;
        paint.setStrokeWidth(0.0f);
        int i = this.i;
        canvas.drawCircle(fCos, fSin, i, paint);
        double dSin = Math.sin(this.q);
        double dCos = Math.cos(this.q);
        double d = this.r - i;
        paint.setStrokeWidth(this.m);
        canvas.drawLine(f, f2, width + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f2, this.j, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b(this.n, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        c cVar;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.d = x;
            this.e = y;
            this.f = true;
            this.o = false;
            z = true;
            z2 = false;
            z3 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.d);
            int i2 = (int) (y - this.e);
            this.f = (i2 * i2) + (i * i) > this.g;
            z3 = this.o;
            z2 = actionMasked == 1;
            z = false;
        } else {
            z2 = false;
            z3 = false;
            z = false;
        }
        boolean z5 = this.o;
        float fA = a(x, y);
        boolean z6 = this.n != fA;
        if (z && z6) {
            z4 = true;
        } else if (z6 || z3) {
            b(fA, z2 && this.c);
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z7 = z4 | z5;
        this.o = z7;
        if (z7 && z2 && (cVar = this.p) != null) {
            TimeModel timeModel = cVar.c;
            TimePickerView timePickerView = cVar.b;
            float fA2 = a(x, y);
            boolean z8 = this.f;
            cVar.f = true;
            int i3 = timeModel.f;
            int i4 = timeModel.e;
            if (timeModel.g == 10) {
                timePickerView.t.b(cVar.e, false);
                AccessibilityManager accessibilityManager = (AccessibilityManager) timePickerView.getContext().getSystemService(AccessibilityManager.class);
                if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                    cVar.c(12, true);
                }
            } else {
                int iRound = Math.round(fA2);
                if (!z8) {
                    timeModel.c(((iRound + 15) / 30) * 5);
                    cVar.d = timeModel.f * 6;
                }
                timePickerView.t.b(cVar.d, z8);
            }
            cVar.f = false;
            cVar.f();
            if (timeModel.f != i3 || timeModel.e != i4) {
                timePickerView.performHapticFeedback(4);
            }
        }
        return true;
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
