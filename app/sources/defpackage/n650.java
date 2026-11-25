package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzcec;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n650 {
    public static final ImageView.ScaleType k = ImageView.ScaleType.CENTER_INSIDE;
    public final mp60 a;
    public final dq50 b;
    public final d650 c;
    public final b650 d;
    public final y650 e;
    public final b750 f;
    public final Executor g;
    public final pp40 h;
    public final zzben i;
    public final z550 j;

    public n650(mp60 mp60Var, dq50 dq50Var, d650 d650Var, b650 b650Var, y650 y650Var, b750 b750Var, Executor executor, pp40 pp40Var, z550 z550Var) {
        this.a = mp60Var;
        this.b = dq50Var;
        this.i = dq50Var.i;
        this.c = d650Var;
        this.d = b650Var;
        this.e = y650Var;
        this.f = b750Var;
        this.g = executor;
        this.h = pp40Var;
        this.j = z550Var;
    }

    public static void b(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    public final void a(c750 c750Var) {
        if (c750Var == null) {
            return;
        }
        Context context = c750Var.d().getContext();
        if (ym40.i(context, this.c.a)) {
            if (!(context instanceof Activity)) {
                zvz.R("Activity context is needed for policy validator.");
                return;
            }
            b750 b750Var = this.f;
            if (b750Var == null || c750Var.h() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(b750Var.a(c750Var.h(), windowManager), ym40.b());
            } catch (zzcec e) {
                zvz.O("web view can not be obtained", e);
            }
        }
    }

    public final boolean c(ViewGroup viewGroup, boolean z) {
        View view;
        b650 b650Var = this.d;
        if (z) {
            synchronized (b650Var) {
                view = b650Var.o;
            }
        } else {
            synchronized (b650Var) {
                view = b650Var.p;
            }
        }
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        viewGroup.addView(view, ((Boolean) qb40.d.c.a(xa40.N3)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }
}
