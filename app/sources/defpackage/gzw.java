package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.userleap.internal.ui.SprigNestedScrollView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gzw extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ els b;
    public final /* synthetic */ SprigNestedScrollView c;
    public final /* synthetic */ int d;

    public /* synthetic */ gzw(els elsVar, SprigNestedScrollView sprigNestedScrollView, int i, byte b) {
        this.a = b;
        this.b = elsVar;
        this.c = sprigNestedScrollView;
        this.d = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        els elsVar = this.b;
        animator.getClass();
        switch (b) {
            case 0:
                elsVar.b = null;
                break;
            default:
                elsVar.b = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        els elsVar = this.b;
        int i = this.d;
        SprigNestedScrollView sprigNestedScrollView = this.c;
        animator.getClass();
        switch (b) {
            case 0:
                sprigNestedScrollView.setFixedHeight(Integer.valueOf(i));
                sprigNestedScrollView.setMaxHeight(i);
                sprigNestedScrollView.requestLayout();
                sprigNestedScrollView.J = null;
                Function0 function0 = (Function0) elsVar.b;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                sprigNestedScrollView.setFixedHeight(Integer.valueOf(i));
                sprigNestedScrollView.setMaxHeight(i);
                sprigNestedScrollView.requestLayout();
                sprigNestedScrollView.J = null;
                Function0 function1 = (Function0) elsVar.b;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
    }
}
