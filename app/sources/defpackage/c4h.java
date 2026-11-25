package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c4h {
    private static final Interpolator sDragScrollInterpolator = new b4h((byte) 0);
    private static final Interpolator sDragViewScrollCapInterpolator = new b4h((byte) 1);
    private int mCachedMaxScrollSpeed = -1;

    public static int convertToRelativeDirection(int i, int i2) {
        int i3;
        int i4 = i & 789516;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 << 2;
        } else {
            int i6 = i4 << 1;
            i5 |= (-789517) & i6;
            i3 = (i6 & 789516) << 2;
        }
        return i5 | i3;
    }

    public static int makeFlag(int i, int i2) {
        return i2 << (i * 8);
    }

    public static int makeMovementFlags(int i, int i2) {
        return makeFlag(2, i) | makeFlag(1, i2) | makeFlag(0, i2 | i);
    }

    public boolean canDropOver(RecyclerView recyclerView, h hVar, h hVar2) {
        return true;
    }

    public h chooseDropTarget(h hVar, List<h> list, int i, int i2) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int width = hVar.itemView.getWidth() + i;
        int height = hVar.itemView.getHeight() + i2;
        int left2 = i - hVar.itemView.getLeft();
        int top2 = i2 - hVar.itemView.getTop();
        int size = list.size();
        h hVar2 = null;
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            h hVar3 = list.get(i4);
            if (left2 > 0 && (right = hVar3.itemView.getRight() - width) < 0 && hVar3.itemView.getRight() > hVar.itemView.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                hVar2 = hVar3;
                i3 = iAbs4;
            }
            if (left2 < 0 && (left = hVar3.itemView.getLeft() - i) > 0 && hVar3.itemView.getLeft() < hVar.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                hVar2 = hVar3;
                i3 = iAbs3;
            }
            if (top2 < 0 && (top = hVar3.itemView.getTop() - i2) > 0 && hVar3.itemView.getTop() < hVar.itemView.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                hVar2 = hVar3;
                i3 = iAbs2;
            }
            if (top2 > 0 && (bottom = hVar3.itemView.getBottom() - height) < 0 && hVar3.itemView.getBottom() > hVar.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                hVar2 = hVar3;
                i3 = iAbs;
            }
        }
        return hVar2;
    }

    public void clearView(RecyclerView recyclerView, h hVar) {
        View view = hVar.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = tj20.a;
            view.setElevation(fFloatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public int convertToAbsoluteDirection(int i, int i2) {
        int i3;
        int i4 = i & 3158064;
        if (i4 == 0) {
            return i;
        }
        int i5 = i & (~i4);
        if (i2 == 0) {
            i3 = i4 >> 2;
        } else {
            int i6 = i4 >> 1;
            i5 |= (-3158065) & i6;
            i3 = (3158064 & i6) >> 2;
        }
        return i3 | i5;
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView, h hVar) {
        int movementFlags = getMovementFlags(recyclerView, hVar);
        WeakHashMap weakHashMap = tj20.a;
        return convertToAbsoluteDirection(movementFlags, recyclerView.getLayoutDirection());
    }

    public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
        d itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator == null) {
            return i == 8 ? 200L : 250L;
        }
        return i == 8 ? itemAnimator.e : itemAnimator.d;
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public float getMoveThreshold(h hVar) {
        return 0.5f;
    }

    public int getMovementFlags(RecyclerView recyclerView, h hVar) {
        recyclerView.getClass();
        hVar.getClass();
        o8f o8fVar = (o8f) hVar;
        int iH = o8fVar.a.h();
        o8fVar.a.getClass();
        return makeMovementFlags(iH, 0);
    }

    public float getSwipeThreshold(h hVar) {
        return 0.5f;
    }

    public boolean hasDragFlag(RecyclerView recyclerView, h hVar) {
        return (getAbsoluteMovementFlags(recyclerView, hVar) & 16711680) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
        int dimensionPixelSize = this.mCachedMaxScrollSpeed;
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            this.mCachedMaxScrollSpeed = dimensionPixelSize;
        }
        int interpolation = (int) (sDragScrollInterpolator.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f) * ((int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * dimensionPixelSize)));
        if (interpolation == 0) {
            return i2 > 0 ? 1 : -1;
        }
        return interpolation;
    }

    public boolean isItemViewSwipeEnabled() {
        return true;
    }

    public boolean isLongPressDragEnabled() {
        return false;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, h hVar, float f, float f2, int i, boolean z) {
        View view = hVar.itemView;
        if (z && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = tj20.a;
            Float fValueOf = Float.valueOf(view.getElevation());
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = tj20.a;
                    float elevation = childAt.getElevation();
                    if (elevation > f3) {
                        f3 = elevation;
                    }
                }
            }
            view.setElevation(f3 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, h hVar, float f, float f2, int i, boolean z) {
        View view = hVar.itemView;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, h hVar, List<a4h> list, int i, float f, float f2) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a4h a4hVar = list.get(i2);
            h hVar2 = a4hVar.e;
            float f3 = a4hVar.a;
            float f4 = a4hVar.c;
            if (f3 == f4) {
                a4hVar.i = hVar2.itemView.getTranslationX();
            } else {
                a4hVar.i = u.a(f4, f3, a4hVar.m, f3);
            }
            float f5 = a4hVar.b;
            float f6 = a4hVar.d;
            if (f5 == f6) {
                a4hVar.j = hVar2.itemView.getTranslationY();
            } else {
                a4hVar.j = u.a(f6, f5, a4hVar.m, f5);
            }
            int iSave = canvas.save();
            onChildDraw(canvas, recyclerView, a4hVar.e, a4hVar.i, a4hVar.j, a4hVar.f, false);
            canvas.restoreToCount(iSave);
        }
        if (hVar != null) {
            int iSave2 = canvas.save();
            onChildDraw(canvas, recyclerView, hVar, f, f2, i, true);
            canvas.restoreToCount(iSave2);
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, h hVar, List<a4h> list, int i, float f, float f2) {
        int size = list.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            a4h a4hVar = list.get(i2);
            int iSave = canvas.save();
            onChildDrawOver(canvas, recyclerView, a4hVar.e, a4hVar.i, a4hVar.j, a4hVar.f, false);
            canvas.restoreToCount(iSave);
        }
        if (hVar != null) {
            int iSave2 = canvas.save();
            onChildDrawOver(canvas, recyclerView, hVar, f, f2, i, true);
            canvas.restoreToCount(iSave2);
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            a4h a4hVar2 = list.get(i3);
            boolean z2 = a4hVar2.l;
            if (z2 && !a4hVar2.h) {
                list.remove(i3);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public abstract boolean onMove(RecyclerView recyclerView, h hVar, h hVar2);

    /* JADX WARN: Multi-variable type inference failed */
    public void onMoved(RecyclerView recyclerView, h hVar, int i, h hVar2, int i2, int i3, int i4) {
        e layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof e4h)) {
            if (layoutManager.o()) {
                if (e.K(hVar2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m0(i2);
                }
                if (e.L(hVar2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m0(i2);
                }
            }
            if (layoutManager.p()) {
                if (e.M(hVar2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.m0(i2);
                }
                if (e.J(hVar2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.m0(i2);
                    return;
                }
                return;
            }
            return;
        }
        View view = hVar.itemView;
        View view2 = hVar2.itemView;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((e4h) layoutManager);
        linearLayoutManager.m("Cannot drop a view during a scroll or layout calculation");
        linearLayoutManager.R0();
        linearLayoutManager.j1();
        int iO = e.O(view);
        int iO2 = e.O(view2);
        byte b = iO < iO2 ? (byte) 1 : (byte) -1;
        boolean z = linearLayoutManager.v;
        nbo nboVar = linearLayoutManager.s;
        if (z) {
            if (b == 1) {
                linearLayoutManager.l1(iO2, nboVar.g() - (linearLayoutManager.s.c(view) + linearLayoutManager.s.e(view2)));
                return;
            } else {
                linearLayoutManager.l1(iO2, nboVar.g() - linearLayoutManager.s.b(view2));
                return;
            }
        }
        if (b == -1) {
            linearLayoutManager.l1(iO2, nboVar.e(view2));
        } else {
            linearLayoutManager.l1(iO2, nboVar.b(view2) - linearLayoutManager.s.c(view));
        }
    }

    public void onSwiped(h hVar, int i) {
        hVar.getClass();
    }

    public float getSwipeEscapeVelocity(float f) {
        return f;
    }

    public float getSwipeVelocityThreshold(float f) {
        return f;
    }

    public void onSelectedChanged(h hVar, int i) {
    }
}
