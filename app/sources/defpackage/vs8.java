package defpackage;

import android.animation.Animator;
import android.view.View;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vs8 implements Animator.AnimatorListener {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public vs8(gj30 gj30Var, boolean z, View view) {
        this.c = gj30Var;
        this.b = z;
        this.d = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                this.b = true;
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        animator.getClass();
        switch (b) {
            case 0:
                if (!this.b) {
                    ((LinkedHashSet) obj2).add(((e14) obj).k());
                }
                break;
            default:
                boolean z = ((gj30) obj2).s;
                boolean z2 = this.b;
                if (z == z2 && z2) {
                    ((View) obj).setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
            default:
                animator.getClass();
                break;
        }
    }

    public vs8(LinkedHashSet linkedHashSet, e14 e14Var) {
        this.c = linkedHashSet;
        this.d = e14Var;
    }
}
