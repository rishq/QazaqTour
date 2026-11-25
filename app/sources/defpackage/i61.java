package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i61 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i61(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                k61 k61Var = (k61) obj;
                Context context = view.getContext();
                if (!k61Var.d) {
                    context.getApplicationContext().registerComponentCallbacks(k61Var.e);
                    k61Var.d = true;
                }
                break;
            case 2:
                ((mu9) obj).e();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                k61 k61Var = (k61) obj;
                Context context = view.getContext();
                if (k61Var.d) {
                    context.getApplicationContext().unregisterComponentCallbacks(k61Var.e);
                    k61Var.d = false;
                }
                break;
            case 1:
                jb4 jb4Var = (jb4) obj;
                ViewTreeObserver viewTreeObserver = jb4Var.y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        jb4Var.y = view.getViewTreeObserver();
                    }
                    jb4Var.y.removeGlobalOnLayoutListener(jb4Var.j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                mu9 mu9Var = (mu9) obj;
                AccessibilityManager accessibilityManager = mu9Var.q;
                if (accessibilityManager != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new u7(mu9Var.k));
                }
                break;
            case 3:
                i2x i2xVar = (i2x) obj;
                ViewTreeObserver viewTreeObserver2 = i2xVar.p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        i2xVar.p = view.getViewTreeObserver();
                    }
                    i2xVar.p.removeGlobalOnLayoutListener(i2xVar.j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ((b2) obj).e();
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
