package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public k7c(nbc nbcVar) {
        this.a = (byte) 1;
        this.c = nbcVar;
        this.b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (!this.b) {
                    ((View) obj).setVisibility(4);
                }
                break;
            case 1:
                nbc nbcVar = (nbc) obj;
                if (this.b) {
                    this.b = false;
                } else if (((Float) nbcVar.z.getAnimatedValue()).floatValue() != 0.0f) {
                    nbcVar.A = (byte) 2;
                    nbcVar.s.invalidate();
                } else {
                    nbcVar.A = (byte) 0;
                    nbcVar.h(0);
                }
                break;
            default:
                qcd qcdVar = (qcd) obj;
                qcdVar.q = (byte) 0;
                qcdVar.l = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.b) {
                    ((View) obj).setVisibility(0);
                }
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                qcd qcdVar = (qcd) obj;
                qcdVar.r.a(0, this.b);
                qcdVar.q = (byte) 2;
                qcdVar.l = animator;
                break;
        }
    }

    public k7c(qcd qcdVar, boolean z) {
        this.a = (byte) 2;
        this.c = qcdVar;
        this.b = z;
    }

    public k7c(View view, boolean z) {
        this.a = (byte) 0;
        this.b = z;
        this.c = view;
    }
}
