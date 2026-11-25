package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pr8 extends View implements zty {
    public final float A;
    public int B;
    public long C;
    public int D;
    public Rect E;
    public final ValueAnimator F;
    public float G;
    public boolean H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public long M;
    public int N;
    public long[] O;
    public boolean[] P;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Drawable l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final StringBuilder v;
    public final Formatter w;
    public final ig5 x;
    public final CopyOnWriteArraySet y;
    public final Point z;

    public pr8(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        this.e = new Rect();
        Paint paint = new Paint();
        this.f = paint;
        Paint paint2 = new Paint();
        this.g = paint2;
        Paint paint3 = new Paint();
        this.h = paint3;
        Paint paint4 = new Paint();
        this.i = paint4;
        Paint paint5 = new Paint();
        this.j = paint5;
        Paint paint6 = new Paint();
        this.k = paint6;
        paint6.setAntiAlias(true);
        this.y = new CopyOnWriteArraySet();
        this.z = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.A = f;
        this.u = a(-50, f);
        int iA = a(4, f);
        int iA2 = a(26, f);
        int iA3 = a(4, f);
        int iA4 = a(12, f);
        int iA5 = a(0, f);
        int iA6 = a(16, f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, iwr.b, 0, R.style.ExoStyledControls_TimeBar);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(10);
                this.l = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    iA2 = Math.max(drawable.getMinimumHeight(), iA2);
                }
                this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iA);
                this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, iA2);
                this.o = typedArrayObtainStyledAttributes.getInt(2, 0);
                this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iA3);
                iA4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, iA4);
                this.q = iA4;
                iA5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, iA5);
                this.r = iA5;
                iA6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, iA6);
                this.s = iA6;
                int i = typedArrayObtainStyledAttributes.getInt(6, -1);
                int i2 = typedArrayObtainStyledAttributes.getInt(7, -1);
                int i3 = typedArrayObtainStyledAttributes.getInt(4, -855638017);
                int i4 = typedArrayObtainStyledAttributes.getInt(13, 872415231);
                int i5 = typedArrayObtainStyledAttributes.getInt(0, -1291845888);
                int i6 = typedArrayObtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i);
                paint6.setColor(i2);
                paint2.setColor(i3);
                paint3.setColor(i4);
                paint4.setColor(i5);
                paint5.setColor(i6);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.m = iA;
            this.n = iA2;
            this.o = 0;
            this.p = iA3;
            this.q = iA4;
            this.r = iA5;
            this.s = iA6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.l = null;
        }
        StringBuilder sb = new StringBuilder();
        this.v = sb;
        this.w = new Formatter(sb, Locale.getDefault());
        this.x = new ig5((Object) this, (byte) 14);
        Drawable drawable2 = this.l;
        if (drawable2 != null) {
            this.t = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.t = (Math.max(iA5, Math.max(iA4, iA6)) + 1) / 2;
        }
        this.G = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.F = valueAnimator;
        valueAnimator.addUpdateListener(new or8(this, (byte) 0));
        this.K = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.B = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int a(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.C;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.K;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / ((long) this.B);
    }

    private String getProgressText() {
        return va20.F(this.v, this.w, this.L);
    }

    private long getScrubberPosition() {
        Rect rect = this.c;
        if (rect.width() <= 0 || this.K == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.e.width()) * this.K) / ((long) rect.width());
    }

    public final boolean b(long j) {
        long j2 = this.K;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.I ? this.J : this.L;
        long jK = va20.k(j3 + j, 0L, j2);
        if (jK == j3) {
            return false;
        }
        if (this.I) {
            f(jK);
        } else {
            c(jK);
        }
        e();
        return true;
    }

    public final void c(long j) {
        this.J = j;
        this.I = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            kiq kiqVar = ((biq) it.next()).b;
            kiqVar.U1 = true;
            TextView textView = kiqVar.L;
            if (textView != null) {
                textView.setText(va20.F(kiqVar.N, kiqVar.O, j));
            }
            kiqVar.b.f();
            zhq zhqVar = kiqVar.O1;
            if (zhqVar != null && kiqVar.W1) {
                if (kiqVar.h(zhqVar)) {
                    try {
                        Method method = kiqVar.g;
                        method.getClass();
                        method.invoke(kiqVar.O1, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        i1f.q(e);
                        return;
                    }
                } else if (kiqVar.g(kiqVar.O1)) {
                    try {
                        Method method2 = kiqVar.j;
                        method2.getClass();
                        method2.invoke(kiqVar.O1, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        i1f.q(e2);
                        return;
                    }
                } else {
                    StringBuilder sb = new StringBuilder("Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=");
                    zhq zhqVar2 = kiqVar.O1;
                    zhqVar2.getClass();
                    sb.append(zhqVar2.getClass());
                    sm30.I("PlayerControlView", sb.toString());
                }
            }
            if (kiqVar.j(kiqVar.O1)) {
                kiqVar.l(kiqVar.O1, j);
            }
        }
    }

    public final void d(boolean z) {
        removeCallbacks(this.x);
        this.I = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        for (biq biqVar : this.y) {
            long j = this.J;
            kiq kiqVar = biqVar.b;
            kiqVar.U1 = false;
            zhq zhqVar = kiqVar.O1;
            if (zhqVar != null) {
                if (!z) {
                    kiqVar.l(zhqVar, j);
                }
                if (kiqVar.h(kiqVar.O1)) {
                    try {
                        Method method = kiqVar.g;
                        method.getClass();
                        method.invoke(kiqVar.O1, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        i1f.q(e);
                        return;
                    }
                } else if (kiqVar.g(kiqVar.O1)) {
                    try {
                        Method method2 = kiqVar.j;
                        method2.getClass();
                        method2.invoke(kiqVar.O1, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        i1f.q(e2);
                        return;
                    }
                } else {
                    continue;
                }
            }
            kiqVar.b.g();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.l;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void e() {
        Rect rect = this.d;
        Rect rect2 = this.c;
        rect.set(rect2);
        Rect rect3 = this.e;
        rect3.set(rect2);
        long j = this.I ? this.J : this.L;
        if (this.K > 0) {
            rect.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * this.M) / this.K)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * j) / this.K)), rect2.right);
        } else {
            int i = rect2.left;
            rect.right = i;
            rect3.right = i;
        }
        invalidate(this.b);
    }

    public final void f(long j) {
        if (this.J == j) {
            return;
        }
        this.J = j;
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            kiq kiqVar = ((biq) it.next()).b;
            TextView textView = kiqVar.L;
            if (textView != null) {
                textView.setText(va20.F(kiqVar.N, kiqVar.O, j));
            }
            if (kiqVar.j(kiqVar.O1)) {
                kiqVar.l(kiqVar.O1, j);
            }
        }
    }

    public long getPreferredUpdateDelay() {
        int iWidth = (int) (this.c.width() / this.A);
        if (iWidth == 0) {
            return Long.MAX_VALUE;
        }
        long j = this.K;
        if (j == 0 || j == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j / ((long) iWidth);
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        canvas.save();
        Rect rect = this.c;
        int iHeight = rect.height();
        int iCenterY = rect.centerY() - (iHeight / 2);
        int i2 = iCenterY + iHeight;
        long j = this.K;
        Paint paint = this.h;
        Rect rect2 = this.e;
        if (j <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, iCenterY, rect.right, i2, paint);
        } else {
            Rect rect3 = this.d;
            int i3 = rect3.left;
            int i4 = rect3.right;
            int iMax = Math.max(Math.max(rect.left, i4), rect2.right);
            int i5 = rect.right;
            if (iMax < i5) {
                canvas.drawRect(iMax, iCenterY, i5, i2, paint);
            }
            int iMax2 = Math.max(i3, rect2.right);
            if (i4 > iMax2) {
                canvas.drawRect(iMax2, iCenterY, i4, i2, this.g);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, iCenterY, rect2.right, i2, this.f);
            }
            if (this.N != 0) {
                long[] jArr = this.O;
                jArr.getClass();
                boolean[] zArr = this.P;
                zArr.getClass();
                int i6 = this.p;
                int i7 = i6 / 2;
                int i8 = 0;
                int i9 = 0;
                while (i9 < this.N) {
                    int iMin = Math.min(rect.width() - i6, Math.max(i8, ((int) ((((long) rect.width()) * va20.k(jArr[i9], 0L, this.K)) / this.K)) - i7)) + rect.left;
                    int i10 = i9;
                    canvas.drawRect(iMin, iCenterY, iMin + i6, i2, zArr[i9] ? this.j : this.i);
                    i9 = i10 + 1;
                    i8 = i8;
                }
            }
            canvas2 = canvas;
        }
        if (this.K > 0) {
            int iJ = va20.j(rect2.right, rect2.left, rect.right);
            int iCenterY2 = rect2.centerY();
            Drawable drawable = this.l;
            if (drawable == null) {
                if (this.I || isFocused()) {
                    i = this.s;
                } else {
                    i = isEnabled() ? this.q : this.r;
                }
                canvas2.drawCircle(iJ, iCenterY2, (int) ((i * this.G) / 2.0f), this.k);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.G)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.G)) / 2;
                drawable.setBounds(iJ - intrinsicWidth, iCenterY2 - intrinsicHeight, iJ + intrinsicWidth, iCenterY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.I || z) {
            return;
        }
        d(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.K <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (b(positionIncrement)) {
                            ig5 ig5Var = this.x;
                            removeCallbacks(ig5Var);
                            postDelayed(ig5Var, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (b(positionIncrement)) {
                            ig5 ig5Var2 = this.x;
                            removeCallbacks(ig5Var2);
                            postDelayed(ig5Var2, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.I) {
                            d(false);
                            return true;
                        }
                        break;
                }
            } else if (this.I) {
                d(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingBottom;
        int paddingBottom2;
        Rect rect;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i5 - getPaddingRight();
        int i7 = this.H ? 0 : this.t;
        int i8 = this.o;
        int i9 = this.m;
        int i10 = this.n;
        if (i8 == 1) {
            paddingBottom = (i6 - getPaddingBottom()) - i10;
            paddingBottom2 = ((i6 - getPaddingBottom()) - i9) - Math.max(i7 - (i9 / 2), 0);
        } else {
            paddingBottom = (i6 - i10) / 2;
            paddingBottom2 = (i6 - i9) / 2;
        }
        Rect rect2 = this.b;
        rect2.set(paddingLeft, paddingBottom, paddingRight, i10 + paddingBottom);
        this.c.set(rect2.left + i7, paddingBottom2, rect2.right - i7, i9 + paddingBottom2);
        if (Build.VERSION.SDK_INT >= 29 && ((rect = this.E) == null || rect.width() != i5 || this.E.height() != i6)) {
            Rect rect3 = new Rect(0, 0, i5, i6);
            this.E = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        e();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.n;
        if (mode == 0) {
            size = i3;
        } else if (mode != 1073741824) {
            size = Math.min(i3, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        Drawable drawable = this.l;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.l;
        if (drawable == null || !drawable.setLayoutDirection(i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.K > 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Point point = this.z;
            point.set(x, y);
            int i = point.x;
            int i2 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.c;
            Rect rect2 = this.e;
            if (action == 0) {
                int i3 = i;
                if (this.b.contains(i3, i2)) {
                    rect2.right = va20.j(i3, rect.left, rect.right);
                    c(getScrubberPosition());
                    e();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.I) {
                    d(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.I) {
                        d(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.I) {
                if (i2 < this.u) {
                    int i4 = this.D;
                    rect2.right = va20.j(((i - i4) / 3) + i4, rect.left, rect.right);
                } else {
                    this.D = i;
                    rect2.right = va20.j(i, rect.left, rect.right);
                }
                f(getScrubberPosition());
                e();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.K <= 0) {
            return false;
        }
        if (i == 8192) {
            if (b(-getPositionIncrement())) {
                d(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (b(getPositionIncrement())) {
                d(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i) {
        this.i.setColor(i);
        invalidate(this.b);
    }

    public void setBufferedColor(int i) {
        this.g.setColor(i);
        invalidate(this.b);
    }

    public void setBufferedPosition(long j) {
        if (this.M == j) {
            return;
        }
        this.M = j;
        e();
    }

    public void setDuration(long j) {
        if (this.K == j) {
            return;
        }
        this.K = j;
        if (this.I && j == -9223372036854775807L) {
            d(true);
        }
        e();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.I || z) {
            return;
        }
        d(true);
    }

    public void setKeyCountIncrement(int i) {
        ln1.w(i > 0);
        this.B = i;
        this.C = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        ln1.w(j > 0);
        this.B = -1;
        this.C = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.j.setColor(i);
        invalidate(this.b);
    }

    public void setPlayedColor(int i) {
        this.f.setColor(i);
        invalidate(this.b);
    }

    public void setPosition(long j) {
        if (this.L == j) {
            return;
        }
        this.L = j;
        setContentDescription(getProgressText());
        e();
    }

    public void setScrubberColor(int i) {
        this.k.setColor(i);
        invalidate(this.b);
    }

    public void setUnplayedColor(int i) {
        this.h.setColor(i);
        invalidate(this.b);
    }
}
