package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class zzk {
    public final Context a;
    public final dzk b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public e0l h;
    public xzk i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final yzk k = new yzk(this);

    public zzk(Context context, dzk dzkVar, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = dzkVar;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final void a() {
        if (c()) {
            this.i.dismiss();
        }
    }

    public final xzk b() {
        xzk i2xVar = this.i;
        if (i2xVar == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                i2xVar = new jb4(context2, this.e, this.d, this.c);
            } else {
                i2xVar = new i2x(context2, this.b, this.e, this.d, this.c);
            }
            i2xVar.m(this.b);
            i2xVar.t(this.k);
            i2xVar.p(this.e);
            i2xVar.g(this.h);
            i2xVar.q(this.g);
            i2xVar.r(this.f);
            this.i = i2xVar;
        }
        return i2xVar;
    }

    public final boolean c() {
        xzk xzkVar = this.i;
        return xzkVar != null && xzkVar.b();
    }

    public void d() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void e(boolean z) {
        this.g = z;
        xzk xzkVar = this.i;
        if (xzkVar != null) {
            xzkVar.q(z);
        }
    }

    public final void f() {
        if (c()) {
            return;
        }
        if (this.e != null) {
            g(0, 0, false, false);
        } else {
            k530.f("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public final void g(int i, int i2, boolean z, boolean z2) {
        xzk xzkVarB = b();
        xzkVarB.u(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            xzkVarB.s(i);
            xzkVarB.v(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            xzkVarB.b = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        xzkVarB.a();
    }
}
