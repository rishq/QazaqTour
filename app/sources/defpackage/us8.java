package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class us8 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ AnimatorSet i;
    public final /* synthetic */ g7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us8(AnimatorSet animatorSet, g7 g7Var, byte b) {
        super(0);
        this.h = b;
        this.i = animatorSet;
        this.j = g7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        g7 g7Var = this.j;
        AnimatorSet animatorSet = this.i;
        switch (b) {
            case 0:
                animatorSet.cancel();
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                childAnimations.getClass();
                for (Animator animator : childAnimations) {
                    m04 m04Var = (m04) g7Var.c;
                    animator.getClass();
                    bb20.M0(m04Var, new ValueAnimator[]{(ValueAnimator) animator});
                }
                break;
            default:
                animatorSet.start();
                g7Var.e = animatorSet;
                break;
        }
        return Unit.a;
    }
}
