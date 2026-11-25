package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import com.alltrails.alltrails.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mu9 extends kba {
    public final ju9 e;
    public final yo4 f;
    public final ku9 g;
    public final zo4 h;
    public final ap4 i;
    public final i61 j;
    public final n030 k;
    public boolean l;
    public boolean m;
    public long n;
    public StateListDrawable o;
    public bmk p;
    public AccessibilityManager q;
    public ValueAnimator r;
    public ValueAnimator s;

    public mu9(TextInputLayout textInputLayout, int i) {
        super(textInputLayout, i);
        this.e = new ju9(this, (byte) 0);
        byte b = 1;
        this.f = new yo4(this, b);
        this.g = new ku9(this, textInputLayout);
        this.h = new zo4(this, b);
        this.i = new ap4(this, (byte) 1);
        this.j = new i61(this, (byte) 2);
        this.k = new n030(this);
        this.l = false;
        this.m = false;
        this.n = Long.MAX_VALUE;
    }

    @Override // defpackage.kba
    public final void a() {
        Context context = this.b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        bmk bmkVarF = f(dimensionPixelOffset3, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2);
        bmk bmkVarF2 = f(dimensionPixelOffset3, 0.0f, dimensionPixelOffset, dimensionPixelOffset2);
        this.p = bmkVarF;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.o = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, bmkVarF);
        this.o.addState(new int[0], bmkVarF2);
        int i = this.d;
        if (i == 0) {
            i = R.drawable.mtrl_dropdown_arrow;
        }
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconDrawable(i);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new zb(this, (byte) 4));
        LinkedHashSet linkedHashSet = textInputLayout.z1;
        zo4 zo4Var = this.h;
        linkedHashSet.add(zo4Var);
        if (textInputLayout.f != null) {
            zo4Var.a(textInputLayout);
        }
        textInputLayout.D1.add(this.i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = ve1.a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67L);
        valueAnimatorOfFloat.addUpdateListener(new hr4(this, (byte) 2));
        this.s = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50L);
        valueAnimatorOfFloat2.addUpdateListener(new hr4(this, (byte) 2));
        this.r = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new bc(this, (byte) 2));
        this.q = (AccessibilityManager) context.getSystemService("accessibility");
        textInputLayout.addOnAttachStateChangeListener(this.j);
        e();
    }

    @Override // defpackage.kba
    public final boolean b(int i) {
        return i != 0;
    }

    public final void d(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        TextInputLayout textInputLayout = this.a;
        int boxBackgroundMode = textInputLayout.getBoxBackgroundMode();
        bmk boxBackground = textInputLayout.getBoxBackground();
        int iY0 = bb20.y0(autoCompleteTextView, R.attr.colorControlHighlight);
        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode != 2) {
            if (boxBackgroundMode == 1) {
                int boxBackgroundColor = textInputLayout.getBoxBackgroundColor();
                RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{a930.L(iY0, 0.1f, boxBackgroundColor), boxBackgroundColor}), boxBackground, boxBackground);
                WeakHashMap weakHashMap = tj20.a;
                autoCompleteTextView.setBackground(rippleDrawable);
                return;
            }
            return;
        }
        int iY1 = bb20.y0(autoCompleteTextView, R.attr.colorSurface);
        bmk bmkVar = new bmk(boxBackground.b.a);
        int iL = a930.L(iY0, 0.1f, iY1);
        bmkVar.m(new ColorStateList(iArr, new int[]{iL, 0}));
        bmkVar.setTint(iY1);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iL, iY1});
        bmk bmkVar2 = new bmk(boxBackground.b.a);
        bmkVar2.setTint(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, bmkVar, bmkVar2), boxBackground});
        WeakHashMap weakHashMap2 = tj20.a;
        autoCompleteTextView.setBackground(layerDrawable);
    }

    public final void e() {
        if (this.q != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (this.a.isAttachedToWindow()) {
                this.q.addTouchExplorationStateChangeListener(new u7(this.k));
            }
        }
    }

    public final bmk f(int i, float f, float f2, float f3) {
        qwt qwtVar = new qwt();
        qwt qwtVar2 = new qwt();
        qwt qwtVar3 = new qwt();
        qwt qwtVar4 = new qwt();
        byte b = 0;
        jy9 jy9Var = new jy9(b);
        jy9 jy9Var2 = new jy9(b);
        jy9 jy9Var3 = new jy9(b);
        jy9 jy9Var4 = new jy9(b);
        v0 v0Var = new v0(f);
        v0 v0Var2 = new v0(f);
        v0 v0Var3 = new v0(f2);
        v0 v0Var4 = new v0(f2);
        swv swvVar = new swv();
        swvVar.a = qwtVar;
        swvVar.b = qwtVar2;
        swvVar.c = qwtVar3;
        swvVar.d = qwtVar4;
        swvVar.e = v0Var;
        swvVar.f = v0Var2;
        swvVar.g = v0Var4;
        swvVar.h = v0Var3;
        swvVar.i = jy9Var;
        swvVar.j = jy9Var2;
        swvVar.k = jy9Var3;
        swvVar.l = jy9Var4;
        Paint paint = bmk.x;
        String simpleName = bmk.class.getSimpleName();
        Context context = this.b;
        int iX0 = bb20.x0(context, R.attr.colorSurface, simpleName);
        bmk bmkVar = new bmk();
        bmkVar.j(context);
        bmkVar.m(ColorStateList.valueOf(iX0));
        bmkVar.l(f3);
        bmkVar.setShapeAppearanceModel(swvVar);
        amk amkVar = bmkVar.b;
        if (amkVar.g == null) {
            amkVar.g = new Rect();
        }
        bmkVar.b.g.set(0, i, 0, i);
        bmkVar.invalidateSelf();
        return bmkVar;
    }

    public final void g(boolean z) {
        if (this.m != z) {
            this.m = z;
            this.s.cancel();
            this.r.start();
        }
    }

    public final void h(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.l = false;
        }
        if (this.l) {
            this.l = false;
            return;
        }
        g(!this.m);
        if (!this.m) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }
}
