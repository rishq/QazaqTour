package defpackage;

import android.animation.Animator;
import android.animation.TimeAnimator;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rjd implements Animator.AnimatorListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rjd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 4:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TimeAnimator timeAnimator;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                animator.getClass();
                bfr bfrVar = ((FlyoverAnimationView) obj).c;
                if (bfrVar != null && (timeAnimator = bfrVar.g) != null) {
                    timeAnimator.resume();
                    break;
                }
                break;
            case 1:
                animator.getClass();
                ((jjd) obj).invoke();
                break;
            case 2:
                animator.getClass();
                ((PlayPauseComponent) obj).setVisibility(8);
                break;
            case 3:
                animator.getClass();
                ((Function1) obj).invoke(animator);
                break;
            case 4:
                animator.getClass();
                break;
            default:
                chj.D("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
                ((vke) obj).run();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 4:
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
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 4:
                animator.getClass();
                ((bfr) this.b).f.invoke();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
