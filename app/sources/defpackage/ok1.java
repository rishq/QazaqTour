package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ok1 {
    public final View a;
    public b51 d;
    public b51 e;
    public b51 f;
    public int c = -1;
    public final ll1 b = ll1.a();

    public ok1(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                b51 b51Var = this.f;
                if (b51Var == null) {
                    b51Var = new b51();
                    this.f = b51Var;
                }
                b51Var.c = null;
                b51Var.b = false;
                b51Var.d = null;
                b51Var.a = false;
                WeakHashMap weakHashMap = tj20.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    b51Var.b = true;
                    b51Var.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    b51Var.a = true;
                    b51Var.d = backgroundTintMode;
                }
                if (b51Var.b || b51Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ll1.b;
                    yat.i(background, b51Var, drawableState);
                    return;
                }
            }
            b51 b51Var2 = this.e;
            if (b51Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ll1.b;
                yat.i(background, b51Var2, drawableState2);
            } else {
                b51 b51Var3 = this.d;
                if (b51Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = ll1.b;
                    yat.i(background, b51Var3, drawableState3);
                }
            }
        }
    }

    public final ColorStateList b() {
        b51 b51Var = this.e;
        if (b51Var != null) {
            return (ColorStateList) b51Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        b51 b51Var = this.e;
        if (b51Var != null) {
            return (PorterDuff.Mode) b51Var.d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = kwr.A;
        c9j c9jVarQ = c9j.q(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        View view2 = this.a;
        tj20.n(view2, view2.getContext(), iArr, attributeSet, (TypedArray) c9jVarQ.d, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                ll1 ll1Var = this.b;
                Context context2 = view.getContext();
                int i2 = this.c;
                synchronized (ll1Var) {
                    colorStateListG = ll1Var.a.g(i2, context2);
                }
                if (colorStateListG != null) {
                    g(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(c9jVarQ.l(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(ps9.c(typedArray.getInt(2, -1), null));
            }
            c9jVarQ.u();
        } catch (Throwable th) {
            c9jVarQ.u();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i) {
        ColorStateList colorStateListG;
        this.c = i;
        ll1 ll1Var = this.b;
        if (ll1Var != null) {
            Context context = this.a.getContext();
            synchronized (ll1Var) {
                colorStateListG = ll1Var.a.g(i, context);
            }
        } else {
            colorStateListG = null;
        }
        g(colorStateListG);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            b51 b51Var = this.d;
            if (b51Var == null) {
                b51Var = new b51();
                this.d = b51Var;
            }
            b51Var.c = colorStateList;
            b51Var.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        b51 b51Var = this.e;
        if (b51Var == null) {
            b51Var = new b51();
            this.e = b51Var;
        }
        b51Var.c = colorStateList;
        b51Var.b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        b51 b51Var = this.e;
        if (b51Var == null) {
            b51Var = new b51();
            this.e = b51Var;
        }
        b51Var.d = mode;
        b51Var.a = true;
        a();
    }
}
