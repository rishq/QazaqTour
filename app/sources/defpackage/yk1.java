package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.alltrails.alltrails.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yk1 implements x3o, kb6 {
    public final /* synthetic */ il1 b;

    public /* synthetic */ yk1(il1 il1Var) {
        this.b = il1Var;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        boolean z;
        boolean z2;
        int iD = i530Var.d();
        il1 il1Var = this.b;
        Context context = il1Var.l;
        int iD2 = i530Var.d();
        ActionBarContextView actionBarContextView = il1Var.w;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) il1Var.w.getLayoutParams();
            boolean z3 = true;
            if (il1Var.w.isShown()) {
                if (il1Var.A1 == null) {
                    il1Var.A1 = new Rect();
                    il1Var.B1 = new Rect();
                }
                Rect rect = il1Var.A1;
                Rect rect2 = il1Var.B1;
                rect.set(i530Var.b(), i530Var.d(), i530Var.c(), i530Var.a());
                ViewGroup viewGroup = il1Var.B;
                if (Build.VERSION.SDK_INT >= 29) {
                    qn20.a(viewGroup, rect, rect2);
                } else {
                    if (!ha20.b) {
                        ha20.b = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            ha20.c = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                ha20.c.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = ha20.c;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = il1Var.B;
                WeakHashMap weakHashMap = tj20.a;
                i530 i530VarA = mj20.a(viewGroup2);
                int iB = i530VarA == null ? 0 : i530VarA.b();
                int iC = i530VarA == null ? 0 : i530VarA.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || il1Var.D != null) {
                    View view2 = il1Var.D;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            il1Var.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    il1Var.D = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    il1Var.B.addView(il1Var.D, -1, layoutParams);
                }
                View view4 = il1Var.D;
                z3 = view4 != null;
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = il1Var.D;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!il1Var.I && z3) {
                    iD2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                il1Var.w.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = il1Var.D;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return tj20.i(iD != iD2 ? i530Var.f(i530Var.b(), iD2, i530Var.c(), i530Var.a()) : i530Var, view);
    }
}
