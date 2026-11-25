package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.WebView;
import com.userleap.internal.ui.SprigNestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nh30 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh30(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
        Window window;
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                oi30 oi30Var = (oi30) obj;
                oi30Var.f();
                SprigNestedScrollView sprigNestedScrollView = oi30Var.f;
                if (sprigNestedScrollView != null) {
                    ValueAnimator valueAnimator = sprigNestedScrollView.J;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    sprigNestedScrollView.J = null;
                }
                ph30 ph30Var = oi30Var.g;
                if (ph30Var != null && (view = oi30Var.h) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(ph30Var);
                }
                oi30Var.g = null;
                oi30Var.h = null;
                oi30Var.j = false;
                oi30Var.r = 0;
                oi30Var.k = 0;
                oi30Var.l = 0;
                oi30Var.m = 0;
                oi30Var.q = 0;
                oi30Var.n = null;
                oi30Var.i = null;
                oi30Var.i();
                ViewGroup viewGroup = oi30Var.d;
                if (viewGroup != null) {
                    zk30.b.getClass();
                    if (zk30.w) {
                        si30 si30Var = si30.a;
                        si30.c(d6e.B("Skipping ", tos.a.b(nl30.class).A(), " cleanup during config change"), null, 0, 6);
                    } else {
                        si30 si30Var2 = si30.a;
                        si30.c("onViewDestroyed called", null, 0, 6);
                        if (zk30.h == null) {
                            si30.c(tos.a.b(nl30.class).A() + " not initialized, dismissing view only", null, 0, 6);
                        } else {
                            try {
                                if (Intrinsics.f(zk30.u().getParent(), viewGroup)) {
                                    viewGroup.removeView(zk30.u());
                                    si30.c(tos.a.b(nl30.class).A() + " removed from parent", null, 0, 6);
                                }
                                viewGroup.removeAllViews();
                                viewGroup.setVisibility(8);
                                viewGroup.setAlpha(0.0f);
                                si30.c("View cleanup completed", null, 0, 6);
                            } catch (Exception e) {
                                si30 si30Var3 = si30.a;
                                si30.c(rr4.l("Error cleaning up survey view: ", e.getMessage()), ezw.ERROR, 0, 4);
                                try {
                                    viewGroup.removeAllViews();
                                    viewGroup.setVisibility(8);
                                } catch (Exception e2) {
                                    si30 si30Var4 = si30.a;
                                    si30.c(rr4.l("Emergency view cleanup also failed: ", e2.getMessage()), ezw.ERROR, 0, 4);
                                }
                            }
                            zk30.s().postDelayed(zk30.N, 1000L);
                        }
                    }
                }
                oi30Var.d = null;
                zk30.b.getClass();
                zk30.p();
                oi30Var.f = null;
                oi30Var.e = null;
                ai3 ai3Var = oi30Var.c;
                if (ai3Var != null && (window = ai3Var.getWindow()) != null) {
                    pi30 pi30Var = pi30.b;
                    pi30.d(window);
                }
                ai3 ai3Var2 = oi30Var.c;
                if (ai3Var2 != null) {
                    ai3Var2.setOnDismissListener(null);
                    ai3Var2.setOnShowListener(null);
                    ai3Var2.setOnCancelListener(null);
                    try {
                        if (ai3Var2.isShowing()) {
                            ai3Var2.dismiss();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        Window window2 = ai3Var2.getWindow();
                        if (window2 != null) {
                            window2.clearFlags(16);
                            window2.setCallback(null);
                            Unit unit = Unit.a;
                        }
                    } catch (Exception unused2) {
                        Unit unit2 = Unit.a;
                    }
                }
                oi30Var.c = null;
                zk30.b.getClass();
                si30 si30Var5 = si30.a;
                si30.c("Clearing survey sheet reference.", null, 0, 6);
                zk30.q = null;
                zk30.x();
                Activity activityH = oi30Var.h();
                boolean z = activityH == null || activityH.isDestroyed();
                if (!oi30Var.b && !zk30.w && !z) {
                    zk30.d("Sprig.dismissActiveSurvey('close.click')", null);
                    break;
                }
                break;
            default:
                gj30 gj30Var = (gj30) obj;
                ArrayList arrayList = gj30Var.A;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ValueAnimator) it.next()).cancel();
                }
                arrayList.clear();
                WebView webView = gj30Var.d;
                if (webView != null && (viewTreeObserver2 = webView.getViewTreeObserver()) != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewTreeObserver2 = null;
                    }
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeOnScrollChangedListener(gj30Var.F);
                    }
                }
                WebView webView2 = gj30Var.d;
                if (webView2 != null) {
                    webView2.stopLoading();
                    webView2.loadUrl("about:blank");
                    webView2.clearHistory();
                    ViewParent parent = webView2.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(webView2);
                    }
                    webView2.removeAllViews();
                    webView2.destroy();
                }
                gj30Var.d = null;
                gj30Var.e = null;
                gj30Var.f = null;
                gj30Var.g = null;
                gj30Var.h = null;
                gj30Var.i = null;
                gj30Var.j = null;
                gj30Var.k = null;
                gj30Var.l = null;
                gj30Var.m = null;
                gj30Var.n = null;
                gj30Var.o = null;
                gj30Var.q = null;
                gj30Var.p = null;
                gj30Var.c = null;
                ge geVar = gj30Var.E;
                if (geVar != null) {
                    geVar.invoke();
                }
                gj30Var.E = null;
                break;
        }
    }
}
