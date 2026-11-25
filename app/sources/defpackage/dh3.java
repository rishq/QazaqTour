package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dh3 extends rpl {
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public boolean J;
    public final int[] K;

    public dh3(Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.F = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.G = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.H = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.I = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
        this.K = new int[5];
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = tj20.a;
                if (getLayoutDirection() == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca A[SYNTHETIC] */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin;
        int i3;
        int i4;
        dzk menu = getMenu();
        int size = View.MeasureSpec.getSize(i);
        int size2 = menu.n().size();
        int childCount = getChildCount();
        int size3 = View.MeasureSpec.getSize(i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, Pow2.MAX_POW2);
        int labelVisibilityMode = getLabelVisibilityMode();
        int i5 = this.H;
        int[] iArr = this.K;
        if (labelVisibilityMode != -1 ? labelVisibilityMode != 0 : size2 <= 3) {
            iMin = Math.min(size / (size2 != 0 ? size2 : 1), i5);
            i3 = size - (size2 * iMin);
            for (i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    iArr[i4] = iMin;
                    if (i3 > 0) {
                        iArr[i4] = iMin + 1;
                        i3--;
                    }
                } else {
                    iArr[i4] = 0;
                }
            }
        } else if (this.J) {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int iMax = this.I;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, Level.ALL_INT), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin2 = Math.min(size - (this.G * i6), Math.min(iMax, i5));
            int i7 = size - iMin2;
            int iMin3 = Math.min(i7 / (i6 != 0 ? i6 : 1), this.F);
            int i8 = i7 - (i6 * iMin3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    int i10 = i9 == getSelectedItemPosition() ? iMin2 : iMin3;
                    iArr[i9] = i10;
                    if (i8 > 0) {
                        iArr[i9] = i10 + 1;
                        i8--;
                    }
                } else {
                    iArr[i9] = 0;
                }
                i9++;
            }
        } else {
            iMin = Math.min(size / (size2 != 0 ? size2 : 1), i5);
            i3 = size - (size2 * iMin);
            while (i4 < childCount) {
                if (getChildAt(i4).getVisibility() != 8) {
                    iArr[i4] = iMin;
                    if (i3 > 0) {
                        iArr[i4] = iMin + 1;
                        i3--;
                    }
                } else {
                    iArr[i4] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(iArr[i11], Pow2.MAX_POW2), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, Pow2.MAX_POW2), 0), View.resolveSizeAndState(size3, i2, 0));
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.J = z;
    }
}
