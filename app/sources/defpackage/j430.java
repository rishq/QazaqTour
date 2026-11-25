package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j430 extends n430 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final kbc f = new kbc((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public j430(int i, Interpolator interpolator, long j) {
        super(i, interpolator, j);
    }

    public static void f(View view, o430 o430Var) {
        bi4 bi4VarJ = j(view);
        if (bi4VarJ != null) {
            bi4VarJ.f(o430Var);
            if (bi4VarJ.c == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), o430Var);
            }
        }
    }

    public static void g(View view, o430 o430Var, i530 i530Var, boolean z) {
        bi4 bi4VarJ = j(view);
        if (bi4VarJ != null) {
            bi4VarJ.d = i530Var;
            if (!z) {
                bi4VarJ.g(o430Var);
                z = bi4VarJ.c == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), o430Var, i530Var, z);
            }
        }
    }

    public static void h(View view, i530 i530Var, List list) {
        bi4 bi4VarJ = j(view);
        if (bi4VarJ != null) {
            i530Var = bi4VarJ.h(i530Var, list);
            if (bi4VarJ.c == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), i530Var, list);
            }
        }
    }

    public static void i(View view, o430 o430Var, z930 z930Var) {
        bi4 bi4VarJ = j(view);
        if (bi4VarJ != null) {
            bi4VarJ.i(o430Var, z930Var);
            if (bi4VarJ.c == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), o430Var, z930Var);
            }
        }
    }

    public static bi4 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof i430) {
            return ((i430) tag).a;
        }
        return null;
    }

    public static void k(View view, bi4 bi4Var) {
        View.OnApplyWindowInsetsListener i430Var = bi4Var != null ? new i430(view, bi4Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, i430Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(i430Var);
        }
    }
}
