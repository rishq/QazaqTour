package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.userleap.internal.ui.SprigNestedScrollView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kh30 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai3 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kh30(ai3 ai3Var, Object obj, byte b) {
        this.a = b;
        this.b = ai3Var;
        this.c = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ph30] */
    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Window window;
        View decorView;
        final View viewFindViewById;
        byte b = this.a;
        Object obj = this.c;
        ai3 ai3Var = this.b;
        switch (b) {
            case 0:
                final oi30 oi30Var = (oi30) obj;
                Window window2 = ai3Var.getWindow();
                View viewFindViewById2 = window2 != null ? window2.findViewById(R.id.design_bottom_sheet) : null;
                final FrameLayout frameLayout = viewFindViewById2 instanceof FrameLayout ? (FrameLayout) viewFindViewById2 : null;
                if (frameLayout != null) {
                    BottomSheetBehavior bottomSheetBehaviorZ = BottomSheetBehavior.z(frameLayout);
                    bottomSheetBehaviorZ.F(3);
                    bottomSheetBehaviorZ.H = true;
                    bottomSheetBehaviorZ.I = false;
                    ki30 ki30Var = new ki30(0);
                    WeakHashMap weakHashMap = tj20.a;
                    o430.a(frameLayout, ki30Var);
                    lj20.c(frameLayout, new oh30(oi30Var));
                    frameLayout.setTranslationY(-oi30Var.g());
                }
                zk30.b.getClass();
                if (zk30.c == null) {
                    ai3 ai3Var2 = oi30Var.c;
                    if (ai3Var2 != null && (window = ai3Var2.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewFindViewById = decorView.findViewById(android.R.id.content)) != null) {
                        oi30Var.h = viewFindViewById;
                        oi30Var.n = frameLayout != null ? new WeakReference(frameLayout) : null;
                        final int height = viewFindViewById.getRootView().getHeight();
                        oi30Var.g = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ph30
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Runnable, qh30] */
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                Pair pair;
                                Resources resources;
                                DisplayMetrics displayMetrics;
                                Rect rect = new Rect();
                                viewFindViewById.getWindowVisibleDisplayFrame(rect);
                                int i = rect.bottom;
                                final int i2 = height;
                                int i3 = i2 - i;
                                double d = i3;
                                double d2 = i2;
                                double d3 = 0.15d * d2;
                                final oi30 oi30Var2 = oi30Var;
                                FrameLayout frameLayout2 = frameLayout;
                                if (d <= d3) {
                                    oi30Var2.j = false;
                                    oi30Var2.f();
                                    oi30Var2.q = 0;
                                    float fG = oi30Var2.g();
                                    zk30.b.getClass();
                                    if (zk30.c != null) {
                                        ViewParent parent = frameLayout2 != null ? frameLayout2.getParent() : null;
                                        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
                                        if (coordinatorLayout != null) {
                                            coordinatorLayout.setTranslationY(0.0f);
                                        }
                                        if (frameLayout2 != null) {
                                            frameLayout2.setTranslationY(-fG);
                                        }
                                    } else if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(-fG);
                                    }
                                    SprigNestedScrollView sprigNestedScrollView = oi30Var2.f;
                                    if (sprigNestedScrollView != null) {
                                        oi30Var2.b(sprigNestedScrollView.getScrollY());
                                        return;
                                    }
                                    return;
                                }
                                if (!oi30Var2.j || Math.abs(i3 - oi30Var2.m) >= d2 * 0.05d) {
                                    oi30Var2.j = true;
                                    int i4 = rect.bottom;
                                    oi30Var2.k = i4;
                                    oi30Var2.l = i2;
                                    oi30Var2.m = i3;
                                    Activity activityH = oi30Var2.h();
                                    float f = (activityH == null || (resources = activityH.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
                                    oi30Var2.f();
                                    zk30.b.getClass();
                                    Integer num = zk30.c;
                                    if (num != null) {
                                        int iIntValue = num.intValue();
                                        si30 si30Var = si30.a;
                                        si30.c(fbu.f(iIntValue, "Using keyboard height override: "), ezw.INFO, 0, 4);
                                        int i5 = (int) (iIntValue * f);
                                        pair = new Pair(Integer.valueOf(i5), Integer.valueOf(i2 - i5));
                                    } else {
                                        pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
                                    }
                                    final int iIntValue2 = ((Number) pair.b).intValue();
                                    final int iIntValue3 = ((Number) pair.c).intValue();
                                    Rect rect2 = oi30Var2.i;
                                    SprigNestedScrollView sprigNestedScrollView2 = oi30Var2.f;
                                    if (rect2 != null && sprigNestedScrollView2 != null && activityH != null) {
                                        oi30Var2.c(frameLayout2, rect2, sprigNestedScrollView2, activityH, iIntValue3, i2, iIntValue2);
                                        return;
                                    }
                                    if (sprigNestedScrollView2 == null || activityH == null) {
                                        si30 si30Var2 = si30.a;
                                        si30.c("Keyboard visible but missing scrollView or activity - keeping default position", ezw.DEBUG, 0, 4);
                                        return;
                                    }
                                    si30 si30Var3 = si30.a;
                                    si30.c("Keyboard visible but textFieldRect not yet available, waiting 150ms", null, 0, 6);
                                    ?? r14 = new Runnable() { // from class: qh30
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            oi30 oi30Var3 = oi30Var2;
                                            Rect rect3 = oi30Var3.i;
                                            SprigNestedScrollView sprigNestedScrollView3 = oi30Var3.f;
                                            Activity activityH2 = oi30Var3.h();
                                            WeakReference weakReference = oi30Var3.n;
                                            FrameLayout frameLayout3 = weakReference != null ? (FrameLayout) weakReference.get() : null;
                                            if (rect3 == null || sprigNestedScrollView3 == null || activityH2 == null || frameLayout3 == null) {
                                                si30 si30Var4 = si30.a;
                                                si30.c("Keyboard visible but textFieldRect still unavailable after 150ms - keeping default position to avoid over-adjustment", ezw.DEBUG, 0, 4);
                                            } else {
                                                si30 si30Var5 = si30.a;
                                                si30.c("textFieldRect now available, applying precise adjustment", null, 0, 6);
                                                oi30Var3.c(frameLayout3, rect3, sprigNestedScrollView3, activityH2, iIntValue3, i2, iIntValue2);
                                            }
                                            oi30Var3.o = null;
                                        }
                                    };
                                    oi30Var2.o = r14;
                                    oi30Var2.p.postDelayed(r14, 150L);
                                }
                            }
                        };
                        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(oi30Var.g);
                        break;
                    }
                } else {
                    si30 si30Var = si30.a;
                    si30.c("Keyboard height override set - skipping OS keyboard listener, using WebView focus events", ezw.INFO, 0, 4);
                    oi30Var.n = frameLayout != null ? new WeakReference(frameLayout) : null;
                    break;
                }
                break;
            default:
                gj30 gj30Var = (gj30) obj;
                Window window3 = ai3Var.getWindow();
                View viewFindViewById3 = window3 != null ? window3.findViewById(R.id.design_bottom_sheet) : null;
                FrameLayout frameLayout2 = viewFindViewById3 instanceof FrameLayout ? (FrameLayout) viewFindViewById3 : null;
                if (frameLayout2 != null) {
                    BottomSheetBehavior bottomSheetBehaviorZ2 = BottomSheetBehavior.z(frameLayout2);
                    DisplayMetrics displayMetrics = gj30Var.a.getResources().getDisplayMetrics();
                    bottomSheetBehaviorZ2.E(displayMetrics.heightPixels);
                    bottomSheetBehaviorZ2.k = displayMetrics.heightPixels;
                    bottomSheetBehaviorZ2.F(3);
                    bottomSheetBehaviorZ2.H = true;
                    bottomSheetBehaviorZ2.I = false;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -1;
                        break;
                    }
                }
                break;
        }
    }
}
