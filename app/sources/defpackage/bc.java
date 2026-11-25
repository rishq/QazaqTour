package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.qazaqtour.seemoreview.ExpandableTextView;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.x = null;
                actionBarOverlayLayout.k = false;
                break;
            case 5:
                ((f53) obj).d();
                break;
            case 11:
                f370 f370Var = (f370) obj;
                f370Var.setEnabled(true);
                f370Var.b.setEnabled(true);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.x = null;
                actionBarOverlayLayout.k = false;
                break;
            case 1:
                animator.getClass();
                z04 z04Var = (z04) obj;
                vpf vpfVar = z04Var.d;
                if ((vpfVar != null ? vpfVar.b : null) == animator) {
                    z04Var.d = null;
                }
                break;
            case 2:
                mu9 mu9Var = (mu9) obj;
                mu9Var.c.setChecked(mu9Var.m);
                mu9Var.s.start();
                break;
            case 3:
                animator.getClass();
                super.onAnimationEnd(animator);
                ExpandableTextView expandableTextView = (ExpandableTextView) obj;
                expandableTextView.setText(expandableTextView.h ? expandableTextView.m : expandableTextView.getOriginalText());
                ViewGroup.LayoutParams layoutParams = expandableTextView.getLayoutParams();
                expandableTextView.getLayoutParams().height = -2;
                expandableTextView.setLayoutParams(layoutParams);
                expandableTextView.b.g(Boolean.TRUE);
                break;
            case 4:
                ((ExpandableTransformationBehavior) obj).b = null;
                break;
            case 5:
                ((f53) obj).e();
                break;
            case 6:
                animator.getClass();
                ((View) obj).setVisibility(8);
                break;
            case 7:
                ((HideBottomViewOnScrollBehavior) obj).c = null;
                break;
            case 8:
                animator.getClass();
                ((ppr) ((saj) obj).e.b).h = false;
                animator.removeListener(this);
                break;
            case 9:
            default:
                super.onAnimationEnd(animator);
                break;
            case 10:
                ((lp00) obj).m();
                animator.removeListener(this);
                break;
            case 11:
                f370 f370Var = (f370) obj;
                f370Var.setEnabled(true);
                f370Var.b.setEnabled(true);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 9:
                animator.getClass();
                super.onAnimationRepeat(animator);
                rpr rprVar = (rpr) this.b;
                rprVar.setObjectValues(Double.valueOf(0.0d), Double.valueOf(rprVar.h));
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                animator.getClass();
                super.onAnimationStart(animator);
                ExpandableTextView expandableTextView = (ExpandableTextView) obj;
                expandableTextView.h = !expandableTextView.h;
                expandableTextView.setText(expandableTextView.getOriginalText());
                break;
            case 5:
                ((f53) obj).f(animator);
                break;
            case 11:
                f370 f370Var = (f370) obj;
                f370Var.setEnabled(false);
                f370Var.b.setEnabled(false);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
