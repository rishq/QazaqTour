package defpackage;

import android.animation.Animator;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cle implements Animator.AnimatorListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fle b;

    public /* synthetic */ cle(fle fleVar, byte b) {
        this.a = b;
        this.b = fleVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fle fleVar = this.b;
        animator.getClass();
        switch (b) {
            case 0:
                m04 m04Var = fleVar.l;
                if (m04Var == null) {
                    Intrinsics.l("cameraAnimationsPlugin");
                    throw null;
                }
                ((z04) m04Var).l(fleVar.N);
                return;
            case 1:
                dr5 dr5Var = fleVar.d;
                if (dr5Var == null) {
                    Intrinsics.l("gesturesManager");
                    throw null;
                }
                m2x m2xVar = (m2x) dr5Var.d;
                m2xVar.getClass();
                Iterator it = fleVar.s.iterator();
                while (it.hasNext()) {
                    ((n6o) it.next()).a(m2xVar);
                }
                m04 m04Var2 = fleVar.l;
                if (m04Var2 == null) {
                    Intrinsics.l("cameraAnimationsPlugin");
                    throw null;
                }
                ((z04) m04Var2).l(fleVar.H);
                return;
            default:
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        byte b = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        animator.getClass();
        switch (b) {
            case 0:
            case 1:
                return;
            default:
                fle fleVar = this.b;
                dr5 dr5Var = fleVar.d;
                if (dr5Var == null) {
                    Intrinsics.l("gesturesManager");
                    throw null;
                }
                m2x m2xVar = (m2x) dr5Var.d;
                m2xVar.getClass();
                Iterator it = fleVar.s.iterator();
                while (it.hasNext()) {
                    ((n6o) it.next()).c(m2xVar);
                }
                return;
        }
    }
}
