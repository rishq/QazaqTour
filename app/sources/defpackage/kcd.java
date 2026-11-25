package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kcd extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qcd c;

    public kcd(qcd qcdVar, boolean z) {
        this.c = qcdVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qcd qcdVar = this.c;
        qcdVar.q = (byte) 0;
        qcdVar.l = null;
        if (this.a) {
            return;
        }
        FloatingActionButton floatingActionButton = qcdVar.r;
        boolean z = this.b;
        floatingActionButton.a(z ? 8 : 4, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        qcd qcdVar = this.c;
        qcdVar.r.a(0, this.b);
        qcdVar.q = (byte) 1;
        qcdVar.l = animator;
        this.a = false;
    }
}
