package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fe9 extends pg5 {
    public Function0 f;
    public vd9 g;
    public final View h;
    public final nd9 i;
    public boolean j;

    public fe9(Function0 function0, vd9 vd9Var, View view, huh huhVar, j39 j39Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), vd9Var.e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f = function0;
        this.g = vd9Var;
        this.h = view;
        Window window = getWindow();
        if (window == null) {
            k530.f("Dialog has no window");
            throw null;
        }
        vd9 vd9Var2 = this.g;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = vd9Var2.g;
            window2.setAttributes(attributes);
        }
        byte b = 1;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        roy.n(window, this.g.e);
        window.setGravity(17);
        if (!this.g.e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            wh1.a.a(attributes2);
            if (Build.VERSION.SDK_INT >= 30) {
                xh1 xh1Var = xh1.a;
                xh1Var.b(attributes2, 0);
                xh1Var.c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        nd9 nd9Var = new nd9(getContext(), window);
        setTitle(this.g.f);
        nd9Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        nd9Var.setClipChildren(false);
        nd9Var.setElevation(j39Var.x0(8.0f));
        nd9Var.setOutlineProvider(new x13((byte) 1));
        this.i = nd9Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            d(viewGroup);
        }
        setContentView(nd9Var);
        nd9Var.setTag(R.id.view_tree_lifecycle_owner, jiz.c(view));
        nd9Var.setTag(R.id.view_tree_view_model_store_owner, gr00.b(view));
        nd9Var.setTag(R.id.view_tree_saved_state_registry_owner, go00.b(view));
        e(this.f, this.g, huhVar);
        szr.f(getOnBackPressedDispatcher(), this, new j51(this, b), 2);
    }

    public static final void d(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof nd9) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                d(viewGroup2);
            }
        }
    }

    public final void e(Function0 function0, vd9 vd9Var, huh huhVar) {
        int i;
        this.f = function0;
        this.g = vd9Var;
        pav pavVar = vd9Var.c;
        boolean zC = o81.c(this.h);
        int i2 = qav.a[pavVar.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            zC = false;
        } else if (i2 == 2) {
            zC = true;
        } else if (i2 != 3) {
            k530.a();
            return;
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zC ? 8192 : -8193, 8192);
        int i4 = ee9.a[huhVar.ordinal()];
        if (i4 == 1) {
            i = 0;
        } else {
            if (i4 != 2) {
                k530.a();
                return;
            }
            i = 1;
        }
        nd9 nd9Var = this.i;
        nd9Var.setLayoutDirection(i);
        boolean z = vd9Var.e;
        boolean z2 = vd9Var.d;
        Window window2 = nd9Var.k;
        boolean z3 = (nd9Var.o && z2 == nd9Var.m && z == nd9Var.n) ? false : true;
        nd9Var.m = z2;
        nd9Var.n = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i5 = z2 ? -2 : -1;
            if (i5 != attributes.width || !nd9Var.o) {
                window2.setLayout(i5, -2);
                nd9Var.o = true;
            }
        }
        setCanceledOnTouchOutside(vd9Var.b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z) {
                i3 = Build.VERSION.SDK_INT < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i3);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.g.a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.f.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iB;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.g.b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.j = false;
            return zOnTouchEvent;
        }
        nd9 nd9Var = this.i;
        nd9Var.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = nd9Var.getChildAt(0)) != null) {
            int left = childAt.getLeft() + nd9Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + nd9Var.getTop();
            int height = childAt.getHeight() + top;
            int iB2 = gmk.b(motionEvent.getX());
            if (left <= iB2 && iB2 <= width && top <= (iB = gmk.b(motionEvent.getY())) && iB <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.j = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.j = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.j = false;
                return zOnTouchEvent;
            }
        } else if (this.j) {
            this.f.invoke();
            this.j = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
