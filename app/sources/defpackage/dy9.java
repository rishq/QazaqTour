package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dy9 {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static fy9 c;

    public static final void a(ComponentActivity componentActivity, f3y f3yVar, f3y f3yVar2) {
        lk20 lk20Var;
        componentActivity.getClass();
        f3yVar2.getClass();
        View decorView = componentActivity.getWindow().getDecorView();
        decorView.getClass();
        fy9 gy9Var = c;
        if (gy9Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                gy9Var = new iy9();
            } else if (i >= 30) {
                gy9Var = new hy9();
            } else {
                gy9Var = i >= 29 ? new gy9() : new fy9();
            }
            c = gy9Var;
        }
        fy9 fy9Var = gy9Var;
        by9 by9Var = new by9(fy9Var, f3yVar, f3yVar2, componentActivity, decorView);
        ViewGroup viewGroup = (ViewGroup) decorView;
        Iterator it = d8j.I(viewGroup).iterator();
        do {
            lk20Var = (lk20) it;
            if (!lk20Var.hasNext()) {
                cy9 cy9Var = new cy9(by9Var, viewGroup.getContext());
                cy9Var.setTag(fy9Var);
                cy9Var.setVisibility(8);
                cy9Var.setWillNotDraw(true);
                viewGroup.addView(cy9Var);
                break;
            }
        } while (!(((View) lk20Var.next()).getTag() instanceof ey9));
        by9Var.run();
        Window window = componentActivity.getWindow();
        window.getClass();
        fy9Var.a(window);
    }

    public static void b(ComponentActivity componentActivity, f3y f3yVar, int i) {
        byte b2 = 21;
        f3y f3yVar2 = new f3y(0, 0, 0, new ftu(b2));
        if ((i & 2) != 0) {
            f3yVar = new f3y(a, b, 0, new ftu(b2));
        }
        a(componentActivity, f3yVar2, f3yVar);
    }
}
