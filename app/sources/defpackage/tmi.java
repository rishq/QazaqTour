package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import ch.qos.logback.classic.Level;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class tmi implements caw {
    public static final Method A;
    public static final Method B;
    public final Context b;
    public ListAdapter c;
    public ut9 d;
    public int g;
    public int h;
    public boolean j;
    public boolean k;
    public boolean l;
    public i47 o;
    public View p;
    public AdapterView.OnItemClickListener q;
    public final Handler v;
    public Rect x;
    public boolean y;
    public final rl1 z;
    public final int e = -2;
    public int f = -2;
    public final short i = 1002;
    public int m = 0;
    public final int n = Integer.MAX_VALUE;
    public final qmi r = new qmi(this, (byte) 1);
    public final smi s = new smi(this, 0);
    public final rmi t = new rmi(this);
    public final qmi u = new qmi(this, (byte) 0);
    public final Rect w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public tmi(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.b = context;
        this.v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kwr.o, i, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        rl1 rl1Var = new rl1(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kwr.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            rl1Var.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        rl1Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : cn1.Q(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.z = rl1Var;
        rl1Var.setInputMethodMode(1);
    }

    @Override // defpackage.caw
    public final void a() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        ut9 ut9Var;
        ut9 ut9Var2 = this.d;
        Context context = this.b;
        byte b = 1;
        rl1 rl1Var = this.z;
        if (ut9Var2 == null) {
            ut9 ut9VarQ = q(context, !this.y);
            this.d = ut9VarQ;
            ut9VarQ.setAdapter(this.c);
            this.d.setOnItemClickListener(this.q);
            this.d.setFocusable(true);
            this.d.setFocusableInTouchMode(true);
            this.d.setOnItemSelectedListener(new vt9(this, b));
            this.d.setOnScrollListener(this.t);
            rl1Var.setContentView(this.d);
        }
        Drawable background = rl1Var.getBackground();
        Rect rect = this.w;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.j) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = omi.a(rl1Var, this.p, this.h, rl1Var.getInputMethodMode() == 2);
        int i3 = this.e;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.f;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, Pow2.MAX_POW2) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Pow2.MAX_POW2);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Level.ALL_INT);
            }
            int iA2 = this.d.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.d.getPaddingBottom() + this.d.getPaddingTop() + i : 0);
        }
        boolean z = rl1Var.getInputMethodMode() == 2;
        rl1Var.setWindowLayoutType(this.i);
        if (rl1Var.isShowing()) {
            if (this.p.isAttachedToWindow()) {
                int width = this.f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.p.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.f;
                    if (z) {
                        rl1Var.setWidth(i5 == -1 ? -1 : 0);
                        rl1Var.setHeight(0);
                    } else {
                        rl1Var.setWidth(i5 == -1 ? -1 : 0);
                        rl1Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                rl1Var.setOutsideTouchable(true);
                int i6 = width;
                View view = this.p;
                int i7 = this.g;
                int i8 = this.h;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                rl1Var.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.p.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        rl1Var.setWidth(width2);
        rl1Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = A;
            if (method != null) {
                try {
                    method.invoke(rl1Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            pmi.b(rl1Var, true);
        }
        rl1Var.setOutsideTouchable(true);
        rl1Var.setTouchInterceptor(this.s);
        if (this.l) {
            rl1Var.setOverlapAnchor(this.k);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = B;
            if (method2 != null) {
                try {
                    method2.invoke(rl1Var, this.x);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            pmi.a(rl1Var, this.x);
        }
        rl1Var.showAsDropDown(this.p, this.g, this.h, this.m);
        this.d.setSelection(-1);
        if ((!this.y || this.d.isInTouchMode()) && (ut9Var = this.d) != null) {
            ut9Var.setListSelectionHidden(true);
            ut9Var.requestLayout();
        }
        if (this.y) {
            return;
        }
        this.v.post(this.u);
    }

    @Override // defpackage.caw
    public final boolean b() {
        return this.z.isShowing();
    }

    public final int c() {
        return this.g;
    }

    public final void d(int i) {
        this.g = i;
    }

    @Override // defpackage.caw
    public final void dismiss() {
        rl1 rl1Var = this.z;
        rl1Var.dismiss();
        rl1Var.setContentView(null);
        this.d = null;
        this.v.removeCallbacks(this.r);
    }

    public final Drawable g() {
        return this.z.getBackground();
    }

    public final void i(int i) {
        this.h = i;
        this.j = true;
    }

    public final int m() {
        if (this.j) {
            return this.h;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        i47 i47Var = this.o;
        if (i47Var == null) {
            this.o = new i47(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(i47Var);
            }
        }
        this.c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.o);
        }
        ut9 ut9Var = this.d;
        if (ut9Var != null) {
            ut9Var.setAdapter(this.c);
        }
    }

    @Override // defpackage.caw
    public final ut9 o() {
        return this.d;
    }

    public final void p(Drawable drawable) {
        this.z.setBackgroundDrawable(drawable);
    }

    public ut9 q(Context context, boolean z) {
        return new ut9(context, z);
    }

    public final void r(int i) {
        Drawable background = this.z.getBackground();
        if (background == null) {
            this.f = i;
            return;
        }
        Rect rect = this.w;
        background.getPadding(rect);
        this.f = rect.left + rect.right + i;
    }
}
