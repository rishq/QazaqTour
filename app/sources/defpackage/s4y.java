package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.alltrails.denali.view.DenaliTabLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s4y extends LinearLayout {
    public static final /* synthetic */ int f = 0;
    public ValueAnimator b;
    public int c;
    public float d;
    public final /* synthetic */ DenaliTabLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4y(DenaliTabLayout denaliTabLayout, Context context) {
        super(context);
        this.e = denaliTabLayout;
        this.c = -1;
        setWillNotDraw(false);
    }

    public final void a() {
        View childAt = getChildAt(this.c);
        DenaliTabLayout denaliTabLayout = this.e;
        onu onuVar = denaliTabLayout.F;
        Drawable drawable = denaliTabLayout.m;
        onuVar.getClass();
        RectF rectFI = onu.i(denaliTabLayout, childAt);
        drawable.setBounds((int) rectFI.left, drawable.getBounds().top, (int) rectFI.right, drawable.getBounds().bottom);
    }

    public final void b(int i) {
        DenaliTabLayout denaliTabLayout = this.e;
        Rect bounds = denaliTabLayout.m.getBounds();
        denaliTabLayout.m.setBounds(bounds.left, 0, bounds.right, i);
        requestLayout();
    }

    public final void c(View view, View view2, float f2) {
        DenaliTabLayout denaliTabLayout = this.e;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = denaliTabLayout.m;
            drawable.setBounds(-1, drawable.getBounds().top, -1, denaliTabLayout.m.getBounds().bottom);
        } else {
            denaliTabLayout.F.k(denaliTabLayout, view, view2, f2, denaliTabLayout.m);
        }
        WeakHashMap weakHashMap = tj20.a;
        postInvalidateOnAnimation();
    }

    public final void d(int i, int i2, boolean z) {
        View childAt = getChildAt(this.c);
        View childAt2 = getChildAt(i);
        if (childAt2 == null) {
            a();
            return;
        }
        r4y r4yVar = new r4y(this, childAt, childAt2);
        if (!z) {
            this.b.removeAllUpdateListeners();
            this.b.addUpdateListener(r4yVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.b = valueAnimator;
        valueAnimator.setInterpolator(ve1.b);
        valueAnimator.setDuration(i2);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(r4yVar);
        valueAnimator.addListener(new c73(this, i, (byte) 2));
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        DenaliTabLayout denaliTabLayout = this.e;
        int iHeight = denaliTabLayout.m.getBounds().height();
        if (iHeight < 0) {
            iHeight = denaliTabLayout.m.getIntrinsicHeight();
        }
        int i = denaliTabLayout.y;
        if (i == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i != 1) {
            height = 0;
            if (i != 2) {
                iHeight = i != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (denaliTabLayout.m.getBounds().width() > 0) {
            Rect bounds = denaliTabLayout.m.getBounds();
            denaliTabLayout.m.setBounds(bounds.left, height, bounds.right, iHeight);
            Drawable drawable = denaliTabLayout.m;
            int i2 = denaliTabLayout.n;
            if (i2 != 0) {
                drawable.setTint(i2);
            } else {
                drawable.setTintList(null);
            }
            drawable.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            a();
        } else {
            d(this.c, -1, false);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        DenaliTabLayout denaliTabLayout = this.e;
        boolean z = true;
        if (denaliTabLayout.w == 1 || denaliTabLayout.z == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) ga20.d(16, getContext())) * 2)) {
                boolean z2 = false;
                for (int i4 = 0; i4 < childCount; i4++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z2 = true;
                    }
                }
                z = z2;
            } else {
                denaliTabLayout.w = 0;
                denaliTabLayout.o(false);
            }
            if (z) {
                super.onMeasure(i, i2);
            }
        }
    }
}
