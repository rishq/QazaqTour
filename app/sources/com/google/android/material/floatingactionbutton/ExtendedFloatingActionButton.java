package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.alltrails.alltrails.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import defpackage.bc;
import defpackage.cm6;
import defpackage.dm6;
import defpackage.e5c;
import defpackage.f53;
import defpackage.f5c;
import defpackage.g5c;
import defpackage.gm6;
import defpackage.h5c;
import defpackage.isg;
import defpackage.j740;
import defpackage.m49;
import defpackage.s0f;
import defpackage.sbl;
import defpackage.swv;
import defpackage.tj20;
import defpackage.uvr;
import defpackage.zf4;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements cm6 {
    public static final zf4 G = new zf4(Float.class, "width", (byte) 5);
    public static final zf4 H = new zf4(Float.class, "height", (byte) 6);
    public static final zf4 I = new zf4(Float.class, "paddingStart", (byte) 7);
    public static final zf4 J = new zf4(Float.class, "paddingEnd", (byte) 8);
    public int A;
    public final ExtendedFloatingActionButtonBehavior B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ColorStateList F;
    public byte t;
    public final f5c u;
    public final f5c v;
    public final h5c w;
    public final g5c x;
    public final int y;
    public int z;

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.extendedFloatingActionButtonStyle, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, R.attr.extendedFloatingActionButtonStyle);
        boolean z = false;
        this.t = (byte) 0;
        byte b = 10;
        s0f s0fVar = new s0f(b, z);
        h5c h5cVar = new h5c(this, s0fVar);
        this.w = h5cVar;
        g5c g5cVar = new g5c(this, s0fVar);
        this.x = g5cVar;
        this.C = true;
        this.D = false;
        this.E = false;
        Context context2 = getContext();
        this.B = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayO = isg.O(context2, attributeSet, uvr.l, R.attr.extendedFloatingActionButtonStyle, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        sbl sblVarA = sbl.a(context2, typedArrayO, 4);
        sbl sblVarA2 = sbl.a(context2, typedArrayO, 3);
        sbl sblVarA3 = sbl.a(context2, typedArrayO, 2);
        sbl sblVarA4 = sbl.a(context2, typedArrayO, 5);
        this.y = typedArrayO.getDimensionPixelSize(0, -1);
        WeakHashMap weakHashMap = tj20.a;
        this.z = getPaddingStart();
        this.A = getPaddingEnd();
        s0f s0fVar2 = new s0f(b, z);
        f5c f5cVar = new f5c(this, s0fVar2, new e5c(this, (byte) 0), true);
        this.v = f5cVar;
        f5c f5cVar2 = new f5c(this, s0fVar2, new e5c(this, (byte) 1), false);
        this.u = f5cVar2;
        h5cVar.f = sblVarA;
        g5cVar.f = sblVarA2;
        f5cVar.f = sblVarA3;
        f5cVar2.f = sblVarA4;
        typedArrayO.recycle();
        setShapeAppearanceModel(swv.d(context2, attributeSet, R.attr.extendedFloatingActionButtonStyle, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, swv.m).a());
        this.F = getTextColors();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[LOOP:0: B:20:0x0040->B:22:0x0046, LOOP_END] */
    public final void e(f53 f53Var) {
        AnimatorSet animatorSetA;
        Iterator it;
        if (f53Var.h()) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        if (!isLaidOut()) {
            int visibility = getVisibility();
            byte b = this.t;
            if (visibility == 0 ? b == 1 : b != 2) {
                if (this.E) {
                    if (!isInEditMode()) {
                        measure(0, 0);
                        animatorSetA = f53Var.a();
                        animatorSetA.addListener(new bc(f53Var, (byte) 5));
                        it = f53Var.c.iterator();
                        while (it.hasNext()) {
                            animatorSetA.addListener((Animator.AnimatorListener) it.next());
                        }
                        animatorSetA.start();
                        return;
                    }
                }
            }
        } else if (!isInEditMode()) {
            measure(0, 0);
            animatorSetA = f53Var.a();
            animatorSetA.addListener(new bc(f53Var, (byte) 5));
            it = f53Var.c.iterator();
            while (it.hasNext()) {
                animatorSetA.addListener((Animator.AnimatorListener) it.next());
            }
            animatorSetA.start();
            return;
        }
        f53Var.g();
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // defpackage.cm6
    public dm6 getBehavior() {
        return this.B;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i = this.y;
        if (i >= 0) {
            return i;
        }
        WeakHashMap weakHashMap = tj20.a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public sbl getExtendMotionSpec() {
        return this.v.f;
    }

    public sbl getHideMotionSpec() {
        return this.x.f;
    }

    public sbl getShowMotionSpec() {
        return this.w.f;
    }

    public sbl getShrinkMotionSpec() {
        return this.u.f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.C = false;
            this.u.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.E = z;
    }

    public void setExtendMotionSpec(sbl sblVar) {
        this.v.f = sblVar;
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(sbl.b(i, getContext()));
    }

    public void setExtended(boolean z) {
        if (this.C == z) {
            return;
        }
        f5c f5cVar = z ? this.v : this.u;
        if (f5cVar.h()) {
            return;
        }
        f5cVar.g();
    }

    public void setHideMotionSpec(sbl sblVar) {
        this.x.f = sblVar;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(sbl.b(i, getContext()));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.C || this.D) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        this.z = getPaddingStart();
        this.A = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.C || this.D) {
            return;
        }
        this.z = i;
        this.A = i3;
    }

    public void setShowMotionSpec(sbl sblVar) {
        this.w.f = sblVar;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(sbl.b(i, getContext()));
    }

    public void setShrinkMotionSpec(sbl sblVar) {
        this.u.f = sblVar;
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(sbl.b(i, getContext()));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.F = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.F = getTextColors();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends dm6 {
        public Rect a;
        public final boolean b;
        public final boolean c;

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.m);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // defpackage.dm6
        public final /* bridge */ /* synthetic */ boolean a(Rect rect, View view) {
            return false;
        }

        @Override // defpackage.dm6
        public final void c(gm6 gm6Var) {
            if (gm6Var.h == 0) {
                gm6Var.h = 80;
            }
        }

        @Override // defpackage.dm6
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                v(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof gm6 ? ((gm6) layoutParams).a instanceof BottomSheetBehavior : false) {
                    w(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // defpackage.dm6
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List listK = coordinatorLayout.k(extendedFloatingActionButton);
            int size = listK.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = (View) listK.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof gm6 ? ((gm6) layoutParams).a instanceof BottomSheetBehavior : false) && w(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (v(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(extendedFloatingActionButton, i);
            return true;
        }

        public final boolean v(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            gm6 gm6Var = (gm6) extendedFloatingActionButton.getLayoutParams();
            boolean z = this.b;
            boolean z2 = this.c;
            if ((!z && !z2) || gm6Var.f != appBarLayout.getId()) {
                return false;
            }
            Rect rect = this.a;
            if (rect == null) {
                rect = new Rect();
                this.a = rect;
            }
            m49.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                f53 f53Var = z2 ? extendedFloatingActionButton.u : extendedFloatingActionButton.x;
                zf4 zf4Var = ExtendedFloatingActionButton.G;
                extendedFloatingActionButton.e(f53Var);
                return true;
            }
            f53 f53Var2 = z2 ? extendedFloatingActionButton.v : extendedFloatingActionButton.w;
            zf4 zf4Var2 = ExtendedFloatingActionButton.G;
            extendedFloatingActionButton.e(f53Var2);
            return true;
        }

        public final boolean w(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            gm6 gm6Var = (gm6) extendedFloatingActionButton.getLayoutParams();
            boolean z = this.b;
            boolean z2 = this.c;
            if ((!z && !z2) || gm6Var.f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((gm6) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                f53 f53Var = z2 ? extendedFloatingActionButton.u : extendedFloatingActionButton.x;
                zf4 zf4Var = ExtendedFloatingActionButton.G;
                extendedFloatingActionButton.e(f53Var);
                return true;
            }
            f53 f53Var2 = z2 ? extendedFloatingActionButton.v : extendedFloatingActionButton.w;
            zf4 zf4Var2 = ExtendedFloatingActionButton.G;
            extendedFloatingActionButton.e(f53Var2);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior() {
            this.b = false;
            this.c = true;
        }
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }
}
