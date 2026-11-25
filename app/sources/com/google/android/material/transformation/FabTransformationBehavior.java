package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.c5q;
import defpackage.gm6;
import defpackage.j7c;
import defpackage.k530;
import defpackage.mr5;
import defpackage.sbl;
import defpackage.tab;
import defpackage.tbl;
import defpackage.tj20;
import defpackage.ve1;
import defpackage.zk4;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;
    public float h;

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    public static float A(tab tabVar, tbl tblVar, float f) {
        long j = tblVar.a;
        long j2 = tblVar.b;
        tbl tblVarF = ((sbl) tabVar.b).f("expansion");
        return ve1.a(f, 0.0f, tblVar.b().getInterpolation((((tblVarF.a + tblVarF.b) + 17) - j) / j2));
    }

    public static Pair x(float f, float f2, boolean z, tab tabVar) {
        tbl tblVarF;
        tbl tblVarF2;
        if (f == 0.0f || f2 == 0.0f) {
            tblVarF = ((sbl) tabVar.b).f("translationXLinear");
            tblVarF2 = ((sbl) tabVar.b).f("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            tblVarF = ((sbl) tabVar.b).f("translationXCurveDownwards");
            tblVarF2 = ((sbl) tabVar.b).f("translationYCurveDownwards");
        } else {
            tblVarF = ((sbl) tabVar.b).f("translationXCurveUpwards");
            tblVarF2 = ((sbl) tabVar.b).f("translationYCurveUpwards");
        }
        return new Pair(tblVarF, tblVarF2);
    }

    public final void B(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract tab C(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior, defpackage.dm6
    public final boolean b(View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        k530.f("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        return false;
    }

    @Override // defpackage.dm6
    public final void c(gm6 gm6Var) {
        if (gm6Var.h == 0) {
            gm6Var.h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet w(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        float f;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        Property property = View.TRANSLATION_Y;
        Property property2 = View.TRANSLATION_X;
        tab tabVarC = C(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        WeakHashMap weakHashMap = tj20.a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        ((sbl) tabVarC.b).f("elevation").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        float fY = y(view, view2, (mr5) tabVarC.c);
        float fZ = z(view, view2, (mr5) tabVarC.c);
        Pair pairX = x(fY, fZ, z, tabVarC);
        tbl tblVar = (tbl) pairX.first;
        tbl tblVar2 = (tbl) pairX.second;
        RectF rectF = this.d;
        if (z) {
            f = 0.0f;
            if (!z2) {
                view2.setTranslationX(-fY);
                view2.setTranslationY(-fZ);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, 0.0f);
            float fA = A(tabVarC, tblVar, -fY);
            float fA2 = A(tabVarC, tblVar2, -fZ);
            Rect rect = this.c;
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            RectF rectF2 = this.e;
            B(view2, rectF2);
            rectF2.offset(fA, fA2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            f = 0.0f;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, -fY);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, -fZ);
        }
        tblVar.a(objectAnimatorOfFloat2);
        tblVar2.a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat3);
        rectF.width();
        rectF.height();
        float fY2 = y(view, view2, (mr5) tabVarC.c);
        float fZ2 = z(view, view2, (mr5) tabVarC.c);
        Pair pairX2 = x(fY2, fZ2, z, tabVarC);
        tbl tblVar3 = (tbl) pairX2.first;
        tbl tblVar4 = (tbl) pairX2.second;
        if (!z) {
            fY2 = this.g;
        }
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fY2);
        if (!z) {
            fZ2 = this.h;
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fZ2);
        tblVar3.a(objectAnimatorOfFloat7);
        tblVar4.a(objectAnimatorOfFloat8);
        arrayList.add(objectAnimatorOfFloat7);
        arrayList.add(objectAnimatorOfFloat8);
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = viewFindViewById != null ? viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null : (ViewGroup) view2;
            if (viewGroup != null) {
                if (z) {
                    if (!z2) {
                        zk4.a.set(viewGroup, Float.valueOf(f));
                    }
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, zk4.a, 1.0f);
                } else {
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, zk4.a, f);
                }
                ((sbl) tabVarC.b).f("contentFade").a(objectAnimatorOfFloat4);
                arrayList.add(objectAnimatorOfFloat4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        c5q.H(animatorSet, arrayList);
        animatorSet.addListener(new j7c(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i));
        }
        return animatorSet;
    }

    public final float y(View view, View view2, mr5 mr5Var) {
        RectF rectF = this.d;
        B(view, rectF);
        rectF.offset(this.g, this.h);
        RectF rectF2 = this.e;
        B(view2, rectF2);
        mr5Var.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float z(View view, View view2, mr5 mr5Var) {
        RectF rectF = this.d;
        B(view, rectF);
        rectF.offset(this.g, this.h);
        RectF rectF2 = this.e;
        B(view2, rectF2);
        mr5Var.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }
}
