package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f5c extends f53 {
    public final e5c g;
    public final boolean h;
    public final /* synthetic */ ExtendedFloatingActionButton i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5c(ExtendedFloatingActionButton extendedFloatingActionButton, s0f s0fVar, e5c e5cVar, boolean z) {
        super(extendedFloatingActionButton, s0fVar);
        this.i = extendedFloatingActionButton;
        this.g = e5cVar;
        this.h = z;
    }

    @Override // defpackage.f53
    public final AnimatorSet a() {
        int measuredHeight;
        int measuredWidth;
        sbl sblVarB = this.f;
        if (sblVarB == null) {
            sblVarB = this.e;
            if (sblVarB == null) {
                sblVarB = sbl.b(c(), this.a);
                this.e = sblVarB;
            }
            sblVarB.getClass();
        }
        boolean zG = sblVarB.g("width");
        e5c e5cVar = this.g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.i;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = sblVarB.e("width");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE[0];
            float width = extendedFloatingActionButton.getWidth();
            switch (e5cVar.a) {
                case 0:
                    ExtendedFloatingActionButton extendedFloatingActionButton2 = e5cVar.b;
                    measuredWidth = extendedFloatingActionButton2.A + (extendedFloatingActionButton2.getMeasuredWidth() - (extendedFloatingActionButton2.getCollapsedPadding() * 2)) + extendedFloatingActionButton2.z;
                    break;
                default:
                    measuredWidth = e5cVar.b.getCollapsedSize();
                    break;
            }
            propertyValuesHolder.setFloatValues(width, measuredWidth);
            sblVarB.h("width", propertyValuesHolderArrE);
        }
        if (sblVarB.g("height")) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = sblVarB.e("height");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE2[0];
            float height = extendedFloatingActionButton.getHeight();
            switch (e5cVar.a) {
                case 0:
                    measuredHeight = e5cVar.b.getMeasuredHeight();
                    break;
                default:
                    measuredHeight = e5cVar.b.getCollapsedSize();
                    break;
            }
            propertyValuesHolder2.setFloatValues(height, measuredHeight);
            sblVarB.h("height", propertyValuesHolderArrE2);
        }
        if (sblVarB.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = sblVarB.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder3 = propertyValuesHolderArrE3[0];
            WeakHashMap weakHashMap = tj20.a;
            propertyValuesHolder3.setFloatValues(extendedFloatingActionButton.getPaddingStart(), e5cVar.c());
            sblVarB.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (sblVarB.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = sblVarB.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder4 = propertyValuesHolderArrE4[0];
            WeakHashMap weakHashMap2 = tj20.a;
            propertyValuesHolder4.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), e5cVar.b());
            sblVarB.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (sblVarB.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = sblVarB.e("labelOpacity");
            boolean z = this.h;
            propertyValuesHolderArrE5[0].setFloatValues(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            sblVarB.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(sblVarB);
    }

    @Override // defpackage.f53
    public final int c() {
        return this.h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // defpackage.f53
    public final void e() {
        this.d.c = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.i;
        extendedFloatingActionButton.D = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        e5c e5cVar = this.g;
        layoutParams.width = e5cVar.a().width;
        layoutParams.height = e5cVar.a().height;
    }

    @Override // defpackage.f53
    public final void f(Animator animator) {
        s0f s0fVar = this.d;
        Animator animator2 = (Animator) s0fVar.c;
        if (animator2 != null) {
            animator2.cancel();
        }
        s0fVar.c = animator;
        boolean z = this.h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.i;
        extendedFloatingActionButton.C = z;
        extendedFloatingActionButton.D = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // defpackage.f53
    public final void g() {
        boolean z = this.h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.i;
        extendedFloatingActionButton.C = z;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        e5c e5cVar = this.g;
        layoutParams.width = e5cVar.a().width;
        layoutParams.height = e5cVar.a().height;
        int iC = e5cVar.c();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int iB = e5cVar.b();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = tj20.a;
        extendedFloatingActionButton.setPaddingRelative(iC, paddingTop, iB, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // defpackage.f53
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.i;
        return this.h == extendedFloatingActionButton.C || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
