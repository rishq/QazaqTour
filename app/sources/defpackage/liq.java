package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class liq implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ piq c;

    public /* synthetic */ liq(piq piqVar, byte b) {
        this.b = b;
        this.c = piqVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[LOOP:3: B:37:0x00af->B:39:0x00b5, LOOP_END] */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        piq piqVar = this.c;
        switch (b) {
            case 0:
                piqVar.k();
                break;
            case 1:
                View view = piqVar.k;
                ViewGroup viewGroup = piqVar.f;
                if (viewGroup != null) {
                    viewGroup.setVisibility(piqVar.B ? 0 : 4);
                }
                if (view != null) {
                    int dimensionPixelSize = piqVar.a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (piqVar.B) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof pr8) {
                        pr8 pr8Var = (pr8) view;
                        Rect rect = pr8Var.b;
                        ValueAnimator valueAnimator = pr8Var.F;
                        if (piqVar.B) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            pr8Var.H = true;
                            pr8Var.G = 0.0f;
                            pr8Var.invalidate(rect);
                        } else {
                            byte b2 = piqVar.A;
                            if (b2 == 1) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                pr8Var.H = false;
                                pr8Var.G = 0.0f;
                                pr8Var.invalidate(rect);
                            } else if (b2 != 3) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                pr8Var.H = false;
                                pr8Var.G = 1.0f;
                                pr8Var.invalidate(rect);
                            }
                        }
                    }
                }
                for (View view2 : piqVar.z) {
                    view2.setVisibility((piqVar.B && piq.j(view2)) ? 4 : 0);
                }
                break;
            case 2:
                ValueAnimator valueAnimator2 = piqVar.s;
                View view3 = piqVar.l;
                kiq kiqVar = piqVar.a;
                ViewGroup viewGroup2 = piqVar.h;
                ViewGroup viewGroup3 = piqVar.g;
                if (viewGroup3 != null && viewGroup2 != null) {
                    int width = (kiqVar.getWidth() - kiqVar.getPaddingLeft()) - kiqVar.getPaddingRight();
                    while (viewGroup2.getChildCount() > 1) {
                        int childCount = viewGroup2.getChildCount() - 2;
                        View childAt = viewGroup2.getChildAt(childCount);
                        viewGroup2.removeViewAt(childCount);
                        viewGroup3.addView(childAt, 0);
                    }
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    int iC = piq.c(piqVar.j);
                    int childCount2 = viewGroup3.getChildCount() - 1;
                    for (int i = 0; i < childCount2; i++) {
                        iC += piq.c(viewGroup3.getChildAt(i));
                    }
                    if (iC > width) {
                        if (view3 != null) {
                            view3.setVisibility(0);
                            iC += piq.c(view3);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < childCount2; i2++) {
                            View childAt2 = viewGroup3.getChildAt(i2);
                            iC -= piq.c(childAt2);
                            arrayList.add(childAt2);
                            if (iC <= width) {
                                if (!arrayList.isEmpty()) {
                                    viewGroup3.removeViews(0, arrayList.size());
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        viewGroup2.addView((View) arrayList.get(i3), viewGroup2.getChildCount() - 1);
                                    }
                                }
                            }
                            break;
                        }
                        if (!arrayList.isEmpty()) {
                            viewGroup3.removeViews(0, arrayList.size());
                            while (i3 < arrayList.size()) {
                                viewGroup2.addView((View) arrayList.get(i3), viewGroup2.getChildCount() - 1);
                            }
                        }
                        break;
                    } else {
                        ViewGroup viewGroup4 = piqVar.i;
                        if (viewGroup4 != null && viewGroup4.getVisibility() == 0 && !valueAnimator2.isStarted()) {
                            piqVar.r.cancel();
                            valueAnimator2.start();
                            break;
                        }
                    }
                }
                break;
            case 3:
                piqVar.o.start();
                break;
            case 4:
                piqVar.n.start();
                break;
            case 5:
                piqVar.m.start();
                piqVar.e(piqVar.v, 2000L);
                break;
            default:
                piqVar.i(2);
                break;
        }
    }
}
