package defpackage;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.classic.Level;
import com.google.android.material.appbar.AppBarLayout;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gkf extends rl20 {
    public final Rect c;
    public final Rect d;
    public int e;
    public int f;

    public gkf() {
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }

    @Override // defpackage.dm6
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        AppBarLayout appBarLayoutY;
        i530 lastWindowInsets;
        int i4 = view.getLayoutParams().height;
        if ((i4 != -1 && i4 != -2) || (appBarLayoutY = AppBarLayout.ScrollingViewBehavior.y(coordinatorLayout.k(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size > 0) {
            WeakHashMap weakHashMap = tj20.a;
            if (appBarLayoutY.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.s(i, i2, View.MeasureSpec.makeMeasureSpec((appBarLayoutY.getTotalScrollRange() + size) - appBarLayoutY.getMeasuredHeight(), i4 == -1 ? Pow2.MAX_POW2 : Level.ALL_INT), view);
        return true;
    }

    @Override // defpackage.rl20
    public final void w(CoordinatorLayout coordinatorLayout, View view, int i) {
        AppBarLayout appBarLayoutY = AppBarLayout.ScrollingViewBehavior.y(coordinatorLayout.k(view));
        if (appBarLayoutY == null) {
            coordinatorLayout.r(view, i);
            this.e = 0;
            return;
        }
        gm6 gm6Var = (gm6) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) gm6Var).leftMargin;
        int bottom = appBarLayoutY.getBottom() + ((ViewGroup.MarginLayoutParams) gm6Var).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) gm6Var).rightMargin;
        int bottom2 = ((appBarLayoutY.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) gm6Var).bottomMargin;
        Rect rect = this.c;
        rect.set(paddingLeft, bottom, width, bottom2);
        i530 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i2 = gm6Var.c;
        if (i2 == 0) {
            i2 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.d;
        Gravity.apply(i2, measuredWidth, measuredHeight, rect, rect2, i);
        int iX = x(appBarLayoutY);
        view.layout(rect2.left, rect2.top - iX, rect2.right, rect2.bottom - iX);
        this.e = rect2.top - appBarLayoutY.getBottom();
    }

    public final int x(View view) {
        int i;
        if (this.f == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            dm6 dm6Var = ((gm6) appBarLayout.getLayoutParams()).a;
            int iX = dm6Var instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) dm6Var).x() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iX > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = (iX / i) + 1.0f;
            }
        }
        int i2 = this.f;
        return o41.j((int) (f * i2), 0, i2);
    }

    public gkf(int i) {
        super(0);
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }
}
